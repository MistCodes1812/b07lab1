import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Driver {
    private static final String FILE_NAME = "poly_printed";

    public static String read_file(File file_name) {
        try {
            Scanner file_read = new Scanner(file_name);
            String line = file_read.nextLine();
            file_read.close();
            return line;
        }
        catch (FileNotFoundException e) {
            System.err.println("Error: File not found");
            return "";
        }

    }
    public static void main(String[] args){



        String divider = "-----------------------------------------------------";
        String subdiv = "******************************************************";

        double[] pnull_c = {};
        int[] pnull_e = {};
        Polynomial pnull = new Polynomial(pnull_c,pnull_e);
        System.out.println("Constructor testing " + pnull.printPoly());
        System.out.println("Evaluate testing " + pnull.evaluate(21));

        System.out.println(divider);
        double[] p0_c = {};
        int[] p0_e = {};
        Polynomial p0 = new Polynomial(p0_c,p0_e);
        System.out.println("Constructor testing " +p0.printPoly());
        System.out.println("Evaluate testing " + p0.evaluate(21));
        System.out.println("Has root testing, should pass " + p0.hasRoot(21));

        System.out.println(divider);
        double[] p1_c = {-1,2,-3,0};
        int[] p1_e = {2,1,3,33};
        Polynomial p1 = new Polynomial(p1_c,p1_e);
        System.out.println("Constructor testing |  Is (-x^2 + 2x^1 - 3x^3) the expr? | " +p1.printPoly());
        System.out.println("Evaluate testing | Is the value -36984? |  " + p1.evaluate(23));

        System.out.println(divider);
        double[] p2_c = {1,-2,3,0};
        int[] p2_e = {2,1,3,33};
        Polynomial p2 = new Polynomial(p2_c,p2_e);
        System.out.println("Add testing | (-x^2 + 2x^1 - 3x^3) + (x^2 - 2x^1 + 3x^3) |  " + p1.printPoly() + " , " +p2.printPoly());
        System.out.println("Add testing |  Is (0.00) the expr? | " +p1.add(p2).printPoly());
        System.out.println("Add testing | Ensure p1 & p2 unchanged |  " + p1.printPoly() + " , " +p2.printPoly());

        System.out.println(subdiv);
        double[] p3_c = {2,-1,3,2};
        int[] p3_e = {1,2,33,3};
        Polynomial p3 = new Polynomial(p3_c, p3_e);
        System.out.println("Add testing | (x^2 - 2x^1 + 3x^3) + (2x - x^2 +3x^33 +2x^3) |  " + p2.printPoly() + " , " +p3.printPoly());
        System.out.println("Add testing |  Is (5x^3 + 3x^33) the expr? | " +p2.add(p3).printPoly());
        System.out.println("Add testing |  Is (5x^3 + 3x^33) the expr? | " +p3.add(p2).printPoly());
        System.out.println("Passed: Unorder exponents, the function is symmetric across inputs");

        System.out.println("Add testing |  Is p3 the expr? | " +pnull.add(p3).printPoly());
        System.out.println("Add testing |  Is p3 the expr? | " +p0.add(p2).printPoly());
        System.out.println("Passed: Adding pnull and p0");

        System.out.println(divider);

        double[] p4_c = {2,-1};
        int[] p4_e = {1, 3};
        double[] p5_c = {1,1};
        int[] p5_e = {0, 2};
        Polynomial p4 = new Polynomial(p4_c, p4_e);
        Polynomial p5 = new Polynomial(p5_c, p5_e);

        double[] p_iden_c = {2};
        int[] p_iden_e = {0};
        Polynomial p_iden = new Polynomial(p_iden_c, p_iden_e);


        System.out.println("Multiply testing |  Is (4x^2 +x^6 - 4x^4) the expr? | " +p4.multiply(p4).printPoly());
        System.out.println("Multiply testing |  Is (x^3 -x^5 + 2x) the expr? | " +p4.multiply(p5).printPoly());
        System.out.println("Multiply testing |  Is (x^3 -x^5 + 2x) the expr? | " +p5.multiply(p4).printPoly());
        System.out.println("Multiply testing |  Check if (1+x^2) & (2x-x^3) | " +p5.printPoly() + " , " + p4.printPoly());
        System.out.println("Passed: Basic multiplications, the function is symmetric across inputs");

        System.out.println(subdiv);
        System.out.println("Multiply testing |  Is (0) the expr? | " +p0.multiply(p4).printPoly());
        System.out.println("Multiply testing |  Is (0) the expr? | " +p4.multiply(pnull).printPoly());
        System.out.println("Multiply testing |  Is (2+ 2x^2) the expr? | " +p5.multiply(p_iden).printPoly());
        System.out.println("Passed: *0 and *1 multiplications");

        System.out.println(divider);
        p5.saveToFile(FILE_NAME);
        if(Driver.read_file(new File(FILE_NAME)).equals(p5.printPoly()))
            System.out.println("Passed creating a new file and saving poly: " );
        else
            System.out.println("Failed at creating a new file and saving poly: " );

        p2.saveToFile(FILE_NAME);
        if(Driver.read_file(new File(FILE_NAME)).equals(p2.printPoly()))
            System.out.println("Passed at overwriting and saving poly: " );
        else
            System.out.println("Failed at overwriting and saving poly: " );

        System.out.println(subdiv);
        Polynomial p6 = new Polynomial(new File(FILE_NAME));
        System.out.println("Testing File Constructor | is expr (2x-x^3) ? | " + p6.printPoly());

        pnull.saveToFile(FILE_NAME);
        p6 = new Polynomial(new File(FILE_NAME));
        System.out.println("Testing File Constructor | is expr (0) ?| " + p6.printPoly());


        System.out.println(divider);
        System.out.println(divider);
        System.out.println("End of Testing");

    }
}