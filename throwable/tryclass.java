package p05_08_2025;

public class tryclass {
    public static void main(String[] args) {
        try {
            int[] number = {1, 2, 3};
            int b = 10 / 0;
            int a = number[3];

        }
        catch (ArithmeticException e)
        {
            System.out.println("cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException s)
        {
            System.out.println("Array index is out of bound");
        } catch (Exception e) {
            System.out.println("General erroe "+e.getMessage());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        finally {
            System.out.println("Finally Block run here ");
        }

        System.out.println("Out of Try catch block");


    }
}
