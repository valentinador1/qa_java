package ru.yandex.practicum;

import com.example.Animal;
import com.example.Feline;
import org.junit.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;


public class FelineTest {



    @Test
    public void felineEatMeatReturns () throws Exception {
        Feline feline = new Feline();
        List<String> food = feline.eatMeat();
        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);

    }

    @Test
    public void felineGetFamilyReturns () throws Exception {
        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittensWithoutArgsReturnsOne() {
        Feline feline = new Feline();
        assertEquals(1, feline.getKittens());
    }

    @Test
    public void getKittensWithArgsReturnsNumber() {
        Feline feline = new Feline();
        assertEquals(5, feline.getKittens(5));
    }

}

