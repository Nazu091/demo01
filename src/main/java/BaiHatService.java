import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat = new ArrayList<>();
    //Ham them
    public boolean themBaiHat(BaiHat bh){
        if (bh==null){
            throw new IllegalArgumentException("../");

        }
        if (    bh.getMa() == null || bh.getMa().trim().isEmpty() ||
                bh.getTen() == null || bh.getTen().trim().isEmpty() ||
                bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty() ||
                bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty() ){
            throw new IllegalArgumentException("...");
        }
        //Thoi luong 2.5 - 7 phut
        if (bh.getThoiLuong() < 2.50 || bh.getThoiLuong() >7){
            throw new IllegalArgumentException("...");
        }
        dsBaiHat.add(bh);
        return true;


    }

}
