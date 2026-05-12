public class Ejercicios {
    public Ejercicios(){

    }
    //Suma de numerpo consecutivos desde 1 hata n ejemplo n=5 
    public int sumaConsecutivos(int num){ // 5

        //caso base
        System.out.println("El num es " + num);
        if(num == 1)    //Se pueden dejar las  llaves si solo es una linea de codigo 
            return num;

        //Parte recursiva
        return num + sumaConsecutivos( num - 1);
        
    }


    public int sumaConsecutivosPasos(int num){ // 5

        //caso base
        System.out.println("El num es " + num);
        if(num == 1)    //Se pueden dejar las  llaves si solo es una linea de codigo 
            return num;

        //Parte recursiva
        int resultadoRecursivo = sumaConsecutivosPasos(num -1);
        int resultadoOperacion = num + resultadoRecursivo;
        System.out.println("ResultadoOp  " + resultadoOperacion + " = " + num + " + " + "sumaConsecutivosPasos(" + (num - 1) + ")");
        return resultadoOperacion;
        
    }


    //Potencia de un numero esbribe un afncion recursica q calcule el numero base elvado a una exponente entero
    //  por ejemplo si la base es 2 y el exponente 3 la funcion devera devolver 2^3 que sera = 8
    public int getPotencia(int base , int exponente){
        if(exponente == 1)
            return base;    //Base ^ 1 es las misma base 

        return base * getPotencia(base, exponente - 1);
    }


    // suma de digitos de un numero 
    public int sumaDigitos(int num){
        if(num < 10)
            return num;
        //Caso recursivo
        return (num % 10)+ sumaDigitos(num / 10);

    }
}
