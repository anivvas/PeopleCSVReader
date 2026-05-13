import java.io.*;
import java.util.*;

/**
 * Утилита для чтения данных о людях из CSV-файла.
 * <p>
 * Считывает информацию о сотрудниках из файла формата CSV,
 * создаёт объекты {@link Person} и возвращает их в списке.
 * Подразделения кэшируются для предотвращения дублирования.
 * </p>
 *
 * @author Savvina Alena
 * @version 1.0
 */
public class PeopleReader {

    /**
     * Считывает людей из CSV-файла и создаёт список объектов Person.
     * <p>
     * Файл должен находиться в папке resources проекта.
     * Ожидается формат: id;name;gender;BirthDate;Division;Salary
     * </p>
     *
     * @param csvFilePath путь к файлу в resources (например, "foreign_names.csv")
     * @param separator разделитель полей в файле (обычно ';')
     * @return список объектов Person с данными из файла
     * @throws IOException если файл не найден или произошла ошибка чтения
     * @throws NumberFormatException если данные в файле некорректны
     */
    public static List<Person> readPeople(String csvFilePath, char separator) throws IOException {
        List<Person> people = new ArrayList<>();
        Map<String, Division> divisionsCache = new HashMap<>();

        try (InputStream in = PeopleReader.class.getClassLoader().getResourceAsStream(csvFilePath);
             BufferedReader reader = in == null ? null : new BufferedReader(new InputStreamReader(in))) {

            if (reader == null) {
                throw new FileNotFoundException("Файл не найден: " + csvFilePath);
            }

            String line;
            // Пропускаем заголовок (первую строку)
            String firstLine = reader.readLine();

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                // Разбиваем строку по разделителю
                String[] parts = line.split(String.valueOf(separator), -1);
                if (parts.length < 6) continue;

                // Парсим поля: id;name;gender;BirthDate;Division;Salary
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String gender = parts[2].trim();
                String birthDate = parts[3].trim();
                String divisionName = parts[4].trim();
                double salary = Double.parseDouble(parts[5].trim());

                // Создаём или берём подразделение из кэша
                Division division = divisionsCache.computeIfAbsent(divisionName, Division::new);

                // Создаём человека и добавляем в список
                Person person = new Person(id, name, gender, birthDate, division, salary);
                people.add(person);
            }
        }

        return people;
    }
}