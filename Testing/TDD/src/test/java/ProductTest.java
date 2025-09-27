import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {

    Product tattooGun = new Product("Tattoo Gun", BigDecimal.valueOf(499.99), true, true);

    @Test
    public void testIsProductGettingAName(){
        String expected = "Tattoo Gun";
        String actual = tattooGun.getName();
        assertEquals(expected, actual);
    }

}
