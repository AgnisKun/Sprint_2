package service;
import model.Food;

public class ShoppingCart {
    private Food[] Basket;
    public ShoppingCart(Food[] basket){
        this.Basket = basket;
    }

    public double CalculationCartBeforeDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < Basket.length){
            totalCart = totalCart + (Basket[i].getPrice() * Basket[i].getAmount());
            i++;
        }
        return totalCart;
    }

    public double CalculationCartAfterDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < Basket.length){
            totalCart = (totalCart + (Basket[i].getPrice() * Basket[i].getAmount()) * ((1 - Basket[i].getDiscount() / 100)));
            i++;
        }
        return totalCart;
    }

    public double CalculationVegetarianProductWithoutDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < Basket.length){
            if (Basket[i].IsVegetarian()){
                totalCart = totalCart + (Basket[i].getPrice() * Basket[i].getAmount());
            }
            i++;
        }
        return totalCart;
    }
}
