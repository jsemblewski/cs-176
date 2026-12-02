package edu.monmouth.lab2;

import java.util.Arrays;
import java.util.ArrayList;

public class Lab2 {

    private static final int ARRAY_SIZE = 10;
    private static final int STUDENT_COUNT = 5;

    private int age;
    private String name;

    public Lab2(String name, int age) {
        setAge(age);
        setName(name);
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name + " " + age;
    }
    public static void main(String[] args) {

        //5. 
        int[] first = new int[ARRAY_SIZE];

        // 6
        Arrays.fill(first, 900);

        //7
        for (int i = 0; i < first.length; i++) {
            first[i] += i;
        }

        // 8.
        int[] second = Arrays.copyOf(first, 5);

        // 9.
        System.out.println(Arrays.toString(second));


        //10.
        Lab2 student1 = new Lab2("John", 20);
        Lab2 student2 = new Lab2("Zac", 22);
        Lab2 student3 = new Lab2("brian", 21);
        Lab2 student4 = new Lab2("mike", 18);
        Lab2 student5 = new Lab2("domenic", 19);

        // 11. 
        Lab2[] students = new Lab2[STUDENT_COUNT];

        // 12. 
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;
        students[3] = student4;
        students[4] = student5;

        // 13. 
        System.out.println(Arrays.toString(students));


        //14. 
        ArrayList<Integer> intList = new ArrayList<>();

        //15. 
        for (int i = 0; i < first.length; i++) {
            intList.add(first[i]);
        }

        // 16 
        System.out.println(intList);

        // 17
        int smallest = intList.get(0);

        for (int i = 0; i < intList.size(); i++) {
            if (intList.get(i) < smallest) {
                smallest = intList.get(i);
            }
        }

        System.out.println("smallest: " + smallest);


        // 18.
        ArrayList<Lab2> studentList = new ArrayList<>();

        // 19
        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);
        studentList.add(student4);
        studentList.add(student5);

        //20
        System.out.println("Number of students: " + studentList.size());

        //21
        Lab2 oldest = studentList.get(0);

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getAge() > oldest.getAge()) {
                oldest = studentList.get(i);
            }
        }

        System.out.println("Oldest: " + oldest);
    }
}
