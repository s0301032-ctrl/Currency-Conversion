/**
 * 計算類別：負責匯率換算，裡面沒有任何畫面元件（和 BMI.java 一樣）。
 */
public class Exchange {

    private double amount;   // 外幣金額
    private double rate;     // 匯率

    public void setAmount(double a) {
        amount = a;
    }

    public void setRate(double r) {
        rate = r;
    }

    // 傳回換算後的新台幣
    public double toTWD() {
        return amount * rate;
    }

    // 先在這裡用「檢查用的數字」測試：金額 100、匯率 32.5 -> 3250.0 元
    public static void main(String[] args) {
        Exchange e = new Exchange();
        e.setAmount(100);
        e.setRate(32.5);
        System.out.println(e.toTWD() + " 元");
    }
}
