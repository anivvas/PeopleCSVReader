import java.io.IOException;
import java.util.List;

/**
 * Точка входа в приложение.
 * <p>
 * Загружает данные о сотрудниках из CSV-файла и выводит результат
 * в консоль для проверки корректности работы программы.
 * </p>
 *
 * @author Savvina Alena
 * @version 1.0
 */
public class Main {

    /**
     * Главный метод программы.
     * <p>
     * Вызывает чтение CSV-файла, создаёт список сотрудников
     * и выводит первые 10 записей для проверки.
     * </p>
     *
     * @param args аргументы командной строки (не используются)
     */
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