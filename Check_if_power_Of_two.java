public class Check_if_power_Of_two {
    public static void main(String[] args) {
        int num=2;
        //using bitwise operator if it has only 1 set bit it surely the power of two
        //this num and num-1 both and operation result will be zero for being power of two
        if((num & (num-1)) ==0)
        {
            System.out.println("It is power of 2");
        }
        else {
            System.out.println("It is not power of 2");
        }
    }
}
