package com.example.atividade4;

import android.content.Context;

public class controller {
    private Context ctx;

    public controller(Context ctx) {
        super();
        this.ctx = ctx;
    }

    public String verifica(int num1, int num2){
        String msg = ctx.getString(R.string.resp);

        String resp;
       if (num1 < num2){
           resp = calc(num1,num2);
           return (msg +"\n"+ resp);
       }else {
           resp = calc(num2,num1);
           return (msg +"\n"+ resp);
       }


    }

    private static boolean verfiprimo(int n) {
        if (n <= 1) return false;      // 0, 1 e negativos não são primos
        if (n == 2) return true;       // 2 é primo
        if (n % 2 == 0) return false;  // pares maiores que 2 não são primos

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private String calc(int menor, int maior){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = menor; i < (maior+1); i++) {
            if (verfiprimo(i)) {
                sb.append(i).append(" ");

            }

        }

        sb.append("]");

        return sb.toString();
    }
}
