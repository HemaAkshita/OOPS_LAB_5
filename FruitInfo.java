import java.util.Scanner;

class FruitInfo
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter fruit name - 1: ");
        String fruitName1 = scanner.nextLine();
        System.out.print("Enter fruit type -1 (single/bunched): ");
        String fruitType1 = scanner.nextLine();
        System.out.print("Enter price of fruit 1: ");
        float price1 = scanner.nextFloat();

        scanner.nextLine(); 

        System.out.print("Enter fruit name - 2: ");
        String fruitName2 = scanner.nextLine();
        System.out.print("Enter fruit type -2 (single/bunched): ");
        String fruitType2 = scanner.nextLine();
        System.out.print("Enter price of fruit 2: ");
        float price2 = scanner.nextFloat();

        Fruit fruit1 = new Fruit(fruitName1, fruitType1, price1);
        fruit1.displayFruit();

        Fruit fruit2 = new Fruit(fruitName2, fruitType2, price2);
        fruit2.displayFruit();
    }
}

class Fruit
{
    String fruitname;
    String fruitType;
    float price;

    Fruit(String fruitname, String fruitType, float price)
    {
        this.fruitname = fruitname;
        this.fruitType = fruitType;
        this.price = price;
    }

    void displayFruit()
    {
        System.out.println("Fruit Information:");
        System.out.println("Fruit Name: " + fruitname);
        System.out.println("Fruit Type: " + fruitType + "fruit");
        System.out.println("Price: " + price+"\n");
    }

}