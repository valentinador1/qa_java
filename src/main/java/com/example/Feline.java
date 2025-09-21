package com.example;

import java.util.List;

public class Feline extends Animal implements Predator,ChildManager {

    @Override
    public List<String> eatMeat() throws Exception {
        return getFood("Хищник");
    }

    @Override
    public String getFamily() {
        return "Кошачьи";
    }
    @Override
    public int getChild() {
        return getKittens(1);
    }

    @Override
    public int getChild(int number) {
        return getKittens(number);
    }

    public int getKittens() {
        return getKittens(1);
    }

    public int getKittens(int kittensCount) {
        return kittensCount;
    }

}
