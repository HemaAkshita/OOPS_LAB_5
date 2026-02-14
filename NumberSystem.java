
import java.util.Scanner;

class HexaDecimal
{
    String number;

    HexaDecimal(String number)
    {
        this.number = number;
    }

    boolean isHexadecimal()
    {
        String hexDigits = "0123456789ABCDEF";
        for (int i = 0; i < number.length(); i++)
        {
            if (!hexDigits.contains(Character.toString(number.charAt(i))))
            {
                return false;
            }
        }
        return true;
    }
}

class NumberSystem
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hexInput = scanner.nextLine();

        HexaDecimal hexNumber = new HexaDecimal(hexInput);
        if (hexNumber.isHexadecimal())
        {
            System.out.println(hexInput + " is a valid hexadecimal number.");
        }
        else
        {
            System.out.println(hexInput + " is not a valid hexadecimal number.");
        }   
        
    }
}
