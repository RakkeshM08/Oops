package p05_08_2025;

public class AgeEligibility {
    public static void main(String[] args) {
        try
            {
                checkAge(14);
            }
            catch(Exception e) {
                System.out.println("Caught Execpetion " + e.getMessage());
            }
    }
    public static  void checkAge(int n) throws Exception
    {
        if(n<18)
        {
            throw new Exception("not Eligible for Vote");
        }
        System.out.println("Eligible for vote");
    }
}
