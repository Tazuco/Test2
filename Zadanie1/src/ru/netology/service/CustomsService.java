package ru.netology.service;

public class CustomsService {

    public static final int Price_Per_Duty = 100;

        public static int calculateCustoms(int price, int weight){
            return (price / 100) + (weight * Price_Per_Duty);

        }
}
