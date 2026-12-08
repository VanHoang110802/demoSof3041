public class main {

    public int tinhTongCacSoNguyen(int a, int b){
        if(a < 1 || b > 1000 || a > b)
            throw new IllegalArgumentException("Chi duoc phep nhan cac so tu 1 - 1000");

        int sum = 0;
        for(int i = a; i <= b; i++)
            sum += i;

        return sum;
    }
}
