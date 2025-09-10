package org.example;

public class Patient {
    public String nom;
    int age;
    public int gravite; // 1= Bénini, 2= Moyens; 3= Urgent

    public Patient( String nom, int age, int gravite){
        this.nom= nom;
        this.age= age;
        this.gravite= gravite;
    }

    @Override
    public String toString(){
        return nom + "| Age: " + age + " [ Gravite: " + gravite;
    }
}
