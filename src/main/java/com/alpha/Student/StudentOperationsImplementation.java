package com.alpha.Student;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class StudentOperationsImplementation implements StudentOperations {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
    EntityManager em = emf.createEntityManager();
    EntityTransaction et = em.getTransaction();
    Scanner sc = new Scanner(System.in);

    @Override
    public void addStudent() {
    	System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Standard: ");
        int standard = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        Student stu = new Student();
        stu.setName(name);
        stu.setStandard(standard);
        stu.setMarks(marks);

        et.begin();
        em.persist(stu);
        et.commit();

        System.out.println("Student Added Successfully!");
    }

    @Override
    public void findStudentById() {
    	System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student stu = em.find(Student.class, id);

        if (stu != null) {
            System.out.println("\n--- Student Found ---");
            System.out.println("ID       : " + stu.getId());
            System.out.println("Name     : " + stu.getName());
            System.out.println("Standard : " + stu.getStandard());
            System.out.println("Marks    : " + stu.getMarks());
        } else {
            System.out.println("Student Not Found!");
        }
    }

    @Override
    public void findStudentByName() {
        // your code here
    }

    @Override
    public void updateStudent() {
        // your code here
    }

    @Override
    public void deleteStudent() {
        // your code here
    }

    @Override
    public void displayAllStudents() {
        // your code here
    }
}
