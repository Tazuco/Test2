package ru.netology.service;

public class CustomsService {

    public static final int PRICE_PER_DUTY = 100;

        public static int calculateCustoms(int price, int weight){
            return (price / 100) + (weight * PRICE_PER_DUTY);

        }
}
