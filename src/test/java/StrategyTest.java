import com.universidad.pedidos.strategy.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {

    private CarritoService buildCarrito() {
        return new CarritoService(List.of(
                new DescuentoTemporada(),
                new DescuentoVIP(),
                new DescuentoCupon()
        ));
    }

    @Test
    void testTemporada() {
        CarritoService c = buildCarrito();
        c.activarDescuento("Temporada");
        assertEquals(80000, c.calcularTotal(100000), 0.1);
    }

    @Test
    void testVIP() {
        CarritoService c = buildCarrito();
        c.activarDescuento("VIP");
        assertEquals(70000, c.calcularTotal(100000), 0.1);
    }

    @Test
    void testCupon() {
        CarritoService c = buildCarrito();
        c.activarDescuento("Cupon");
        assertEquals(85000, c.calcularTotal(100000), 0.1);
    }
}