import org.jetbrains.annotations.NotNull;
//The dependency above is solely for the purpose of annotation, in an attempt to make the code cleaner

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.Scanner;

public class Polynomial {

    double[] coeffs;
    int[] expos;

    Polynomial(){
        this.coeffs = new double[0];
        this.expos = new int[0];
    }

    //Assumption : No duplicate exponent entries
    //The constructor performs a sanity check and also ensures no 0 coefficients are present
    Polynomial(double[] coeffs_input, int[] expos_input){
        //Sanity check
        if(expos_input==null || coeffs_input==null || coeffs_input.length != expos_input.length){
            this.expos = null;
            this.coeffs = null;
            return;
        }

        int size_input = coeffs_input.length;
        int size_output;

        int z_count=0;
        int i;
        int j=0;

        //count 0's
        for(double coeff : coeffs_input){
            if (coeff == 0) z_count++;
        }

        size_output= size_input-z_count;
        //Return an empty polynomial if size is 0

        if(size_output==0){
            this.coeffs=new double[0];
            this.expos= new int[0];
            return;
        }

        this.coeffs = new double[size_output];
        this.expos = new int[size_output];

        // copy the elements in attribute arrays taking into account the location of 0 expo
        for(i=0; i< size_input; i++){
            if(coeffs_input[i]==0) continue;
            this.coeffs[j] = coeffs_input[i];
            this.expos[j] = expos_input[i];
            j++;
        }
    }

    Polynomial(File file_input){
        try{
            //Read the file and get the content in a string
            Scanner file_obj = new Scanner(file_input);
            String[] coeff_expo_pair;
            String equ = file_obj.nextLine();

            //handle empty string
            if(equ.isEmpty()) {
                this.expos = new int[0];
                this.coeffs = new double[0];
                return;
            }

            //Split the string into individual terms of the equation
            String[] terms = equ.split("(?=[+-])");
            this.coeffs = new double[terms.length];
            this.expos = new int[terms.length];

            //Take each term and break it into it's coeff and expo and update the class attributes
            for(int i=0; i< terms.length; i++){
                coeff_expo_pair = terms[i].split("x");
                if(Double.parseDouble(coeff_expo_pair[0]) == 0) continue;  //Skipping when the coeff is 0
                this.coeffs[i] = Double.parseDouble(coeff_expo_pair[0]);
                if (coeff_expo_pair.length == 1) this.expos[i] = 0;
                else this.expos[i] = Integer.parseInt(coeff_expo_pair[1]);
            }
        }
        catch(FileNotFoundException e) {
            System.out.println("An error has occurred.");
            this.coeffs = null;
            this.expos = null;
        }
    }

    //Helper functions to make hashmaps mapping expos -> coefficients.
    //To denote empty polynomials, we use empty maps and not NULL
    private @NotNull HashMap<Integer, Double> createMap(){
        HashMap<Integer, Double> expo_to_coeff = new HashMap<>();
        for(int i=0; i<this.expos.length; i++) expo_to_coeff.put(this.expos[i], this.coeffs[i]);
        return expo_to_coeff;
    }
    private @NotNull Polynomial dissolveMap(@NotNull HashMap<Integer, Double> expo_coeff_pairs){
        //handling empty maps
        int size = expo_coeff_pairs.size();
        if(size == 0) return new Polynomial();

        double[] coeff_collect = new double[size];
        int[] expo_collect = new int[size];
        int ptr=0;

        //Creating parallel arrays for exponent coefficient pair
        for(Integer key: expo_coeff_pairs.keySet()){
            coeff_collect[ptr] = expo_coeff_pairs.get(key);
            expo_collect[ptr] = key;
            ptr++;
        }

        return new Polynomial(coeff_collect, expo_collect);
    }

    public Polynomial add(@NotNull Polynomial poly_2) {
        HashMap<Integer, Double> first_hash = this.createMap();
        HashMap<Integer, Double> second_hash = poly_2.createMap();

        for (Integer first_expo : first_hash.keySet())
            if (second_hash.containsKey(first_expo)) first_hash.put(first_expo, first_hash.get(first_expo) + second_hash.get(first_expo));

        for (Integer second_expo : second_hash.keySet())
            if (!first_hash.containsKey(second_expo)) first_hash.put(second_expo, second_hash.get(second_expo));

        return dissolveMap(first_hash);
    }

    public Polynomial multiply(@NotNull Polynomial poly_2){
        HashMap<Integer, Double> first_hash = this.createMap();
        HashMap<Integer, Double> second_hash = poly_2.createMap();
        HashMap<Integer, Double> product = new HashMap<>();
        int new_expo;

        for(Integer first_expo : first_hash.keySet()){
            for(Integer second_expo : second_hash.keySet()){
                new_expo = first_expo + second_expo;
                if(! product.containsKey(new_expo)) product.put(new_expo,0.0);
                product.put(new_expo,product.get(new_expo) + first_hash.get(first_expo) * second_hash.get(second_expo));
            }
        }
        return dissolveMap(product);
    }

    public double evaluate(double eval_pt){
        double result = 0;

        //handling empty polynomial
        if(this.coeffs.length==0) return result;

        for(int i= 0; i<this.coeffs.length; i++)
            result += this.coeffs[i] * Math.pow(eval_pt,this.expos[i]);
        return result;
    }

    public boolean hasRoot(double eval_pt){
        return this.evaluate(eval_pt)==0;
    }

    public void saveToFile(String file_name) {
        File file_obj = new File(file_name);
        try (FileWriter expr_writer = new FileWriter(file_obj)) {
            expr_writer.write(this.printPoly());
        } catch (IOException e) {
            System.out.println("An IO error occurred");
        }

    }

    public String printPoly(){
        //if(this.coeffs == null) return "Coeff & Expo are Null";
        String expr = "";

        for(int i=0 ; i<this.coeffs.length; i++) {
            if (this.coeffs[i] >= 0 && i > 0) expr += "+";
            expr += (this.coeffs[i]) + "x" + this.expos[i];
        }
        if(expr.isEmpty()) expr="0.00";
        return expr;
    }

}