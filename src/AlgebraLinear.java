public class AlgebraLinear {
    public static Object transpose(Object x) {
        if (x instanceof Matriz) {
                Matriz matrizX = (Matriz) x;
                int rows = matrizX.getRows();
                int cols = matrizX.getCols();
                double[] transpostoArraym = new double[rows * cols];

                int idx = 0;
                    for (int i = 0 ; i < cols ; i++) {
                        for (int j = 0; j < rows; j++) {
                             transpostoArraym[idx++] = matrizX.get(j, i);
                        }
                    }
                        return new Matriz(cols,rows,transpostoArraym);
        } else if (x instanceof Vetor) {
            Vetor vetorX = (Vetor) x;
            int dim = vetorX.getDim();
            double[] transpostoArrayv = new double[dim];

            for (int i = 0; i < dim; i++) {
                transpostoArrayv[i] = vetorX.get(i);
            }

            return new Matriz(dim,1,transpostoArrayv);
        }
        return null;
    }

    public static Object sum(Object x,Object y) {
        if (x instanceof Matriz && y instanceof Matriz) {
            Matriz matrizx = (Matriz) x;
            Matriz matrizy = (Matriz) y;

                 if (matrizx.getRows() != matrizy.getRows() || matrizx.getCols() != matrizy.getCols()) {
                     System.out.println("as matrizes devem ter as mesmas dimensoes para serem somadas");
                        return null;
                 }

            int linhas = matrizx.getRows();
            int coll = matrizx.getCols();
            double[] arraySoma = new double[linhas * coll];

            int idx = 0;
                 for(int i = 0; i < linhas; i++){
                     for(int j = 0; j < coll; j++){
                        arraySoma[idx++] = matrizx.get(i, j) + matrizy.get(i, j);
                    }
                }
                        return new Matriz(linhas, coll, arraySoma);

        }else if (x instanceof Vetor && y instanceof Vetor) {
            Vetor vetorx = (Vetor) x;
            Vetor vetory = (Vetor) y;

                if (vetorx.getDim() != vetory.getDim()) {
                    System.out.println("os vetores tem que ter o mesmo tamanho para serem somados");
                    return null;
                }

            double[] arraySoma = new double[vetorx.getDim()];
                for (int i = 0; i < vetorx.getDim(); i++) {
                    arraySoma[i] = vetorx.get(i) + vetory.get(i);
                }
                    return new Vetor(vetorx.getDim(), arraySoma);
        }

        System.out.println("tipo de objeto fornecido como parametro não é suportado para soma.");
        return null;
    }


    public static Object times(Object x,Object y) {
        if (x instanceof Matriz && y instanceof Matriz) {
            Matriz matrizX = (Matriz) x;
            Matriz matrizY = (Matriz) y;

            if (matrizX.getRows() != matrizY.getRows() || matrizX.getCols() != matrizY.getCols()) {
                System.out.println("As matrizes devem ter as mesmas dimensões para serem multiplicadas elemento a elemento");
                return null;
            }

            double[] arrayElementosMultiM = new double[matrizX.getRows() * matrizX.getCols()];
            int idx = 0;
                    for (int i = 0; i < matrizX.getRows(); i++) {
                        for (int j = 0; j < matrizX.getCols(); j++) {
                                arrayElementosMultiM[idx++] = matrizX.get(i, j) * matrizY.get(i, j);
                        }
                    }
                        return new Matriz(matrizX.getRows(), matrizX.getCols(), arrayElementosMultiM);

        } else if (x instanceof Vetor && y instanceof Vetor) {
            Vetor vetorX = (Vetor) x;
            Vetor vetorY = (Vetor) y;

            if (vetorX.getDim() != vetorY.getDim()) {
                System.out.println("vetores devem ter o mesmo tamanho para serem multiplicados elemento a elemento");
                return null;
            }

            double[] arrayElementosMultiV = new double[vetorX.getDim()];
                for (int i = 0; i < vetorX.getDim(); i++) {
                    arrayElementosMultiV[i] = vetorX.get(i) * vetorY.get(i);
                }
                    return new Vetor(vetorX.getDim(), arrayElementosMultiV);

        }   else if (x instanceof Double) {
            double escalar = (Double) x;

            if (y instanceof Matriz) {
                Matriz matriz = (Matriz) y;
                int rows = matriz.getRows();
                int cols = matriz.getCols();
                double[] resultadoElements = new double[rows * cols];
                int index = 0;
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        resultadoElements[index++] = escalar * matriz.get(i, j);
                    }
                }
                return new Matriz(rows, cols, resultadoElements);

            } else if (y instanceof Vetor) {
                Vetor vetor = (Vetor) y;
                int dim = vetor.getDim();
                double[] resultElements = new double[dim];
                for (int i = 0; i < dim; i++) {
                    resultElements[i] = escalar * vetor.get(i);
                }
                return new Vetor(dim, resultElements);
            }
        }

        System.out.println("Objeto invalido para a multiplicação elemento a elemento");
        return null;
    }

    public static Matriz dot(Matriz a, Matriz b) {
        if (a.getCols() != b.getRows()) {
            System.out.println("Numero de colunas da primeira matriz deve ser igual ao número de linhas da segunda");
            return null;
        }

        int rows = a.getRows();
        int cols = b.getCols();
        int valorComum = a.getCols();
        double[] arrayElements = new double[rows * cols];

        int idx = 0;
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        double sum = 0;
                         for (int k = 0; k < valorComum; k++) {
                             sum += a.get(i, k) * b.get(k, j);
                         }
                         arrayElements[idx++] = sum;
                    }
                }

                return new Matriz(rows, cols, arrayElements);
    }


    public static Matriz gauss(Matriz E) {
        int n = E.getRows();


        for (int k = 0; k < n; k++) {
            double pivot = E.get(k, k);
            if (pivot == 0) {
                System.err.println("O pivô é zero. O sistema pode ser singular ou não ter uma solução única.");
            }
            for (int j = 0; j < E.getCols(); j++) {
                E.set(k, j, E.get(k, j) / pivot);
            }

            for (int i = k + 1; i < n; i++) {
                double factor = E.get(i, k);
                for (int j = 0; j < E.getCols(); j++) {
                    E.set(i, j, E.get(i, j) - factor * E.get(k, j));
                }
            }
        }

        return E;
    }

    public static Vetor solve(Matriz E) {
        int n = E.getRows();
        double[] x = new double[n];


        for (int i = n - 1; i >= 0; i--) {
            x[i] = E.get(i, n);
            for (int j = i + 1; j < n; j++) {
                x[i] -= E.get(i, j) * x[j];
            }

        }

        return new Vetor(n, x);
    }
}


