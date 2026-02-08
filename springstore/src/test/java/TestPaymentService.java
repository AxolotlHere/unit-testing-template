import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.spring.PaymentGateway;
import com.spring.PaymentService;

@ExtendWith(MockitoExtension.class)
public class TestPaymentService {
   
   @Mock
   PaymentGateway gateway;

   @InjectMocks
   PaymentService service;

   @Test
   void testValidProcessPayment(){
      when(gateway.charge(50)).thenReturn(true);
      boolean result = service.processPayment(100);
      assertTrue(result);
   }
}
