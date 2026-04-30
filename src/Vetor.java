public class Vetor {

    private int dim;
    private double[] elements;

    public Vetor(int dim,double[] elements){
            this.dim = dim;
            this.elements = new double[dim];
        for ( int i = 0 ; i < dim ; i++){
            if (i < elements.length){
                this.elements[i] = elements[i];
            } else{
                this.elements[i] = 0;
            }
        }
    }

    public double get(int i){
        return elements[i];
    }

    public void set(int i,double value){
        elements[i] = value;
    }

    public int getDim(){
        return dim;
    }
    public void print(){
        for ( int i = 0 ; i < dim ; i++){
            System.out.print(elements[i]+" ");
        }
        System.out.println();
    }
}
