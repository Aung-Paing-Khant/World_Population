package com.napier.population;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        DbConnection con = new DbConnection();

        con.connect();

        System.out.println("Connected to the Database, Ok");

        con.disconnect();
    }
}