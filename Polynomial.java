public class Polynomial {

    double[] coeffs;

    Polynomial(){
        coeffs = new double[1];
        coeffs[0]= 0;
    }

    Polynomial(double[] array_input){
        coeffs = array_input;
    }

    public Polynomial add(Polynomial poly_2){
        double summed[] = new double[Math.max(this.coeffs.length, poly_2.coeffs.length)];

        for(int i=0; i < summed.length; i++){
            if(i < Math.min(this.coeffs.length, poly_2.coeffs.length)){
                summed[i] = this.coeffs[i] + poly_2.coeffs[i];
                continue;
            }

            if(this.coeffs.length > poly_2.coeffs.length) summed[i] = this.coeffs[i];
            else summed[i] = poly_2.coeffs[i];
        }
        return new Polynomial(summed);
    }

    public double evaluate(double eval_pt){
        double result = 0;
        for(int i=0; i<this.coeffs.length ; i++){
            result += coeffs[i] * Math.pow(eval_pt, i);
        }
        return result;
    }

    public boolean hasRoot(double eval_pt){
        return this.evaluate(eval_pt)==0;
    }



}