import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RentalSystem {
    private List<Car> carList;
    private List<Customer> customerList;
    private List<Rental> rentalList;

    public RentalSystem(){
        carList = new ArrayList<>();
        customerList = new ArrayList<>();
        rentalList = new ArrayList<>();
    }

    public void addCar(Car car){
        carList.add(car);
    }

    public void addCustomer(Customer customer){
        customerList.add(customer);
    }

    public void rentCar(Car car,Customer customer, int days){
        if(car.isAvailable()){
            car.rent();
            Rental rental = new Rental(car,customer,days);
            rentalList.add(rental);
            System.out.println("Car has been given for Rent");
        }else{
            System.out.println("Car is no Avalaible for Rent");
        }
    }

    public void returnCar(Car car){
        car.returnCar();
        Rental rentalToRemove = null;
        for(Rental rental : rentalList){
            if(rental.getCar()==car){
                rentalToRemove=rental;
                break;
            }
        }
        if(rentalToRemove!=null){
            rentalList.remove(rentalToRemove);
            System.out.println("Car Returned Succesfully");
        }else{
            System.out.println("Car was not Rented");
        }
    }

    public void menu(){
        Scanner scn = new Scanner(System.in);
        while(true){
            System.out.println("===== Car Rental System =====");
            System.out.println("1. Rent Car");;
            System.out.println("2. Return Car");
            System.out.println("3. Exit");

            System.out.println("Enter Your Choice");
            int choice = scn.nextInt();
            scn.nextLine();
            switch (choice){
                case 1 : {
                    System.out.println("\n=== Rent a Car ===\n");
                    System.out.print("Enter Your Name : ");
                    String customerName = scn.nextLine();

                    System.out.println("\nAvailable Cars:\n");
                    for (Car car : carList) {
                        if (car.isAvailable()) {
                            System.out.println(car.getCarId() + " - " + car.getBrand() + " " + car.getModel());
                        }
                    }

                    System.out.print("Enter the Car ID you want to Rent : ");
                    String carId = scn.nextLine();

                    System.out.print("Enter the number of Days for Rental : ");
                    int rentalDays = scn.nextInt();
                    scn.nextLine();

                    Customer newCustomer = new Customer("CUS" + (customerList.size() + 1), customerName);
                    addCustomer(newCustomer);

                    Car selectedCar = null;
                    for (Car car : carList) {
                        if (car.getCarId().equals(carId) && car.isAvailable()) {
                            selectedCar = car;
                            break;
                        }
                    }

                    if(selectedCar!=null){
                        double totalPrice = selectedCar.calculatePrice(rentalDays);
                        System.out.println("\n===Rental Information===\n");
                        System.out.println("Customer ID : "+newCustomer.getCustomerId());
                        System.out.println("Custmer Name : "+newCustomer.getName());
                        System.out.println("Car : "+selectedCar.getBrand()+" "+selectedCar.getModel());
                        System.out.println("Rental Days : "+rentalDays);
                        System.out.println("Total Price : $ %.2f%n"+totalPrice);

                        System.out.println("\nConfirm Rental (Y/N) : ");
                        String confirm = scn.nextLine();

                        if(confirm.equalsIgnoreCase(("Y"))){
                            rentCar(selectedCar,newCustomer,rentalDays);
                            System.out.println("\nCar Rented Succesfully");
                        }else{
                            System.out.println("\nRental Canceled");
                        }
                    }else{
                        System.out.println("\nInvalid Car Selection or CAr not Available");
                    }
                }
                case 2 :{
                    System.out.println("\n=== Return a Car ===\n");
                    System.out.println("Enter the Car ID you want to Return : ");
                    String carId = scn.nextLine();

                    Car carToReturn = null;
                    for(Car car : carList){
                        if(car.getCarId().equals(carId)  &&  !car.isAvailable()){
                            carToReturn = car;
                            break;
                        }
                    }

                    if(carToReturn!=null){
                        Customer customer = null;
                        for(Rental rental : rentalList){
                            if(rental.getCar()==carToReturn){
                                customer = rental.getCustomer();
                                break;
                            }
                        }

                        if(customer!=null){
                            returnCar(carToReturn);
                            System.out.println("Car Returned succesfully by : " + customer.getName());
                        }else{
                            System.out.println("Car was not Returned or Rental information is missing");
                        }
                    }else{
                        System.out.println("Invalid Car ID or Car is not Rented");
                    }
                }
                case 3:{
                    break;
                }
                default:{
                    System.out.println("Invalid Choice , Please Choose a valid option");
                }
            }
            System.out.println("Thank You for Using he Car Retal System");
        }

    }
}
