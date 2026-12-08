package Model;

import java.util.ArrayList;
import java.util.List;

import Model.Enumeration.TypeElement;

public class Repertoire extends Element{
    
    private final List<Element> elements;

    public Repertoire(String nom){
        super(nom, TypeElement.DOSSIER);
        this.elements = new ArrayList<>();
    }

    public void decrire(){
        System.out.println(this.getNom() + " est un répertoire de type " + this.getType());
        for(Element e : elements){
            e.decrire();
        }
    }

    public void ajouter(Element e){
        elements.add(e);
    }

    public void supprimer(Element e){
        elements.remove(e);
    }

    public Element obtenirElement(int i){
        return elements.get(i);
    }


}
