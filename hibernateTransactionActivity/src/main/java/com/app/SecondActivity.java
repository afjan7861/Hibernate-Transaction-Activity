package com.app;

import com.app.entity.Address;
import com.app.entity.Student;
import com.app.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class SecondActivity {

    public static void main(String[] args) {

        Student student=new Student();
        student.setName("Arun");
        student.setCourse("Java Full Stack");


        Address address=new Address();
        address.setPin(226028);
        address.setAddress("Chinhat");
        address.setState("Uttar Pradesh");

        address.setStudent(student);
        student.setAddress(address);

        Transaction transaction=null;

        try(Session session= HibernateUtil.openFactory().openSession())
        {
            transaction=session.beginTransaction();

            session.persist(student);
            session.persist(address);

            transaction.commit();

            System.out.println("Record Inserted !");

        }catch (Exception e)
        {
            if (transaction!=null)
            {
               transaction.rollback();
            }

        }

    }
}
