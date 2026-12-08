package ru;

public class Main {

    static class Student {
        int idNumber;
        String name;

        Student(int idNumber, String name) {
            this.idNumber = idNumber;
            this.name = name;
        }
    }

    public static void insertionSort(Student[] students) {

        for (int i = 1; i < students.length; i++) {

            Student current = students[i];
            int j = i - 1;

            while (j >= 0 &&
                    students[j].idNumber > current.idNumber) {

                students[j + 1] = students[j];
                j--;
            }

            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {

        Student[] students = {
                new Student(105, "Иван"),
                new Student(102, "Анна"),
                new Student(108, "Олег"),
                new Student(101, "Мария")
        };

        insertionSort(students);

        for (Student student : students) {
            System.out.println(
                    student.idNumber + " - " + student.name
            );
        }
    }
}
