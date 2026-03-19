package javaTest.market.service;

public class FruitPrice {
    private static final int APPLE_PRICE = 8;    // 苹果8元/斤
    private static final int STRAWBERRY_PRICE = 13; // 草莓13元/斤
    private static final double STRAWBERRY_DISCOUNT = 0.8;
    private static final int Mongo_PRICE = 20; // 草莓13元/斤
    private static final int DISCOUNT_THRESHOLD = 100;
    private static final int DISCOUNT_AMOUNT = 10;
    public int calTotalPrice(int appleWeight,int strawBerryWeight){
        if (appleWeight < 0 || strawBerryWeight < 0) {
            throw new IllegalArgumentException("水果斤数不能为负数！");

        }
        int appleTotal = appleWeight * APPLE_PRICE;
        int strawberryTotal = strawBerryWeight * STRAWBERRY_PRICE;
        return appleTotal + strawberryTotal;
    }
    public int calTotalPrice2(int appleWeight,int strawBerryWeight,int mongoWeight){
        if (appleWeight < 0 || strawBerryWeight < 0 || mongoWeight < 0) {
            throw new IllegalArgumentException("水果斤数不能为负数！");

        }
        int appleTotal = appleWeight * APPLE_PRICE;
        int strawberryTotal = strawBerryWeight * STRAWBERRY_PRICE;
        int mongoTotal = mongoWeight * Mongo_PRICE;
        return appleTotal + strawberryTotal + mongoTotal;
    }

    public double calTotalPrice3(int appleWeight,int strawBerryWeight,int mongoWeight){
        if (appleWeight < 0 || strawBerryWeight < 0 || mongoWeight < 0) {
            throw new IllegalArgumentException("水果斤数不能为负数！");

        }
        double appleTotal = appleWeight * APPLE_PRICE;
        double strawberryTotal = strawBerryWeight * STRAWBERRY_PRICE;
        double mongoTotal = mongoWeight * Mongo_PRICE * STRAWBERRY_DISCOUNT;
        double totalPrice = appleTotal + strawberryTotal + mongoTotal;
        return Math.round(totalPrice * 100) / 100.0;
    }
    public double calTotalPrice4(int appleWeight,int strawBerryWeight,int mongoWeight){
        if (appleWeight < 0 || strawBerryWeight < 0 || mongoWeight < 0) {
            throw new IllegalArgumentException("水果斤数不能为负数！");

        }
        double appleTotal = appleWeight * APPLE_PRICE;
        double strawberryTotal = strawBerryWeight * STRAWBERRY_PRICE;
        double mongoTotal = mongoWeight * Mongo_PRICE * STRAWBERRY_DISCOUNT;
        double totalPrice = appleTotal + strawberryTotal + mongoTotal;

        int discountTimes = (int) (totalPrice / DISCOUNT_THRESHOLD); // 计算满减次数
        double finalTotal = totalPrice - (discountTimes * DISCOUNT_AMOUNT);

        return Math.round(finalTotal * 100) / 100.0;
    }


}
