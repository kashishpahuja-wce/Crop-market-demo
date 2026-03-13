 import java.util.*;
public class help {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Soil fertility sets
        Set<String> highSoil = new HashSet<>(Arrays.asList("Rice", "Wheat", "Sugarcane", "Cotton"));
        Set<String> moderateSoil = new HashSet<>(Arrays.asList("Maize", "Barley", "Potato"));
        Set<String> lowSoil = new HashSet<>(Arrays.asList("Millets", "Pulses", "Gram"));

        // Water supply sets
        Set<String> highWater = new HashSet<>(Arrays.asList("Rice", "Sugarcane", "Jute"));
        Set<String> moderateWater = new HashSet<>(Arrays.asList("Wheat", "Maize", "Cotton"));
        Set<String> lowWater = new HashSet<>(Arrays.asList("Millets", "Pulses", "Barley"));

        // Temperature sets
        Set<String> highTemp = new HashSet<>(Arrays.asList("Rice", "Cotton", "Sugarcane"));
        Set<String> moderateTemp = new HashSet<>(Arrays.asList("Wheat", "Maize", "Barley"));
        Set<String> lowTemp = new HashSet<>(Arrays.asList("Potato", "Peas", "Mustard"));

        System.out.println("Enter Soil Fertility high/moderate/low (h/m/l): ");
        char soil = sc.next().charAt(0);
        soil=Character.toLowerCase(soil);
        System.out.println("Enter Water Supply (h/m/l): ");
        char water = sc.next().charAt(0);
        water=Character.toLowerCase(water);

        System.out.println("Enter Temperature (h/m/l): ");
        char temp = sc.next().charAt(0);
        temp=Character.toLowerCase(temp);

        Set<String> soilSet = new HashSet<>();
        Set<String> waterSet = new HashSet<>();
        Set<String> tempSet = new HashSet<>();

        // Select correct soil set
        if(soil == 'h'){
            soilSet = new HashSet<>(highSoil);
            soilSet.addAll(moderateSoil);
            soilSet.addAll(lowSoil);
        }
        else if(soil == 'm'){
            soilSet = new HashSet<>(moderateSoil);
            soilSet.addAll(lowSoil);
        }
        else
            soilSet = new HashSet<>(lowSoil);

        // Select correct water set
        if(water == 'h')
            waterSet = new HashSet<>(highWater);
        else if(water == 'm')
            waterSet = new HashSet<>(moderateWater);
        else
            waterSet = new HashSet<>(lowWater);

        // Select correct temperature set
        if(temp == 'h')
            tempSet = new HashSet<>(highTemp);
        else if(temp == 'm')
            tempSet = new HashSet<>(moderateTemp);
        else
            tempSet = new HashSet<>(lowTemp);

        // Find intersection
        soilSet.retainAll(waterSet);
        soilSet.retainAll(tempSet);

        System.out.println("Ideal Crops: \n" + soilSet);
        if(water != 'l' ){
           Set<String> waterSet2 = new HashSet<>();
           Set<String> soilSet2 = new HashSet<>();
            if(water == 'h')//going 1 level down
             waterSet2 = moderateWater;
            else //water == 'm'
             waterSet2 = lowWater;
            if(soil == 'h'){
            soilSet2 = new HashSet<>(highSoil);
            soilSet2.addAll(moderateSoil);
            soilSet2.addAll(lowSoil);
             }
            else if(soil == 'm'){
            soilSet2 = new HashSet<>(moderateSoil);
            soilSet2.addAll(lowSoil);
            }
             else
            soilSet2 = new HashSet<>(lowSoil);
            soilSet2.retainAll(waterSet2);
             soilSet2.retainAll(tempSet);
            System.out.println("Crops that can be grown with proper drainage system : \n" + soilSet2);
        }
        
            
    }
}


