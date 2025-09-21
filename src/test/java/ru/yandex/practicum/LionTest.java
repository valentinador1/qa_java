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
    public void lionMaleHasMane() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        Lion lion = new Lion("Самец", felineMock);
        assertTrue(lion.doesHaveMane());
    }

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
    public void getKittensUsesFelineChildMethod() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getChild()).thenReturn(3);
        Lion lion = new Lion("Самец", felineMock);

        assertEquals(3, lion.getKittens());
        verify(felineMock, times(1)).getChild();
    }

    @Test
    public void getFoodReturns() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion("Самка", felineMock);

        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
        verify(felineMock, times(1)).getFood("Хищник");
    }
}
