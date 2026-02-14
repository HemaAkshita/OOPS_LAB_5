
import java.util.Scanner;

class EmployeeSalaryCalculator
{
    public static void main(String[] args)
    {
        System.err.println("Employee Salary Calculator");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of hours worked: ");
        float hoursWorked = scanner.nextFloat();    

       EmployeeSalary emp1 = new EmployeeSalary(hoursWorked);
       float grossSalary = emp1.grossSal();
       float tax = emp1.taxDeduction();
       float netSalary = emp1.netPay();
       System.out.println("Gross Salary: $" + grossSalary);
       System.out.println("Tax Deduction: $" + tax);
       System.out.println("Net Salary: $" + netSalary);
    }
}

class EmployeeSalary
{
    float grossSal;
    float tax;
    float netSal;

    EmployeeSalary(float no_of_hours)
    {
        grossSal = no_of_hours * 12;
    }
    
    float taxDeduction()
    {
        tax = grossSal * 0.15f;
        return  tax;
    }

    float netPay()
    {
        float tax = taxDeduction();
        float netSal = grossSal - tax;
        return netSal;
    }

    float grossSal()
    {
        return grossSal;
    }
}