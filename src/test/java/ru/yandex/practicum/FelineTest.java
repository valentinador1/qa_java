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
    public void getChildWithoutArgsReturnsOne() {
        Feline feline = new Feline();
        assertEquals(1, feline.getChild());
    }

    @Test
    public void getChildWithArgsReturnsNumber() {
        Feline feline = new Feline();
        assertEquals(5, feline.getChild(5));
    }


     @Test
        public void spyFelineGetKittensWithoutArgs() {
        Feline feline = new Feline();
        Feline felineSpy = Mockito.spy(feline);

        int kittens = felineSpy.getKittens();

        assertEquals(1, kittens);
        verify(felineSpy, times(1)).getKittens();
    }
    @Test
    public void spyFelineGetKittensWithArgs() {
        Feline feline = new Feline();
        Feline felineSpy = Mockito.spy(feline);

        int kittens = felineSpy.getKittens(3);

        assertEquals(3, kittens);
        verify(felineSpy, times(1)).getKittens(3);
    }
}

