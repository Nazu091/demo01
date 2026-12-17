import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kiemTraTuoi;
    @BeforeEach
    public void SetUp(){
        kiemTraTuoi=new KiemTraTuoi();
    }

    // HL 17 18 19, 50 , 51
    @Test
    public void HL_Bien17(){
        String thucTe = kiemTraTuoi.KiemTraTrangThai(17);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon,thucTe);
    }

    @Test
    public void HL_tuoiAm(){
        assertThrows(IllegalArgumentException.class, ()-> {kiemTraTuoi.KiemTraTrangThai(-1);});
    }
}