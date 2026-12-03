package dic1;

public class Orologio {
    
    public int oraCorrente = 0;

    public void mostraPeriodoGiornata() {
        
        if (oraCorrente < 0 || oraCorrente > 2359 || (oraCorrente % 100) >= 60) {
            System.out.println("Errore: orario inesistente.");
        } else if (oraCorrente >= 600 && oraCorrente <= 1159) {
            System.out.println("Mattina");
        } else if (oraCorrente >= 1200 && oraCorrente <= 1759) {
            System.out.println("Pomeriggio");
        } else if (oraCorrente >= 1800 && oraCorrente <= 2259) {
            System.out.println("Sera");
        } else {
            
            System.out.println("Notte");
        }
    } 
} 
