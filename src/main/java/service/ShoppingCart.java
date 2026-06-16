package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getSumWithoutDiscount() {
        double result = 0;
        for (Food item : items) {
            result += item.getTotal();
        }
        return result;
    }

    public double getSumWithDiscount() {
        double result = 0;
        for (Food item : items) {
            result += item.getTotalWithDiscount();
        }
        return result;
    }

    public double getSumForVegWithoutDiscount() {
        double result = 0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                result += item.getTotal();
            }
        }
        return result;
    }
}
