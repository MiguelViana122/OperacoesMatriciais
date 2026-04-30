public class Matriz {

    private int rows;
    private int cols;
    private double[][] elements;

    public Matriz(int rows,int cols,double[] elements){
        this.rows = rows;
        this.cols = cols;
        this.elements = new double[rows][cols];

        int idx = 0;
            for (int i = 0 ; i < rows ; i++){
                 for (int j = 0 ; j < cols ; j++){
                    if (idx < elements.length){
                        this.elements[i][j] = elements[idx++];
                        } else {
                            this.elements[i][j] = 0;
                            }
                 }
            }
    }

    public double get(int i,int j){
        return elements[i][j];
    }

    public void set(int i,int j,double valor){
        elements[i][j] = valor;
    }

    public int getRows(){
        return rows;
    }

    public int getCols(){
        return cols;
    }

    public void print(){
        for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(elements[i][j] + " ");
                }
                    System.out.println();
        }
    }
}