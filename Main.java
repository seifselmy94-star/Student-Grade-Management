import java.util.Scanner;

public class Main {
//    public static final java.io.PrintStream  =System.out;
//    public static final String  ="";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3];
        for (int i = 0; i < names.length; i++) {
            System.out.println("inter name " + (i + 1));
            names[i] = scanner.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.println("inter your grade " + names[i] + " subject " + (j + 1));
                grades[i][j] = scanner.nextInt();
                while (grades[i][j] > 100 || grades[i][j] < 0) {
                    System.out.println("Invalid grade");
                    System.out.println("inter grade again ");
                    grades[i][j] = scanner.nextInt();
                }

            }
            scanner.nextLine();
        }
        int choice = -1;
        while (choice != 0) {
            System.out.println("1. Show all students names");
            System.out.println("2. Show all students grades in each subject");
            System.out.println("3. Search student by name");
            System.out.println("4. Count passed students");
            System.out.println("5. Average and Highest grade");
            System.out.println("6. Showb letter grades");
            System.out.println("0. Exit");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    for (int i = 0; i < names.length; i++) {
                        System.out.println("students names :" + i + 1 + names[i]);
                    }
                    break;
                case 2:

                    for (int i = 0; i < grades.length; i++) {
                        System.out.println("students names " + names[i]);
                        for (int j = 0; j < grades[i].length; j++) {
                            System.out.println("students grades " + grades[i][j]);

                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    scanner.nextLine();
                    System.out.println("inter name ");
                    String name = scanner.nextLine();
                    boolean found = false;
                    for (int i = 0; i < names.length; i++) {
                        if (name.equals(names[i]))
                            System.out.println("Name " + names[i]);
                        for (int j = 0; j < grades[i].length; j++) {
                            System.out.println("subject " + (j + 1) + ":" + grades[i][j]);
                        }
                        found = true;
                    }
                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;
                case 4:
                    int count = 0;
                    for (int i = 0; i < grades.length; i++) {
                        boolean ispassed = true;
                        for (int j = 0; j < grades[i].length; j++) {
                            if (grades[i][j] < 50)
                                ispassed = false;
                        }
                        if (ispassed)
                            count++;
                    }
                    System.out.println("count passed Student =" + count);
                    break;

                case 5:
                    for (int i = 0; i < names.length; i++) {
                        System.out.println(names[i]);
                        for (int j = 0; j < grades[i].length; j++) {
                            int g = grades[i][j];
                            char letter;
                            if (g > 85) {
                                letter = 'A';
                            } else if (g >= 75) {
                                letter = 'B';
                            } else if (g >= 65) {
                                letter = 'c';
                            } else if (g > 50) {
                                letter = 'D';
                            } else {
                                letter = 'F';
                            }
                            System.out.println("subject :" + (j + 1) + ":" + letter);
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid choice");

            }

        }
    }
}