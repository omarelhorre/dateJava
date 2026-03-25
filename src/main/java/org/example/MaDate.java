package org.example;
public class MaDate {
    private int jour;
    private int mois;
    private int annee;

    public int getJour()
    {
        return jour;
    }
    public int getMois()
    {
        return mois;
    }
    public int getAnnee()
    {
        return annee;
    }
    public void tostring()
    {
        System.out.println(jour + "/" + mois + "/" + annee);
    }

    public MaDate(int jour, int mois, int annee)
    {
        this.jour = jour;
        this.annee = annee;
        this.mois = mois;
    }
    public void ajouterUnJour()
    {
        if(jour == 31 && mois == 12) {annee++; jour = 1; mois = 1;}
        else if(mois == 2)
        {
            if(annee % 400== 0 || annee % 4 == 0 && annee % 100 != 0)
            {
                if(jour < 29) jour++;
                else if(jour == 29) { mois ++; jour = 1;}
            }
            else
            {
                if(jour < 28) jour++;
                else if(jour == 28) { mois ++; jour = 1;}
            }
        }
        else if(jour < 31 && ( mois != 4 && mois != 6 && mois != 9 && mois != 11))
        {

            jour++;
        }

        else if(jour == 31 && ( mois != 4 && mois != 6 && mois != 9 && mois != 11) )
        {
            mois++;
            jour = 1;
        }

        else if(jour < 30 && ( mois == 4 || mois == 6 || mois == 9 || mois == 11)  )
        {

            jour++;
        }

        else if(jour == 30 && ( mois == 4 || mois == 6 || mois == 9 || mois == 11) )
        {
            mois++;
            jour = 1;
        }
        tostring();
    }

    void ajouterPlusieursJours(int n)
    {
        for(int i = 0 ; i<n ; i++) ajouterUnJour();
    }
}
