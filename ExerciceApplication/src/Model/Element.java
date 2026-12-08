package Model;

import Model.Enumeration.TypeElement;

public abstract class Element {

    private String nom;
    private TypeElement type;

    public Element(String nom, TypeElement type) {
        this.nom = nom;
        this.type = type;
    }

    public abstract void decrire();

    public void ajouter(Element e){
        System.out.println(nom + "est un fichier : impossible d'ajouter un élément");
    }

    public void supprimer(Element e){
        System.out.println(nom + "est un fichier : impossible de supprimer un élément");
    }

    public Element obtenirElement(int i){
        System.out.println(nom + "est un fichier : impossible d'obtenir un élément");
        return null;
    }

    public String getNom() {
        return nom;
    }

    public TypeElement getType() {
        return type;
    }

    

}
