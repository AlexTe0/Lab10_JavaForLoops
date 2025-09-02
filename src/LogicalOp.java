public class LogicalOp {
    public void exercitiu1 (int x){
            for (int i = x; i <= 100; i++){
                System.out.println(i);
            }
    }
    public void exercitiu2 (int numar){
            for (int i=numar; i >= -100; i--){
                System.out.println(i);
            }
    }
    public void exercitiu3 (int x, int y){
        for (int i = x; i <= y; i++){
            System.out.println(i);
        }
    }
    public void exercitiu4 (int x, int y){
        //declar variabilele a si b apoi compar care dintre x sau y e mai mic
        //daca x e mai mic ca y, atunci valoarea de inceput este a si de final b
        //daca y e mai mic decat x, atunci valoarea de inceput este b si de final a
        int a;
        int b;
        if (x < y){
            a = x;
            b = y;
        }
        else{
            a = y;
            b = x;
        }
        for (int i= a; i <= b; i++){
            System.out.println(i);
        }
    }
    public void exercitiu5 (){
        for(int i = 1; i <= 100; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
        }
    }
    public void exercitiu6 (){
        for (int i = 1; i <= 100; i++){
            if (i % 2 != 0){
                System.out.println(i);
            }
        }
    }
    public int exercitiu7 (int x){
        int suma = 0;
        if (x <= 100){
            for(int i = x; i <= 100; i++){
                suma = suma + i;
            }
        }
        else{
            System.out.println("Error");
        }
        return suma;
    }
    public double exercitiu8 (int numar){
        int suma = 0;
        int x = 0; //folosesc x pentru a contoriza numerele, sa stiu la cat impart
        for(int i = numar; i <=100; i++ ){
            suma = suma + i;
            x = x + 1;
        }
        double medie = (double) suma/x;
        return medie;
    }

}
