public class Main {
    public static void main(String[] args) {

        RentalSystem rentalSystem = new RentalSystem();
        Car car1 = new Car("C001","Audi","freber",1650);
        Car car2 = new Car("C002","Mahendra","Thar",1000);
        Car car3 = new Car("C003","Farari","Porsche",1300);
        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);

        rentalSystem.menu();

    }
}