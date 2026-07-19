import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] studentNames = new String[5];
        int[][] grades = new int[5][3];

        int menuChoice;
        String searchName;
        boolean found;
        int passedStudents;
        int passedSubjects;
        char letterGrade;

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter Student " + (i + 1) + " name: ");
            studentNames[i] = scanner.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.println("Enter Subject " + (j + 1) + " grade: ");
                grades[i][j] = scanner.nextInt();

                while (grades[i][j] < 0 || grades[i][j] > 100) {
                    System.out.println("Invalid grade.");
                    System.out.println("Enter Subject " + (j + 1) + " grade again: ");
                    grades[i][j] = scanner.nextInt();
                }
            }

            scanner.nextLine();
        }

        do {
            System.out.println("===== Main Menu =====");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students.");
            System.out.println("0. Exit");
            System.out.println("=====================");

            System.out.println("Enter your choice: ");
            menuChoice = scanner.nextInt();

            switch (menuChoice) {

                case 1:
                    for (int i = 0; i < 5; i++) {
                        System.out.println(studentNames[i]);
                    }
                    break;

                case 2:
                    for (int i = 0; i < 5; i++) {
                        System.out.println("Student Name: " + studentNames[i]);

                        for (int j = 0; j < 3; j++) {

                            if (grades[i][j] >= 85) {
                                letterGrade = 'A';
                            } else if (grades[i][j] >= 75) {
                                letterGrade = 'B';
                            } else if (grades[i][j] >= 65) {
                                letterGrade = 'C';
                            } else if (grades[i][j] >= 50) {
                                letterGrade = 'D';
                            } else {
                                letterGrade = 'F';
                            }

                            System.out.println("Subject " + (j + 1)
                                    + " Grade: " + grades[i][j]
                                    + "_" + letterGrade);
                        }
                    }

                    for (int j = 0; j < 3; j++) {
                        int sum = 0;

                        for (int i = 0; i < 5; i++) {
                            sum = sum + grades[i][j];
                        }

                        double average = sum / 5.0;

                        System.out.println("Subject " + (j + 1)
                                + " Average: " + average);
                    }

                    for (int j = 0; j < 3; j++) {
                        int highestGrade = grades[0][j];

                        for (int i = 1; i < 5; i++) {
                            if (grades[i][j] > highestGrade) {
                                highestGrade = grades[i][j];
                            }
                        }

                        System.out.println("Highest grade in Subject "
                                + (j + 1) + ": " + highestGrade);
                    }
                    break;

                case 3:
                    scanner.nextLine();

                    System.out.print("Enter student name: ");
                    searchName = scanner.nextLine();
                    found = false;

                    for (int i = 0; i < 5; i++) {
                        if (studentNames[i].equals(searchName)) {
                            System.out.println("Student found: " + studentNames[i]);
                            found = true;
                            break;
                        }
                    }

                    if (found == false) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    passedStudents = 0;

                    for (int i = 0; i < 5; i++) {
                        passedSubjects = 0;

                        for (int j = 0; j < 3; j++) {
                            if (grades[i][j] >= 50) {
                                passedSubjects++;
                            }
                        }

                        if (passedSubjects == 3) {
                            passedStudents++;
                        }
                    }

                    System.out.println("Number of passed students: "
                            + passedStudents);
                    break;

                case 0:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (menuChoice != 0);

        scanner.close();
    }
}