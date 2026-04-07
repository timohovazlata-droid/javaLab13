import java.io.*;
import java.util.Scanner;

public class AdvancedTextEditor {
    static final String FILE_NAME = "text.txt";
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            menu();
            int choice = getChoice();

            if (choice == 1) {
                writeMultipleLines();
            } else if (choice == 2) {
                readAll();
            } else if (choice == 3) {
                readRange();
            } else if (choice == 4) {
                insertAtLine();
            } else if (choice == 5) {
                break;
            }
        }
    }

    static void menu() {
        System.out.println("Оберіть дію:");
        System.out.println("1 - Записати декілька рядків");
        System.out.println("2 - Прочитати весь файл");
        System.out.println("3 - Прочитати діапазон рядків");
        System.out.println("4 - Записати в конкретний рядок");
        System.out.println("5 - Вийти");
    }

    static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    static void writeMultipleLines() {
        System.out.println("Скільки рядків додати?");
        int n = getChoice();

        if (n <= 0) return;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            int currentLines = countLines();

            for (int i = 0; i < n; i++) {
                System.out.println("Рядок " + (currentLines + i + 1) + ":");
                String line = scanner.nextLine();
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Помилка запису");
        }
    }

    static void readAll() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int index = 1;

            while ((line = reader.readLine()) != null) {
                System.out.println(index + ": " + line);
                index++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }
    }

    static void readRange() {
        System.out.println("Початковий рядок:");
        int start = getChoice();
        System.out.println("Кінцевий рядок:");
        int end = getChoice();

        if (start <= 0 || end < start) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int index = 1;

            while ((line = reader.readLine()) != null) {
                if (index >= start && index <= end) {
                    System.out.println(index + ": " + line);
                }
                index++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }
    }

    static void insertAtLine() {
        System.out.println("В який рядок вставити?");
        int position = getChoice();

        if (position <= 0) return;

        String[] lines = readToArray();
        int size = lines.length;

        System.out.println("Введіть текст:");
        String newLine = scanner.nextLine();

        String[] newArray = new String[size + 1];

        int index = 0;

        for (int i = 0; i < size; i++) {
            if (i == position - 1) {
                newArray[index++] = newLine;
            }
            newArray[index++] = lines[i];
        }

        if (position > size) {
            newArray[size] = newLine;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < newArray.length; i++) {
                writer.write(newArray[i]);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Помилка запису");
        }
    }

    static String[] readToArray() {
        String[] temp = new String[1000];
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                temp[count++] = line;
            }

        } catch (IOException e) {
            return new String[0];
        }

        String[] result = new String[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    static int countLines() {
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            while (reader.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            return 0;
        }

        return count;
    }
}