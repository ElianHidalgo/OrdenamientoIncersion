import java.util.ArrayList;
import java.util.List;

public class Taller {

    private List<Motocicleta> taller;

    public Taller() {
        taller = new ArrayList<Motocicleta>();
        predefinir();
    }

    public void predefinir(){
        taller.add(new Motocicleta(1, "bmw", 200, 2000, 1500f));
        taller.add(new Motocicleta(20, "suzuki", 500, 2025, 1800f));
        taller.add(new Motocicleta(15, "honda", 100, 2026, 2500f));
        taller.add(new Motocicleta(11, "ducati", 300, 1999, 980.75f));
        taller.add(new Motocicleta(17, "yamaha", 280, 2021, 1349.57f));

    }

    public void agregar(Motocicleta moto){
        taller.add(moto);
    }

    public void ordenarId(){
        Motocicleta aux;

        for (int i=0; i<taller.size()-1; i++){
            for (int j = i+1; j<taller.size(); j++){
                 if(taller.get(i).getCodigo() >taller.get(j).getCodigo()){
                     aux = taller.get(i);
                     taller.set(i, taller.get(j));
                     taller.set(j, aux);
                 }
            }
        }


    }


    public void ordenarPrecio(){
        Motocicleta aux;
        int j;

        for (int i=0; i<taller.size(); i++){
            aux = taller.get(i);
            j= i-1;
            while (j>=0 && aux.getPrecio()<taller.get(j).getPrecio()){
                taller.set(j+1, taller.get(j));
                j--;
            }
            taller.set(j+1, aux);
        }
    }

    public List<Motocicleta> getTaller() {
        return taller;
    }
    public void ordenarCilindraje(){
        Motocicleta aux;

        for (int i=0; i<taller.size()-1; i++){
            for (int j = i+1; j<taller.size(); j++){
                if(taller.get(i).getCilindraje() <taller.get(j).getCilindraje()){
                    aux = taller.get(i);
                    taller.set(i, taller.get(j));
                    taller.set(j, aux);
                }
            }
        }


    }
}
