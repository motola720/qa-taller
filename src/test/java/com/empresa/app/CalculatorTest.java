package com.empresa.app;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
  @Test void suma()  { assertEquals(7, new Calculator().add(3, 4)); }
  @Test void resta() { assertEquals(1, new Calculator().sub(5, 4)); }
}
