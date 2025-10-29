import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

/**
 * Представляє сутність "Літак" з основними характеристиками.
 * Клас містить інформацію про модель, серійний номер, дату виготовлення,
 * військову приналежність та максимальну швидкість.
 */
public class Plane {

    /**
     * Модель літака (наприклад, "СУ-25" або "Boeng 777").
     */
    private String model;

    /**
     * Унікальний серійний номер літака.
     */
    private String serialNumber;

    /**
     * Дата виготовлення літака.
     */
    private GregorianCalendar dateOfManufacturing;

    /**
     * Прапорець, що вказує, чи є літак військовим (true) чи цивільним (false).
     */
    private boolean isMilitary;

    /**
     * Максимальна швидкість літака в км/год.
     */
    private int maxSpeed;

    /**
     * Конструктор для створення нового об'єкта Plane.
     *
     * @param model               Модель літака.
     * @param serialNumber        Серійний номер.
     * @param dateOfManufacturing Дата виготовлення.
     * @param isMilitary          Чи є військовим.
     * @param maxSpeed            Максимальна швидкість.
     */
    public Plane(String model, String serialNumber, GregorianCalendar dateOfManufacturing, boolean isMilitary, int maxSpeed) {
        this.model = model;
        this.serialNumber = serialNumber;
        this.dateOfManufacturing = dateOfManufacturing;
        this.isMilitary = isMilitary;
        this.maxSpeed = maxSpeed;
    }

    // --- Гетери (Getters) ---

    /**
     * Повертає модель літака.
     * @return модель.
     */
    public String getModel() {
        return model;
    }

    /**
     * Повертає серійний номер.
     * @return серійний номер.
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    /**
     * Повертає дату виготовлення.
     * @return дата виготовлення.
     */
    public GregorianCalendar getDateOfManufacturing() {
        return dateOfManufacturing;
    }

    /**
     * Перевіряє, чи є літак військовим.
     * @return true, якщо військовий, інакше false.
     */
    public boolean isMilitary() {
        return isMilitary;
    }

    /**
     * Повертає максимальну швидкість.
     * @return максимальна швидкість.
     */
    public int getMaxSpeed() {
        return maxSpeed;
    }

    /**
     * Повертає рядкове представлення об'єкта Plane.
     * Форматує дату для зручного читання.
     *
     * @return рядок з описом літака.
     */
    @Override
    public String toString() {
        int year = dateOfManufacturing.get(Calendar.YEAR);
        // Місяці в Calendar починаються з 0, тому додаємо 1
        int month = dateOfManufacturing.get(Calendar.MONTH) + 1;
        int day = dateOfManufacturing.get(Calendar.DAY_OF_MONTH);

        return "модель: " + model + ", серійний номер: " + serialNumber + ", максимальна швидкість: " + maxSpeed +
                ", дата вироблення: " + year + "-" + month + "-" + day;
    }

    /**
     * Перевіряє, чи "ідентичний" цей літак іншому об'єкту.
     * У контексті цього завдання, "ідентичність" визначається
     * за унікальним серійним номером.
     *
     * @param o об'єкт для порівняння.
     * @return true, якщо об'єкти є літаками з однаковим серійним номером.
     */
    @Override
    public boolean equals(Object o) {
        // 1. Перевірка, чи це той самий об'єкт в пам'яті
        if (this == o) return true;
        // 2. Перевірка, чи об'єкт не null і чи належить тому ж класу
        if (o == null || getClass() != o.getClass()) return false;
        // 3. Приведення типу та порівняння полів
        Plane plane = (Plane) o;
        return Objects.equals(serialNumber, plane.serialNumber);
    }

    /**
     * Генерує хеш-код на основі серійного номера.
     * Необхідно перевизначати разом з equals().
     *
     * @return хеш-код об'єкта.
     */
    @Override
    public int hashCode() {
        return Objects.hash(serialNumber);
    }
}
