public class Count_no_of_set_bit {
    public static void main(String[] args) {
        int num=13;
        //Normal approach (divide the number by 2 and count each time if the remainder is equal to 1)
        //bit wise operator approach--|
        int count=0;
        while(num>0)
        {
            if((num & 1)==1)
            {
                count++;
            }
            num=num>>1;
        }
        System.out.println(count);

    }
}
