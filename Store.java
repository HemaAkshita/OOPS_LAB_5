
import java.util.Scanner;

class Product
{
    String productID;
    String productName;
    String productCategoryID;
    double productPrice;

    Product(String productID, String productName, String productCategoryID, double productPrice)
    {
        this.productID = productID;
        this.productName = productName;
        this.productCategoryID = productCategoryID;
        this.productPrice = productPrice;
    }

}

class ElectricalProduct extends Product
{
    double voltage;
    double power;
    ElectricalProduct(String productID, String productName, String productCategoryID, double productPrice, double voltage, double power)
    {
        super(productID, productName, productCategoryID, productPrice);
        this.voltage = voltage;
        this.power = power;
    }

    void updateElectricalProductDetails(double voltage, double power)
    {
        this.voltage = voltage;
        this.power = power;
    }

    void displayElectricalProductDetails()
    {
        System.out.println("Electrical Product Details:");
        System.out.println("---------------------------");
        System.out.println("Product ID: " + productID);
        System.out.println("Product Name: " + productName);
        System.out.println("Product Category ID: " + productCategoryID);
        System.out.println("Product Price: " + productPrice);
        System.out.println("Voltage: " + voltage);
        System.out.println("Power: " + power);
    }
}

class Store
{
    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String productID = scanner.nextLine();  
        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter Product Category ID: ");
        String productCategoryID = scanner.nextLine();
        System.out.print("Enter Product Price: ");
        double productPrice = scanner.nextDouble();
        System.out.print("Enter Voltage: ");
        double voltage = scanner.nextDouble();
        System.out.print("Enter Power: ");
        double power = scanner.nextDouble();

        ElectricalProduct WashingMachine = new ElectricalProduct(productID, productName, productCategoryID, productPrice, voltage, power);
        WashingMachine.displayElectricalProductDetails();
        WashingMachine.updateElectricalProductDetails(220, 1500);
        WashingMachine.displayElectricalProductDetails();

    }
}