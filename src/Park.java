/*Создать класс Park с внутренним классом,
с помощью объектов которого можно хранить информацию об аттракционах, времени их работы и стоимости.*/


public class Park {

        class Attraction {
        private String name;
        private String workTime;
        private double price;
          //Имена классов с большой буквы всегда
        public Attraction(String name, String workTime, double price) {
            this.name = name;
            this.workTime =  workTime;
            this.price = price;
        }
    }
}
