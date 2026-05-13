import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Представляет сотрудника компании.
 * <p>
 * Содержит информацию о сотруднике: ID, имя, пол, дату рождения,
 * подразделение и зарплату.
 * </p>
 *
 * @author Savvina Alena
 * @version 1.0
 */
public class Person {

    /** Уникальный идентификатор сотрудника. */
    private final int id;

    /** Имя сотрудника. */
    private final String name;

    /** Пол сотрудника (Male/Female). */
    private final String gender;

    /** Дата рождения сотрудника. */
    private final LocalDate birthDate;

    /** Подразделение, в котором работает сотрудник. */
    private final Division division;

    /** Зарплата сотрудника. */
    private final double salary;

    /** Формат даты для парсинга (dd.MM.yyyy). */
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Создаёт нового сотрудника.
     *
     * @param id уникальный идентификатор сотрудника
     * @param name имя сотрудника
     * @param gender пол сотрудника
     * @param birthDateStr дата рождения в формате dd.MM.yyyy
     * @param division подразделение сотрудника
     * @param salary зарплата сотрудника
     */
    public Person(int id, String name, String gender, String birthDateStr, Division division, double salary) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birthDate = LocalDate.parse(birthDateStr, DATE_FORMAT);
        this.division = division;
        this.salary = salary;
    }

    /**
     * Возвращает ID сотрудника.
     * @return уникальный идентификатор
     */
    public int getId() { return id; }

    /**
     * Возвращает имя сотрудника.
     * @return имя
     */
    public String getName() { return name; }

    /**
     * Возвращает пол сотрудника.
     * @return пол (Male/Female)
     */
    public String getGender() { return gender; }

    /**
     * Возвращает дату рождения сотрудника.
     * @return дата рождения
     */
    public LocalDate getBirthDate() { return birthDate; }

    /**
     * Возвращает подразделение сотрудника.
     * @return подразделение
     */
    public Division getDivision() { return division; }

    /**
     * Возвращает зарплату сотрудника.
     * @return зарплата
     */
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("Person{%d, '%s', %s, %s, %s, %.2f}",
                id, name, gender, birthDate.format(DATE_FORMAT), division, salary);
    }
}