package com.driver;

public class Pizza {

    private int price;
    private Boolean isVeg;
    private String bill;

    private boolean extraCheeseAdded;
    private boolean extraToppingsAdded;
    private boolean paperBagAdded;

    private int basePrice;
    private int cheesePrice;
    private int toppingsPrice;
    private int takeawayPrice;

    public Pizza(Boolean isVeg){
        this.isVeg = isVeg;
        this.extraCheeseAdded = false;
        this.extraToppingsAdded = false;
        this.paperBagAdded = false;
        this.cheesePrice = 80;
        this.takeawayPrice = 20;

        if(this.isVeg){
            this.basePrice = 300;
            this.toppingsPrice = 70;
        } else {
            this.basePrice = 400;
            this.toppingsPrice = 120;
        }

        this.price = this.basePrice;
        this.bill = "Base Price Of The Pizza: " + this.basePrice + "\n";
    }

    public int getPrice(){
        return this.price;
    }

    public void addExtraCheese(){
        if(!this.extraCheeseAdded){
            this.price += this.cheesePrice;
            this.extraCheeseAdded = true;
        }
    }

    public void addExtraToppings(){
        if(!this.extraToppingsAdded){
            this.price += this.toppingsPrice;
            this.extraToppingsAdded = true;
        }
    }

    public void addTakeaway(){
        if(!this.paperBagAdded){
            this.price += this.takeawayPrice;
            this.paperBagAdded = true;
        }
    }

    public String getBill(){
        if(this.extraCheeseAdded){
            this.bill += "Extra Cheese Added: " + this.cheesePrice + "\n";
        }
        if(this.extraToppingsAdded){
            this.bill += "Extra Toppings Added: " + this.toppingsPrice + "\n";
        }
        if(this.paperBagAdded){
            this.bill += "Paperbag Added: " + this.takeawayPrice + "\n";
        }
        this.bill += "Total Price: " + this.price + "\n";
        return this.bill;
    }
}
