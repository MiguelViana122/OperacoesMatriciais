public class Main {
    public static void main(String[] args) {
        System.out.println("TESTES:");
        double[] av1 = {10,3,11,14};
        double[] av2 = {13,7,6,1};
        double [] am1 = {9,8,7,10,21,6};
        double[] am2 = {11,7,4,3,-3,23};

        Vetor v1 = new Vetor(4,av1);
        Vetor v2 = new Vetor(4,av2);

        Matriz m1 = new Matriz(3,2,am1);
        Matriz m2 = new Matriz(3,2,am2);

//        System.out.println("MATRIZES E VETORES TRANSPOSTOS:\n");
//
//        System.out.println("VETOR PADRÃO:\n");
//            v1.print();
//        System.out.println();
//        System.out.println("VETOR TRANSPOSTO:\n");
//        Matriz v1trans = (Matriz) AlgebraLinear.transpose(v1);
//            v1trans.print();
//        System.out.println("\n");
//
//        System.out.println("MATRIZ PADRÃO:\n");
//        m1.print();
//        System.out.println();
//        System.out.println("MATRIZ TRANSPOSTA\n");
//        Matriz m1trans = (Matriz) AlgebraLinear.transpose(m1);
//        m1trans.print();
//        System.out.println("\n");
//
//        System.out.println("SOMA ENTRE 2 MATRIZES/VETORES:\n");
//        System.out.println("SOMA ENTRE 2 VETORES\n");
//        Vetor vetorsoma = (Vetor) AlgebraLinear.sum(v2,v1);
//        vetorsoma.print();
//        System.out.println();
//        System.out.println("SOMA ENTRE 2 MATRIZES:\n");
//        Matriz matrizsoma = (Matriz) AlgebraLinear.sum(m1,m2);
//        matrizsoma.print();
//         System.out.println("\n");
//
//        System.out.println("MULTIPLICAÇÃO TERMO POR TERMO ENTRE MATRIZES/VETORES OU ESCALARES:\n");
//
//        System.out.println("ENTRE MATRIZES:\n");
//        Matriz mtimesresult = (Matriz) AlgebraLinear.times(m1,m2);
//        mtimesresult.print();
//        System.out.println();
//        System.out.println("ENTRE VETORES:\n");
//        Vetor vtimesresult = (Vetor) AlgebraLinear.times(v1,v2);
//        vtimesresult.print();
//        System.out.println();
//        System.out.println("ENTRE ESCALAR E OBJETO:\n");
//        Vetor vtimesescalar = (Vetor) AlgebraLinear.times(2.0,v1);
//        vtimesescalar.print();
//        System.out.println("\n");
//
//        System.out.println("MULTIPLICAÇÃO ENTRE 2 MATRIZES:\n");
//        double[] elementos1 = {2,3,4,5,6,7};
//        Matriz novamatrizdot = new Matriz(2,3,elementos1);
//        Matriz resultadodamulti = AlgebraLinear.dot(m1,novamatrizdot);
//        resultadodamulti.print();
//        System.out.println("\n");
//
//        System.out.println("ELIMINAÇÃO GAUSSIANA:\n");
//
//        double[] elementos = {1, 1, 0, 2, 2, -1, 3, 4, -1, 0, 1, 0};
//
//        Matriz matrizgaus = new Matriz(3, 4, elementos);
//
//        Matriz resultadogas = AlgebraLinear.gauss(matrizgaus);
//        System.out.println("Matriz após Eliminação Gaussiana:\n");
//        resultadogas.print();
//        System.out.println();
//
//        System.out.println("RESOLVENDO O SISTEMA PELO METODO SOLVE:\n");
//        Vetor resultsolve = AlgebraLinear.solve(resultadogas);
//        resultsolve.print();

    }
}


