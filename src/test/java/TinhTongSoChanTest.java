import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoChanTest {
    //Biên và tương đương
    private TinhTongSoChan tinhTongSoChan;
    @BeforeEach
    public void SetUp(){
        tinhTongSoChan = new TinhTongSoChan();
    }
    @Test
    public void HL_bien1(){
        int ThucTe = tinhTongSoChan.TinhTong(1,2);
        int MongMuon = 2;
        assertEquals(MongMuon,ThucTe);
    }

    @Test
    public void HL_bien2(){
        int ThucTe = tinhTongSoChan.TinhTong(2,4);
        int MongMuon = 6;
        assertEquals(MongMuon,ThucTe);
    }

    @Test
    public void HL_bien99(){
        int ThucTe = tinhTongSoChan.TinhTong(2,99);
        int MongMuon = 2450;
        assertEquals(MongMuon,ThucTe);
    }

    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () ->{tinhTongSoChan.TinhTong(0,10);});
    }

}