public class RandomGen {
    public static void main(String[] args) {

        int dice = (int) (Math.random() * 6) + 1;
        System.out.printf("Dice roll(1-6) : %d%n", dice);
        int lottery = (int) (Math.random() * 100) + 1;
        System.out.printf("Lottery(1-100) : %d%n", lottery);
        int TempAdjustment = (int) (Math.random() * 11) - 5 ;
        System.out.printf("Temp adjustment (-5~5)) : %d%n", TempAdjustment);

        double RandomDouble =  Math.random() * 2 + 0 ;   
        System.out.printf("Random double [0,1]) : %.4f%n", RandomDouble);  
        double scaled = 10.0 +  Math.random() * 10.0 ;   
        System.out.printf("Scaled to [10.0, 20.0] : %.2f%n", scaled);         
    }   

}
