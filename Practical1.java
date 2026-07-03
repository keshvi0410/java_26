public class Practical1{
    public static void main(String[] args){
        //hello world
        System.out.println("Hello world");
        System.out.println();

        //Variables and data types
        int age=20;
        double salary=35000.75;
        char grade='A';
        boolean isStudent=true;
        String name="Rahul";

        System.out.println("Name:"+name);
        System.out.println("Age:"+20);
        System.out.println("Salary:"+ salary);
        System.out.println("Grade:"+grade);
        System.out.println("Student:"+isStudent);
        System.out.println();

        //implicit type casting
        int number=50;
        double result=number;

        System.out.println("Implicit type casting");
        System.out.println("Integer Value:"+number);
        System.out.println("Converted to decimal:"+result);
        System.out.println();

        //Explicit type casting
        double marks=89.75;
        int totalMarks=(int)marks;
        System.out.println("Explicit type casting");
        System.out.println("Double value:"+marks);
        System.out.println("Converted to integer:"+totalMarks);

    }
}