package model;

import model.constants.Discount;
import model.constants.Colour;

public class Apple extends Food{
    private String colour;

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(this.colour)) {
            return Discount.DISCOUNTREDAPPLE;
        } else {
            return 0;
        }
    }

    public Apple(int amount, double price, String colour){
        this.colour = colour;
        this.amount = amount;
        this.price = price;
        isVegetarian = true;
    }
}
