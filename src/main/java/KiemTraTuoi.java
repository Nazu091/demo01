public class KiemTraTuoi {
    //tuoi>= 50 nghi huu
    //tuoi 18<= tuoi <= 50 thi di lam
    //tuoi <18 thi di hoc
    public String KiemTraTrangThai(int tuoi){
        if(tuoi < 0 || tuoi > 110)
            throw new IllegalArgumentException("Tuoi khong hop le");
        if(tuoi >=50){
            return "Nghi huu";
        }
        else if (tuoi >= 18){
            return "Di Lam";
        }
        else {
            return "Di Hoc";
        }
    }
}
