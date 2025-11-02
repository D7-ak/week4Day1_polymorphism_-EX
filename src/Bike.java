public class Bike implements Vehicle{
    private String brand;
    private int hours;

    public Bike(String brand, int hours) {
        this.brand = brand;
        this.hours = hours;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public double calculateRentalCoast() {
        return hours*10;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike brand: "+brand+
        "\nHourly rental rate: $10" +
                "\nRental coast: $"+calculateRentalCoast());
    }
}
