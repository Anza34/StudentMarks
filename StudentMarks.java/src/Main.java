import java.util.Scanner;

 class StudentMarks {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         //Ask student name
         System.out.print(" Enter student name:");
         String name = scanner.nextLine();

         //Ask student marks
         System.out.println(" Enter subject 1 marks:");
         int marks1 = scanner.nextInt();

         System.out.println(" Enter subject 2 marks:");
         int marks2 = scanner.nextInt();

         System.out.println(" Enter subject 3 marks:");
         int marks3 = scanner.nextInt();

         //Combine marks
         int total = marks1 + marks2 + marks3;

         double average = total / 3.0;

         System.out.print("\nStudent Names:" + name);
         System.out.print("Total Marks:" + total);
         System.out.printf("Average Marks:%2f\n", average);

         scanner.close();
     }
 }