package ru.yandex.practicum;

import com.example.Feline;
import com.example.Lion;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class LionTest {


    @Test
    public void lionFemaleHasNoMane() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        Lion lion = new Lion("Самка", felineMock);
        assertFalse(lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void lionThrowsExceptionForInvalidSex() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        new Lion("Другое", felineMock);
    }

    @Test
    public void getKittensReturnsOne() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", felineMock);
        assertEquals(1, lion.getKittens());
    }

    @Test
    public void getKittensCallsFelineChildMethod() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", felineMock);
        lion.getKittens();

        verify(felineMock, times(1)).getKittens();
    }

    @Test
    public void getFoodReturnsFoodList() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getFood("Хищник"))
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самка", felineMock);
        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    @Test
    public void getFoodCallsFelineGetFoodMethod() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getFood("Хищник"))
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самец", felineMock);
        lion.getFood();

        verify(felineMock, times(1)).getFood("Хищник");
    }
}
