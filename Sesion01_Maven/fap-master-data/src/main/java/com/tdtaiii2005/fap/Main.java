package com.tdtaiii2005.fap;

import com.tdtaiii2005.fap.entity.Student;
import com.tdtaiii2005.fap.entity.Subject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        //tao moi mon hoc
        Subject hsf = new Subject("HSF302", "HIBERNATE & SPRING FRAMWORK",3, 45);
        Subject swt = new Subject("SWT301","SOFTWARE TESTTING",3, 45);
        System.out.println("HSF302 INFOR: " + hsf.toString());
        System.out.println("SWT301 INFOR: " + swt.toString());
        //tao moi ho so sinh vien
        Student tai = new Student("SE1","Ta Duc Tai", 2005, 5.0);

        Student duc = new Student("SE2","Trinh Minh Duc", 2005, 5.0);
        System.out.println(tai.toString());
        System.out.println(duc.toString());
        //JSON - JAVASCRIPT OBJECT NOTATION
        // choi voi json , tu object va nguoc lai
        String anJson = new Jac
    }
}
