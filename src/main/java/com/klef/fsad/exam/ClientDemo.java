package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    static SessionFactory sf;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        sf = cfg.buildSessionFactory();

        int choice;

        do
        {
            System.out.println("\n----- Hibernate HQL Operations -----");
            System.out.println("1. Insert Movie");
            System.out.println("2. Update Movie");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    insertMovie();
                    break;

                case 2:
                    updateMovie();
                    break;

                case 3:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=3);

        sf.close();
    }

    // Insert Method
    public static void insertMovie()
    {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        Movie m = new Movie(id,name,date,status);

        session.save(m);

        tx.commit();
        session.close();

        System.out.println("Movie Inserted Successfully");
    }

    // Update Method using HQL positional parameters
    public static void updateMovie()
    {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Movie ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Status: ");
        String status = sc.nextLine();

        Query q = session.createQuery("update Movie set name=?1, status=?2 where id=?3");

        q.setParameter(1,name);
        q.setParameter(2,status);
        q.setParameter(3,id);

        int rows = q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Rows Updated : " + rows);
    }
}