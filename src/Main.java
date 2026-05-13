import java.io.IOException;
import java.util.List;

/**
 * Точка входа. Загружает людей из CSV и выводит результат.
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Читаем файл из resources
            List<Person> people = PeopleReader.readPeople("foreign_names.csv", ';');

            System.out.println("=== Загружено людей: " + people.size() + " ===\n");

            // Выводим первые 10 для проверки
            int limit = Math.min(10, people.size());
            for (int i = 0; i < limit; i++) {
                System.out.println(people.get(i));
            }

            if (people.size() > 10) {
                System.out.println("... и ещё " + (people.size() - 10) + " записей");
            }

        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
            e.printStackTrace();
        }
    }
}