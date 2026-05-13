/**
 * Представляет подразделение компании.
 * <p>
 * Каждое подразделение имеет уникальный идентификатор, который генерируется
 * автоматически при создании объекта, и название.
 * </p>
 *
 * @author Savvina Alena
 * @version 1.0
 */
public class Division {

    /** Счётчик для генерации уникальных ID подразделений. */
    private static int nextId = 1;

    /** Уникальный идентификатор подразделения. */
    private final int id;

    /** Название подразделения (например, "I", "II", "III"). */
    private final String name;

    /**
     * Создаёт новое подразделение с автоматически сгенерированным ID.
     *
     * @param name название подразделения
     */
    public Division(String name) {
        this.id = nextId++;
        this.name = name;
    }

    /**
     * Возвращает уникальный идентификатор подразделения.
     *
     * @return ID подразделения
     */
    public int getId() {
        return id;
    }

    /**
     * Возвращает название подразделения.
     *
     * @return название подразделения
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Division{" + id + ", '" + name + "'}";
    }
}