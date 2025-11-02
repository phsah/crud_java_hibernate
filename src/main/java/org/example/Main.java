package org.example;

import org.example.entities.CategoryEntity;
import org.example.utils.HibernateHelper;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        var sessionFactory = HibernateHelper.getSessionFactory();

        CreateEntity(sessionFactory, "New Entity");
        ReadEntity(sessionFactory, 1);
        UpdateEntity(sessionFactory, 1, "Updated Entity");
        ReadEntity(sessionFactory, 1);
        RemoveEntity(sessionFactory, 1);
        ReadEntity(sessionFactory, 1);

        sessionFactory.close();
    }

    public static void CreateEntity(SessionFactory sessionFactory, String name) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            CategoryEntity category = new CategoryEntity();
            category.setName(name);
            session.persist(category);

            session.getTransaction().commit();
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void RemoveEntity(SessionFactory sessionFactory, int id) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            CategoryEntity category = session.find(CategoryEntity.class, id);
            if(category != null) {
                session.remove(category);
            }

            session.getTransaction().commit();
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void UpdateEntity(SessionFactory sessionFactory, int id, String name) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            CategoryEntity category = session.find(CategoryEntity.class, id);
            if(category != null) {
                category.setName(name);
            }

            session.getTransaction().commit();
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void ReadEntity(SessionFactory sessionFactory, int id) {
        try (Session session = sessionFactory.openSession()) {
            CategoryEntity category = session.find(CategoryEntity.class, id);
            if(category != null) {
                System.out.println(category.getName());
            }
            else {
                System.out.println("Category not found");
            }
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
