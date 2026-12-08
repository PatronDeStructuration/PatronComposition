package Model;

import Model.Enumeration.TypeElement;

public class Fichier extends Element{

    public Fichier(String nom, TypeElement type){
        super(nom, type);
        if(type == TypeElement.DOSSIER){
            System.out.println("Erreur : un fichier ne peut pas être de type DOSSIER");
        }
    }

    public void decrire(){
        System.out.println("Je suis un fichier de type " + this.getType() + " et mon nom est " + this.getNom());
    }

}
