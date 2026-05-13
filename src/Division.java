/**
 * Подразделение компании.
 */
public class Division {
    private static int nextId = 1; // Счётчик для генерации ID

    private final int id;
    private final String name;

    /**
     * Создаёт подразделение с автоматически сгенерированным ID.
     * @param name название подразделения
     */
    public Division(String name) {
        this.id = nextId++;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Division{" + id + ", '" + name + "'}";
    }
}