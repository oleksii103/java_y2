package md_2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Phone {
    String number;
    String model;
    double weight;

    public Phone(String number, String model, double weight) {
        this.number = number;
        this.model = model;
        this.weight = weight;
    }

    public void receiveCall(String name) {
        System.out.println("Calling " + name);
    }

    public String getNumber() {
        return number;
    }
}

public class task_19 {
    public static void main(String[] args) {
        // 1. Створення трьох екземплярів класу Phone
        Phone phone1 = new Phone("+380505314155", "Samsung Galaxy A71", 171.0);
        Phone phone2 = new Phone("+380753650428", "Redmi Note 8 pro", 167.0);
        Phone phone3 = new Phone("+380937778899", "Google Pixel 8", 187.0);

        // 2. Виведення значень змінних на консоль
        System.out.println(phone1.number + " | " + phone1.model + " | " + phone1.weight);
        System.out.println(phone2.number + " | " + phone2.model + " | " + phone2.weight);
        System.out.println(phone3.number + " | " + phone3.model + " | " + phone3.weight);

        // 3. Виклик методів для кожного об'єкта
        phone1.receiveCall("Oleksandr");
        System.out.println("Number: " + phone1.getNumber());

        phone2.receiveCall("Maria");
        System.out.println("Number: " + phone2.getNumber());

        phone3.receiveCall("Ivan");
        System.out.println("Number: " + phone3.getNumber());

        // 4. Колекція ArrayList для збереження всієї інформації про абонентів
        ArrayList<String> subscribers = new ArrayList<>();
        subscribers.add("Subscriber: Oleksandr, Number: " + phone1.number + ", Model: " + phone1.model + ", Weight: " + phone1.weight);
        subscribers.add("Subscriber: Maria, Number: " + phone2.number + ", Model: " + phone2.model + ", Weight: " + phone2.weight);
        subscribers.add("Subscriber: Ivan, Number: " + phone3.number + ", Model: " + phone3.model + ", Weight: " + phone3.weight);

        // 5. Запис колекції у файл txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("subscribers.txt"))) {
            for (String info : subscribers) {
                writer.write(info);
                writer.newLine();
            }
            System.out.println("Information has been written to subscribers.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}