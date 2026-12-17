import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {

    private BaiHatService sv;
    @BeforeEach
    void setUp(){
        sv = new BaiHatService();
    }

    //thoi luong 2.5, 2.6 7, 6.9
    //khl 2.4 7.1
    @Test
    public void HL_bien2_50(){
        BaiHat bh = new BaiHat("B01", "OKVIP", "PKL", 2.5f,"Hai");
        assertTrue(sv.themBaiHat(bh));
    }

    @Test
    public void KHL_bien2_40(){
        BaiHat bh = new BaiHat("B02", "OKVIP", "PKL",2.40f,"Hai");
        assertThrows(IllegalArgumentException.class, ()->sv.themBaiHat(bh));
    }
}