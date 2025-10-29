import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.GregorianCalendar;

/**
 * Головний клас програми для демонстрації роботи з масивом об'єктів Plane.
 * Виконує створення, сортування та пошук елементів у масиві.
 */
public class App {

    /**
     * Головний виконавчий метод програми.
     *
     * @param args Аргументи командного рядка (не використовуються).
     * @throws Exception Можливі винятки.
     */
    public static void main(String[] args) throws Exception {
        
        // 1. Створення масиву об'єктів Plane
        // Використовуємо покращені імена змінних (maxSpeed, isMilitary)
        Plane[] airport = {
            (new Plane("СУ-25", "18291", new GregorianCalendar(1975, Calendar.SEPTEMBER, 22), true, 984)),
            (new Plane("СУ-25", "18311", new GregorianCalendar(1977, Calendar.FEBRUARY, 22), true, 984)),
            (new Plane("Boeng 777", "3819985", new GregorianCalendar(2001, Calendar.AUGUST, 11), false, 1099)),
            (new Plane("Boeng 747", "23891", new GregorianCalendar(1967, Calendar.JUNE, 14), false, 988))
        };

        // 2. Сортування за полем maxSpeed (за зростанням)
        // Використовуємо гетер getMaxSpeed() та посилання на метод (method reference)
        Arrays.sort(airport, Comparator.comparingInt(Plane::getMaxSpeed));

        System.out.println("--- Сортування за швидкістю (за зростанням): ---");
        for (Plane plane : airport) {
            System.out.println(plane);
        }
        System.out.println();

        // 3. Сортування за полем dateOfManufacturing (за спаданням)
        // Використовуємо .reversed() для зворотного порядку
        Arrays.sort(airport, Comparator.comparing(Plane::getDateOfManufacturing).reversed());
        
        System.out.println("--- Сортування за датою виготовлення (за спаданням): ---");
        for (Plane plane : airport) {
            System.out.println(plane);
        }
        System.out.println();

        // 4. Пошук "ідентичного" об'єкта
        // Як вимагає завдання, "заданий" об'єкт створюється тут же, у виконавчому методі.
        // Ми шукатимемо літак з серійним номером "18311".
        // Ми реалізували equals() в класі Plane, тому можемо просто створити 
        // "еталонний" об'єкт для пошуку.
        Plane planeToFind = new Plane("СУ-25", "18311", new GregorianCalendar(1977, Calendar.FEBRUARY, 22), true, 984);

        System.out.println("--- Пошук літака з серійним номером: " + planeToFind.getSerialNumber() + " ---");
        
        boolean isFound = false; // Прапорець для відстеження результату пошуку
        
        // Проходимо по масиву та порівнюємо об'єкти за допомогою .equals()
        for (Plane plane : airport) {
            if (plane.equals(planeToFind)) {
                System.out.println("Знайдено! Ось цей літак:");
                System.out.println(plane);
                isFound = true;
                break; // Якщо знайшли, виходимо з циклу
            }
        }

        // Якщо цикл завершився, а прапорець false, значить об'єкт не знайдено
        if (!isFound) {
            System.out.println("Літак з серійним номером " + planeToFind.getSerialNumber() + " не знайдено в масиві.");
        }
    }
}

