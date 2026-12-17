import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNDTest {
    private KiemTraSoND kiemTraSoND;
    @BeforeEach
    public void SetUp(){
        kiemTraSoND = new KiemTraSoND();
    }

    @Test
    public void HL_Bien1(){
        assertTrue(kiemTraSoND.kTraDuong(1));
    }

    @Test
    public void KHL_Bien0(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kTraDuong(0);});
    }
}