import com.spring.Calc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestCalc {
   public Calc calc_instance = new Calc();
   @Test
   void addCheck(){
      int result = calc_instance.add(2, 3);
      Assertions.assertEquals(5, result);
   }
   //Imp
   @ParameterizedTest
   @CsvSource(
      {
         "2,3,5",
         "3,4,7"
      }
   )
   void testAdd(int a, int b, int sum){
      int result = calc_instance.add(a, b);
      assertEquals(sum, result);
   }
   //Use 
   //@BeforeAll @AfterAll @AfterEach @BeforeEach
}