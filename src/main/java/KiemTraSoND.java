public class KiemTraSoND {
    //Kiem Tra so nguyen duong tu 1-50
    public boolean kTraDuong(int n){
        if (n<1 || n>50)
            throw new IllegalArgumentException("So phai nam trong khoan 1-50");
        return true;
    }
}
