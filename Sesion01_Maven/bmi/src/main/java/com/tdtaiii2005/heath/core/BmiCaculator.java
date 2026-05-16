package com.tdtaiii2005.heath.core;

public class BmiCaculator {
    //ham static tinh chi so khoi co the dựa trên chiều cao và cân nặng
    // bmi = cân nặng / chiều cao^2
//    bmi < 18.5 ốm
//    bmi : 18.5 ... 24.9 : chuẩn
//    bmi > 25 béo

    public double getBmi(double weight, double height){
        return weight / (height * height);
    }
}
