package Aufgabe1;

public class Uni {
    public boolean ausreichendeNote(int note){
        if(note<40)
            return false;
        return true;
    }


    public int rundung(int note){
        if(note<38)
            return note;
        if (note%10 ==3 || note%10 ==8 )
            return note + 2;
        if  (note%10 ==4 || note%10 ==9)
            return note + 1;
        return note;

    }

    //1
    public int[] nichtAusreichendeNote(int[] noten){
        int count=0;
        for(int note:noten)
            if(!ausreichendeNote(note))
                count++;
        int[] ergebnis=new int[count];
        int i=0;
        for(int note:noten)
            if(!ausreichendeNote(note)) {
                ergebnis[i] = note;
                i++;
            }
        return ergebnis;
    }

    //2
    public double durchschnitt (int[] noten){
        int n = noten.length;
        double sum = 0;

        for(int note:noten)
            sum+=note;

        double durchschnitt = sum/n;
        return durchschnitt;
    }

    //3
    public int[] abgerundetenoten(int[] noten){
        int[] ergebnis=new int[noten.length];
        int i=0;
        for(int note:noten){
            ergebnis[i]=rundung(note);
            i++;
            }
        return ergebnis;
    }

    //4
    public int maximale(int[] noten){
        int max=0;
        for(int note:noten){
            max=Math.max(max,rundung(note));  //math- clasa din java. putem face cu ea min, max, abs, sqrt, pow
        }
        return max;
    }


}
