
class Student
{
    double avg;
    String stName;
    Student(String name)
    {
        stName = name;
    }    

    double average(double marks1, double marks2, double marks3)
    {
        avg = (marks1 + marks2 + marks3) / 3;
        return avg;
    }

    boolean isPassed()
    {
        if (avg >= 50)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    String getName()
    {
        return stName;
    }

}

class ClassroomA
{
    public static void Main(String[] args)
    {
        Student student1 = new Student("John");
        double averageMarks = student1.average(85, 90, 78);
        
        System.out.println("Student Name: " + student1.getName());
        System.out.println("Average Marks: " + averageMarks);

        if (student1.isPassed())
        {
            System.out.println("Status: Passed");
        }
        else
        {
            System.out.println("Status: Failed");
        }

    }
}