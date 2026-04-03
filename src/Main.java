void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhập chuỗi: ");
    String inputString = scanner.nextLine();

    String result = findLongConsecutive(inputString);
    System.out.println("Chuỗi liên tiếp tăng dần lớn nhất: " + result);
}
public static String findLongConsecutive(String input){
    if (input == null || input.isEmpty()){
        return "";
    }

    LinkedList<Character> maxList = new LinkedList<>();
    LinkedList<Character> currentList = new LinkedList<>();

    for (int i=0; i < input.length(); i++){
        char currentChar = input.charAt(i);

        if (!currentList.isEmpty() && currentChar <= currentList.getLast()){
            currentList.clear();
        }

        currentList.add(currentChar);

        if (currentList.size() > maxList.size()){
            maxList.clear();
            maxList.addAll(currentList);
        }
    }
    return convertListToString(maxList);
}

private static String convertListToString(LinkedList<Character> list) {
    StringBuilder sb = new StringBuilder();
    for (Character ch : list) {
        sb.append(ch);
    }
    return sb.toString();
}
