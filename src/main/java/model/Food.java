package model;

import model.constants.Discount;

public abstract class Food implements Discountable{
    protected int amount;
    protected double price;
    protected boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public double getTotal() {
        return amount * price;
    }

    public double getTotalWithDiscount() {
        return getTotal() * (1 - getDiscount() / 100);
    }

    @Override
    public double getDiscount() {
        return Discount.NO_DISCOUNT;
    }
}
