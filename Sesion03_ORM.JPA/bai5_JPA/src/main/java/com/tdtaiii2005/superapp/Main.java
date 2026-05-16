package com.tdtaiii2005.superapp;

import com.tdtaiii2005.superapp.entity.Lecturer;
import com.tdtaiii2005.superapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.tdtaiii2005.superapp");


    static void main(String[] args) {
        // insertStudent();// tao bang
        //getAllStudent(); // display all student
        insertLe();
        getAllLecturer();
    }

    public static void insertLe(){
        Lecturer taiTa = new Lecturer("Tai Ta",2005, 500_000_000);
        Lecturer xime = new Lecturer("XIME",2005, 30_000_000);
        EntityManager em = emf.createEntityManager();
         em.getTransaction().begin();
         em.persist(taiTa);
         em.persist(xime);
         em.getTransaction().commit();
         em.close();
    }

    public static void insertStudent(){
        //        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.tdtaiii2005.superapp");//gui thong so cau hinh Server, Nha thau JPA: Hibernate, nha thau cho JPA class lo
        EntityManager em = emf.createEntityManager();
        //tao ra 1 object dung de quan ly cac entity class ~ map ngang sang table . Class Student chiu su quan li cua em/EntityManager
        //em/EntityManager se lo CRUD tren 1 table nao do.
        //chuan bi data
        Student an = new Student("SE1","AN NGUYỄN", 2004, 8.6);
        Student cuong = new Student("SE2","CƯỜNG NGUYỄN", 2005, 8.8);

//        gọi sếp ENtity manager
        em.getTransaction().begin();//băt buộc phải có transaction khi có sự thay đổi trong DB
        em.persist(an);     //create table diễn ra ngầm
        em.persist(cuong);  // gọi là code first, code
        em.getTransaction().commit();
        //hoặc insert cả 3dđữa, hoặc không đứa nào
        //select thì không cần, vè ko làm thay đôỉ DB
        em.close();
//




    }

    public static  void getAllLecturer(){
        EntityManager em = emf.createEntityManager();
        List<Lecturer> result =  em.createQuery("FROM Lecturer", Lecturer.class).getResultList();
        System.out.println("List Lecturer:");
        for(Lecturer le : result){
            System.out.println(le);
        }
    }
    public static void getAllStudent(){

        EntityManager em = emf.createEntityManager();
        List<Student> result = em.createQuery("From Student", Student.class).getResultList();
        System.out.println("List Student :");
        for(Student s : result){
            System.out.println(s);
        }
        emf.close();
    }
}
