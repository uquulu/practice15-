import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.io.*;

public class pract14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LocalDateTime[] dates = new LocalDateTime[50];
        String[] records = new String[50];
        int count = 0;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("--- Мій щоденник ---");


        System.out.println("1. Створити новий щоденник");
        System.out.println("2. Завантажити з файлу");
        System.out.print("Ваш вибір: ");
        String startChoice = scanner.nextLine();

        if (startChoice.equals("2")) {
            System.out.print("Введіть шлях до файлу: ");
            String path = scanner.nextLine();

            try {
                BufferedReader reader = new BufferedReader(new FileReader(path));
                String line;

                while ((line = reader.readLine()) != null && count < dates.length) {
                    try {
                        LocalDateTime date = LocalDateTime.parse(line);
                        String text = reader.readLine();

                        dates[count] = date;
                        records[count] = text;
                        count++;

                        reader.readLine();
                    } catch (Exception e) {
                        System.out.println("Помилка читання запису.");
                    }
                }
                reader.close();
                System.out.println("Щоденник завантажено.");
            } catch (IOException e) {
                System.out.println("Помилка відкриття файлу.");
            }
        }

        while (true) {
            System.out.println("\n1. Додати запис");
            System.out.println("2. Видалити запис");
            System.out.println("3. Переглянути");
            System.out.println("4. Змінити формат дати");
            System.out.println("5. Вихід");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                if (count >= dates.length) {
                    System.out.println("Щоденник заповнений!");
                    continue;
                }

                System.out.print("Введіть дату і час (yyyy-MM-dd HH:mm): ");
                String input = scanner.nextLine();

                try {
                    LocalDateTime date = LocalDateTime.parse(input, formatter);

                    System.out.println("Введіть текст (порожній рядок - кінець):");
                    String text = "";
                    while (true) {
                        String line = scanner.nextLine();
                        if (line.isEmpty()) break;
                        text += line + " ";
                    }

                    dates[count] = date;
                    records[count] = text;
                    count++;

                    System.out.println("Додано!");
                } catch (DateTimeParseException e) {
                    System.out.println("Невірний формат!");
                }

            } else if (choice.equals("2")) {
                System.out.print("Введіть дату для видалення (yyyy-MM-dd HH:mm): ");
                String input = scanner.nextLine();

                try {
                    LocalDateTime dateToDelete = LocalDateTime.parse(input, formatter);
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (dates[i].equals(dateToDelete)) {

                            for (int j = i; j < count - 1; j++) {
                                dates[j] = dates[j + 1];
                                records[j] = records[j + 1];
                            }

                            count--;
                            found = true;
                            i--;
                        }
                    }

                    if (found) {
                        System.out.println("Видалено.");
                    } else {
                        System.out.println("Не знайдено.");
                    }

                } catch (DateTimeParseException e) {
                    System.out.println("Помилка формату.");
                }

            } else if (choice.equals("3")) {
                if (count == 0) {
                    System.out.println("Порожньо.");
                } else {
                    for (int i = 0; i < count; i++) {
                        System.out.println("Дата: " + dates[i].format(formatter));
                        System.out.println("Текст: " + records[i]);
                        System.out.println("------");
                    }
                }

            } else if (choice.equals("4")) {
                System.out.print("Введіть новий формат (наприклад dd.MM.yyyy HH:mm): ");
                String newFormat = scanner.nextLine();

                try {
                    formatter = DateTimeFormatter.ofPattern(newFormat);
                    System.out.println("Формат змінено.");
                } catch (Exception e) {
                    System.out.println("Невірний формат!");
                }

            } else if (choice.equals("5")) {
                System.out.print("Зберегти перед виходом? (так/ні): ");
                String save = scanner.nextLine();

                if (save.equalsIgnoreCase("так")) {
                    System.out.print("Введіть шлях до файлу: ");
                    String path = scanner.nextLine();

                    try {
                        BufferedWriter writer = new BufferedWriter(new FileWriter(path));

                        for (int i = 0; i < count; i++) {
                            writer.write(dates[i].toString());
                            writer.newLine();
                            writer.write(records[i]);
                            writer.newLine();
                            writer.newLine();
                        }

                        writer.close();
                        System.out.println("Збережено.");
                    } catch (IOException e) {
                        System.out.println("Помилка запису.");
                    }
                }

                System.out.println("До побачення!");
                break;
            }
        }

        scanner.close();
    }
}