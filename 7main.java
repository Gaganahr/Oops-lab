
abstract class EnergySource {
  
    private String sourceId;
    private String sourceName;
    private double energyGenerated; 

    public EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

        public abstract double calculateEfficiency();

       public void displayDetails() {
        System.out.println("\n--- Energy Source Details ---");
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
       
    }
}

class SolarEnergy extends EnergySource {
    
    public SolarEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

        public double calculateEfficiency() {
        return (getEnergyGenerated() / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {

    public WindEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

       public double calculateEfficiency() {
        return (getEnergyGenerated() / 8000.0) * 100.0;
    }
}


public class 7main {
    public static void main(String[] args) {
               EnergySource myEnergySource;

    

              myEnergySource = new SolarEnergy("SOL-404", "Sahara Solar Grid", 3850.0);
        
              myEnergySource.displayDetails();
              System.out.println("Energy efficiency : " +myEnergySource.calculateEfficiency() );


        
              myEnergySource = new WindEnergy("WND-808", " Sea Wind Farm", 6200.0);
              myEnergySource.displayDetails();
              System.out.println("Energy efficiency : " +myEnergySource.calculateEfficiency() );
    }
}

