/*1) Создать класс "Сотрудник" с полями: ФИО, должность, email, телефон, зарплата, возраст.

Конструктор класса должен заполнять эти поля при создании объекта.
Внутри класса «Сотрудник» написать метод, который выводит информацию об объекте в консоль. */
/* Пошаговое выполнение программы
Запуск: Компьютер заходит в класс Sotrudnic и ищет команду main.

Создание: Он видит команду new Employee(...). Он берет чертеж Employee и создает в памяти компьютера новый объект — "анкету" Леонида Каневского.
Заполняет туда все данные.

Сохранение: Этот объект сохраняется в переменную с именем emp.

Вызов метода: Выполняется команда emp.printInfo();. Это значит: "Эй, объект emp, выполни свою команду printInfo".

Печать: Метод printInfo внутри себя говорит: System.out.println(this);. Слово this означает "самого себя".
То есть сотрудник говорит компьютеру: "Напечатай меня".

Преобразование в текст: Так как мы пытаемся напечатать объект, Java автоматически вызывает наш хитрый метод toString.
 Этот метод собирает красивую строку из всех полей.*/

public class Sotrudnic {
    public static void main(String args[]) {
        Employee emp = new Employee("Леонид", "Каневский", "Семёнович", "Актёр", "Leonid.Kanevskii@mail.ru", "89836571592", 865654, 86);
        emp.printInfo();
    }

//это создание класса, мы говорим программе "выдели под это место"
    static class Employee {
        private final String firstName;
        private final String lastName;
        private final String surName;
        private final String position;
        private final String email;
        private final String phoneNumber;
        private final int salary;
        private final int age;
//следующее это конструктор
//Что мы говорим программе:"Когда кто-то захочет создать нового сотрудника (объект Employee)
// и передаст нам его данные (имя, фамилию, возраст и т.д.),
// мы должны взять эти переданные значения
// и положить их в соответствующие ячейки памяти (поля) именно этого создаваемого объекта". (это инициализация)
        public Employee(String firstName, String lastName, String surName, String position, String email,
                        String phoneNumber, int salary, int age) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.surName = surName;
            this.position = position;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.salary = salary;
            this.age = age;
        }

        public void printInfo() {
            System.out.println(this);
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "firstName = '" + firstName + '\'' +
                    ", lastName = '" + lastName + '\'' +
                    ", surName = '" + surName + '\'' +
                    ", position = '" + position + '\'' +
                    ", email = '" + email + '\'' +
                    ", phoneNumber = '" + phoneNumber + '\'' +
                    ", salary = '" + salary + '\'' +
                    ", age = '" + age + '}';

        }
    }
}

