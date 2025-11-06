package com.app.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {

    private static SessionFactory sessionFactory=getSessionFactory();

    private static SessionFactory getSessionFactory() {

        try {
            if (sessionFactory==null) {

                StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure().build();
                MetadataSources sources=new MetadataSources(ssr);
                Metadata metadata=sources.getMetadataBuilder().build();
                sessionFactory=metadata.getSessionFactoryBuilder().build();
            }
            return sessionFactory;
        }
        catch (Exception e) {
            throw new ExceptionInInitializerError();
        }
    }
    public static SessionFactory openFactory() {
        return getSessionFactory();
    }
    public static void shutDown() {
        getSessionFactory().close();
    }
}
