package test;

import junit.MyMath;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;


class MyMathTest {

    private MyMath math = new MyMath();

    @Test
    void calculateSum_ThreeMemberArray() {
        assertEquals(6, math.calculateSum(new int[] {1,2,3}));
    }

    @Test
    void calculateSum_ZeroLengthArray() {
        assertEquals(0, math.calculateSum(new int[] {}));
    }

}