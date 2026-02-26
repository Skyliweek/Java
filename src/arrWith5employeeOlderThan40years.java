/*2) Создать массив из 5 сотрудников.
Пример:
// вначале объявляем массив объектов
Person[] persArray = new Person[5];
// потом для каждой ячейки массива задаем объект
persArray[0] = new Person("Ivanov Ivan", "Engineer",
               "ivivan@mailbox.com", "892312312", 30000, 30);
persArray[1] = new Person(...);
...
persArray[4] = new Person(...);
С помощью цикла вывести информацию только о сотрудниках старше 350 лет. */

public class arrWith5employeeOlderThan40years {
    public static void main(String[] args) {
        //тут создали массив
        Employee[] empArray = new Employee[5];
           fillArray(empArray);
           //empArray — это переменная,мы её в main создали строкой ранее
        //методу fillArray не видно, что мы там создали, поэтому мы в него
        //запихиваем в аргументы empArray, говоря "вот массив,данные клади туда"

        for (int i=0; i<empArray.length; i++){
            if (empArray[i].getAge()>350){
                System.out.println(empArray[i]);
            }
        }

            }

        //тут мы в каждую ячейку массива засовываем данные сотрудника
        public static void fillArray (Employee[] empArray) {
            empArray[0] = new Employee("Леонид", "Каневский", "Актёр", "leonidkanevskii@mail.ru",
                    "85624712358", 890000, 86);
            empArray[1] = new Employee("Федор", "Достоевский", "Писатель", "alwaysindepression@mail.ru",
                    "712385436846", 500, 204);
            empArray[2] = new Employee("Чак", "Паланик", "Писатель", "iwrotemorethajustfightclub@mail.ru",
                    "846413213135", 67431451, 64);
            empArray[3] = new Employee("Елизавета", "Батори", "Графиня", "lovevirginsblood@mail.ru",
                    "8456134610", 781212652, 465);
            empArray[4] = new Employee("Геральт", "Из Ривии", "Ведьмак", "loveyenniferandkillmonsters@mail.ru",
                    "1234567890", 934625, 815);
        }

        //это мы выделяем место под класс employee
        static class Employee {
            private String firstName;
            private String lastName;
            private String position;
            private String mail;
            private String phoneNumber;
            private int salary;
            private int age;

            //тут мы делаем конструктор см. в Sotrudnic объяснения
            public Employee(String firstName, String lastName, String position, String mail, String phoneNumber, int salary, int age) {
                this.firstName = firstName;
                this.lastName = lastName;
                this.position = position;
                this.mail = mail;
                this.phoneNumber = phoneNumber;
                this.salary = salary;
                this.age = age;
            }
            public int getAge(){
                return age;
            }
            @Override
            public String toString(){
            return "Имя: " + firstName+ ", Фамилия: " + lastName + ", Должность: " + position + ", Email: "+ mail + ", Номер телефона: " + phoneNumber +
                    ", Заработная плата: " + salary+ ", Возраст: " + age + ".";
            }
        }
    }