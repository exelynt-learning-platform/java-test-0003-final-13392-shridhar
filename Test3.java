public class Test3 {
    public static void main(String[] args) {
        int startBy = 1;

        for(int i = 1; i<= 6 ;i++){
            int cur = startBy;

            for(int j = 1;j<=i;j++){
                System.out.print(cur + " ");
                cur = cur == 1 ? 0 : 1;
            }

            System.out.println();

            startBy = startBy == 1 ? 0 : 1;
        }
    }
}
