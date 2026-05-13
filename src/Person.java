import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Сотрудник компании.
 */
public class Person {
    private final int id;
    private final String name;
    private final String gender;
    private final LocalDate birthDate;
    private final Division division;
    private final double salary;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Создаёт сотрудника.
     */
    public Person(int id, String name, String gender, String birthDateStr, Division division, double salary) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birthDate = LocalDate.parse(birthDateStr, DATE_FORMAT);
        this.division = division;
        this.salary = salary;
    }

    // Геттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public LocalDate getBirthDate() { return birthDate; }
    public Division getDivision() { return division; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("Person{%d, '%s', %s, %s, %s, %.2f}",
                id, name, gender, birthDate.format(DATE_FORMAT), division, salary);
    }
}