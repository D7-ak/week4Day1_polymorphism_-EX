import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Vehicle> rentedCars = new ArrayList<>();
        while (true) {
            try {
                System.out.println("Vehicle Rental System   \n" +
                        "1. Rent a Car   \n" +
                        "2. Rent a Bike   \n" +
                        "3. Rent a Truck   \n" +
                        "4. View Rented Vehicles   \n" +
                        "5. Exit  \n" +
                        "Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice){
                    case 1:
                        System.out.println("Enter Car Model: ");
                        String model = sc.nextLine();
                        System.out.println("Enter Rental Days: ");
                        int days = sc.nextInt();
                        if (days>31||days<1){
                            throw new IllegalArgumentException("please enter a number in the range 1-31 Days");
                        }
                        rentedCars.add(new Car(model,days));
                        break;
                    case 2:
                        System.out.println("Enter bike Brand: ");
                        String brand = sc.nextLine();
                        System.out.println("Enter Rental Hours: ");
                        int hours = sc.nextInt();
                        if(hours>168||hours<1){
                            throw new IllegalArgumentException("please enter a number in the range 1-168 Hours");
                        }
                        rentedCars.add(new Bike(brand,hours));
                        break;
                    case 3:
                        System.out.println("Enter truck Type: ");
                        String type = sc.nextLine();
                        System.out.println("Enter Rental weeks: ");
                        int weeks = sc.nextInt();
                        if(weeks>24||weeks<1){
                            throw new IllegalArgumentException("please enter a number in the range 1-24 Weeks");
                        }
                        rentedCars.add(new Truck(type,weeks));
                        break;
                    case 4:
                        for (Vehicle v : rentedCars){
                            v.displayDetails();
                            System.out.println("----------------------------");
                        }
                        break;
                    case 5:
                        System.out.println("Thank you for using." +
                                "\nHave a nice day...");
                        sc.close();
                        System.exit(0);
                    default:
                        System.out.println("invalid! please enter a valid number (1-5)");
                }


            } catch (InputMismatchException e) {
                System.out.println("please enter a number");
            }
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}