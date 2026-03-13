import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderTest {
    @Test
    void testDrinkPriceBySize() {
        MenuItem milkTea = new Drink("D01", "Trà sữa", 30.0, "L");
        assertEquals(45.0, milkTea.calculatePrice(), "Size L phải cộng thêm 15 đơn vị giá");
    }
}