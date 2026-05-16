package com.tdtaiii2005.superapp;

import com.tdtaiii2005.superapp.entity.Lecturer;
import com.tdtaiii2005.superapp.entity.Student;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.tdtaiii2005.superapp");


    static void main(String[] args) {
         insertStudent();// tao bang
        //getAllStudent(); // display all student
        insertLe();
        //getAllLecturer();
        searchLecturer();
        //remove();
        findById();
        update();
    }


    public static void update(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Lecturer x  = em.find(Lecturer.class,1);
        Student s = em.find(Student.class,"SE1");
        //em.remove(x);
        //em.remove(s);
        x.setSalary(2000);
        s.setGpa(10.0);
        em.getTransaction().commit();
        System.out.println("update successfully");

        //nếu hàm trả về object ra có quyền chấm tiếp thay v khai baáo biến để hứng sau đó chấm tiếp
    }


//    EntityManger là ông sếp quản lí các Entity ~  là các class có @Entity và quản lí các onject tạo ra từ class Entity: có thể persit(): thêm, xóa remove(),
//    cập nhật merger; tìm theo PK find()

    public static void remove(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Lecturer x  = em.find(Lecturer.class,1);
        Student s = em.find(Student.class,"SE1");
        em.remove(x);
        em.remove(s);
        em.getTransaction().commit();
        System.out.println("Delete successfully");

        //nếu hàm trả về object ra có quyền chấm tiếp thay v khai baáo biến để hứng sau đó chấm tiếp
    }


    public static void findById(){
            EntityManager em = emf.createEntityManager();
            Lecturer x  = em.find(Lecturer.class,1);
            Student s = em.find(Student.class,"SE1");
            System.out.println("Lecturer info:" + x);
        System.out.println("Student info:" + s);

            //nếu hàm trả về object ra có quyền chấm tiếp thay v khai baáo biến để hứng sau đó chấm tiếp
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

    //JPQL:     JAVA PERSISTENCE QUERY LANGUAGE
    //LAF PHIÊN BẢN ĐỘ TỪ SQL NHƯNG DÀNH CHO OOP, OBJECT
    //HIBERNATE CX CÓ PHIÊN BẢN RIÊNG LÀ HQL
    //SQL : SELECT * FROM LECTURER
    //JPQL : FROM LECTURE
//           SELECT lec  FROM LECTURE lec
//                với mỗi dòng/record lấy từ bảng lecturer
//                ta new nó trong RAM, new Lecturer() và gọi vùng new này là lec,  thức là lec = new Lecturer() và lặp lại
//                cho toàn bộ record trong table Lecturer
//                  add kết quả đọc từ Table vào kết quả cuối cùng dùng dòng lệnh SELECT lec
//                  SELECT lec

    public static  void getAllLecturer(){
        //luôn cần có người quản lí các entity
        //vieetsts câu SQL style object, gọi là JPQL, HQL khá giống SQL truyền thống, nhưng làm việc, select, thao tác trên object trên cái class Entity chứ không quan tâm đến tên côt trong table trong database

        EntityManager em = emf.createEntityManager();
        List<Lecturer> result =  em.createQuery("FROM Lecturer", Lecturer.class).getResultList();
        //Lecturer trong đây là class Lecturer, là Object hết, chứ không phải tên table trong database

        //biểu chứ LAMBDA- LAMBDA Expresion, dính dáng chặt chẽ đến STREAM-AIP,  CƠ CHẾ XỬ LÍ NHIỀU DỮ LIỆU TRONG RAM

//        System.out.println("List Lecturer:");
//        for(Lecturer le : result){
//            System.out.println(le);
//        }
        //DEMO BIỂU THỨC LAMBDA
        System.out.println("DEMO LAMBDA");
        result.forEach(lecturer ->
        {
//          System.out.println(lecturer);
            for(int a = 1; a <= 100; a++){
                 System.out.println(a + " ");
            }
        });
    }
    public static void getAllStudent(){

        EntityManager em = emf.createEntityManager();
        List<Student> result = em.createQuery("From Student", Student.class).getResultList();
        System.out.println("List Student :");
        for(Student s : result){
            System.out.println(s);
        }

    }
    public static void searchLecturer(){
        EntityManager em = emf.createEntityManager();
            List<Lecturer> result  = em.createQuery("SELECT x FROM Lecturer x WHERE x.name LIKE :pName", Lecturer.class).setParameter("pName", "%i%").getResultList();
        System.out.println("100 lần");
            for(Lecturer x : result){
                System.out.println(x);
            }
        //nếu hàm trả về object ra có quyền chấm tiếp thay v khai baáo biến để hứng sau đó chấm tiếp
    }
}
