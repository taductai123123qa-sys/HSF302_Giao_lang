package com.tdtaiii2005.healthy;

import com.tdtaiii2005.heath.core.BmiCaculator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        System.out.println("BMI 70kh 1.7m:" +
        new BmiCaculator().getBmi(70, 1.7));
    }
}
