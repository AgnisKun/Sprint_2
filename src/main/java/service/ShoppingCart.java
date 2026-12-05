package service;
import model.Food;

public class ShoppingCart {
    private Food[] basket;
    public ShoppingCart(Food[] basket){
        this.basket = basket;
    }

    public double CalculationCartBeforeDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < basket.length){
            totalCart = totalCart + (basket[i].getPrice() * basket[i].getAmount());
            i++;
        }
        return totalCart;
    }

    public double CalculationCartAfterDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < basket.length){
            totalCart = (totalCart + (basket[i].getPrice() * basket[i].getAmount()) * ((1 - basket[i].getDiscount() / 100)));
            i++;
        }
        return totalCart;
    }

    public double CalculationVegetarianProductWithoutDiscount(){
        double totalCart = 0;
        int i = 0;
        while (i < basket.length){
            if (basket[i].IsVegetarian()){
                totalCart = totalCart + (basket[i].getPrice() * basket[i].getAmount());
            }
            i++;
        }
        return totalCart;
    }
}
