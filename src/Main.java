import java.util.Scanner;

public class Main {

    public static String inputString() {
        Scanner scanner = new Scanner(System.in);

        String text;
        boolean correct = false;

        while (!correct) {
            System.out.println("Введіть строку з хоча б 2 словами від 3 символів:");
            text = scanner.nextLine();

            String[] words = text.split(" ");

            if (words.length >= 2) {
                correct = true;

                for (int i = 0; i < words.length; i++) {
                    if (words[i].length() < 3) {
                        correct = false;
                    }
                }

                if (!correct) {
                    System.out.println("Помилка: кожне слово повинно мати хоча бф 3 символи.");
                }
            } else {
                System.out.println("Помилка: строка повинна містити хоча б 2 слова.");
            }

            if (correct) {
                return text;
            }
        }

        return "";
    }

    public static String reverseString(String text) {
        String result = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            result = result + text.charAt(i);
        }

        return result;
    }

    public static String reverseWords(String text) {
        String[] words = text.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            result = result + reverseString(words[i]);

            if (i < words.length - 1) {
                result = result + " ";
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String text = inputString();

        System.out.println("Оберіть функцію:");
        System.out.println("1) Перевернути всю строку");
        System.out.println("2) Перевернути кожне слово окремо");

        int choice = scanner.nextInt();

        if (choice == 1) {
            String result = reverseString(text);
            System.out.println("Результат: " + result);
        } else if (choice == 2) {
            String result = reverseWords(text);
            System.out.println("Результат: " + result);
        } else {
            System.out.println("Помилка: непередбачений вибір.");
        }
    }
}
