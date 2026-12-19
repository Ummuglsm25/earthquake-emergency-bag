package project;
import java.io.*;
import java.util.*;

interface Weighable {
 double getWeight();
}

class Item implements Weighable {
 private String name;
 private double weight;

 public Item(String name, double weight) {
     this.name = name;
     this.weight = weight;
 }
 public String getName() {
     return name;
 }
 @Override
 public double getWeight() {
     return weight;
 }
 @Override
 public String toString() {
	// Çıktının terminalde ve dosyada sütunlar halinde düzgün durmasını sağlar (%-25s: 25 karakterlik alan ayırır)
     return String.format("%-25s %.2f kg", name, weight);
 }
}
abstract class Person {
 protected String name;
 public Person(String name) { this.name = name; }
 public abstract String getCategoryFile();
 public String getName() { return name; }
 public abstract String getCategoryName();
}
class Adult extends Person {
 public Adult(String name) { super(name); }
 public String getCategoryFile() { return "adult_items.txt"; } 
 public String getCategoryName() { return "Adult"; }
}
class Baby extends Person {
 public Baby(String name) { super(name); }
 public String getCategoryFile() { return "baby_items.txt"; } 
 public String getCategoryName() { return "Baby"; }
}
class Elderly extends Person {
 public Elderly(String name) { super(name); }
 public String getCategoryFile() { return "elderly_items.txt"; } 
 public String getCategoryName() { return "Elderly"; }
}
class ChronicPatient extends Person {
 public ChronicPatient(String name) { super(name); }
 public String getCategoryFile() { return "chronic_items.txt"; } 
 public String getCategoryName() { return "Chronic Patient"; }
}

enum RiskLevel {
 LOW, MEDIUM, HIGH
}
//Kapasite aşımı durumunda fırlatılır
class OverweightBagException extends Exception {
 public OverweightBagException(String msg) {
     super(msg);
 }
}
class EmergencyBag {
    private String ownerName; // Bonus: Çantanın kime ait olduğu
    private List<Item> items = new ArrayList<>();
    private double maxWeight;

    public EmergencyBag(String ownerName, double maxWeight) {
        this.ownerName = ownerName;
        this.maxWeight = maxWeight;
    }

    public void addItem(Item item) throws OverweightBagException {
        if (getTotalWeight() + item.getWeight() > maxWeight) {
            throw new OverweightBagException("Bag capacity exceeded for " + item.getName() + "!");
        }
        items.add(item);
    }

    public double getTotalWeight() {
        double total = 0;
        for (Item item : items) total += item.getWeight();
        return total;
    }

    public List<Item> getItems() { return items; }
    public double getMaxWeight() { return maxWeight; }
    public String getOwnerName() { return ownerName; }

    // BONUS 2: Çanta özetini dosyaya export eden metod
    public void exportToFile() {
        String fileName = ownerName + "_bag_summary.txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("==== EMERGENCY BAG SUMMARY FOR: " + ownerName + " ====");
            int idx = 1;
            for (Item item : items) {
                writer.println(idx++ + ". " + item);
            }
            writer.println("------------------------------------");
            writer.printf("Total Weight: %.2f kg\n", getTotalWeight());
            writer.printf("Max Capacity: %.2f kg\n", maxWeight);
            writer.println("Status: " + (getTotalWeight() <= maxWeight ? "Safe" : "Overweight"));
            System.out.println("Summary exported to: " + fileName);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
}

class ItemLoader {
	// Dosyadan Veri Okuma: Metin dosyasındaki satırları Item nesnelerine dönüştürür
    public static List<Item> loadItems(String fileName) {
        List<Item> items = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(fileName))) { 
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) continue;
             // Parçalama (Parsing):
                String[] parts = line.split(";"); 
                if (parts.length == 2) {
                    items.add(new Item(parts[0].trim(), Double.parseDouble(parts[1].trim().replace(",", "."))));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Warning: " + fileName + " not found!");
        }
        return items;
    }

    public static void appendItemToFile(String fileName, String itemName, double weight) {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(fileName, true)))) { 
            out.println("\n"+itemName + ";" + weight); 
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}
public class Main {
	// useLocale(Locale.US) -> Kullanıcının ondalık sayıları nokta ile girmesini zorunlu kılar
    private static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
    // BONUS 1: Birden fazla çanta desteği için liste
    private static List<EmergencyBag> allBags = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== SMART EARTHQUAKE EMERGENCY BAG ASSISTANT ===");
            System.out.println("1- Create New Earthquake Bag");
            System.out.println("2- Add New Item to Category");
            System.out.println("3- View All Bags and Export (Bonus)"); 
            System.out.println("0- Exit");
            System.out.print("Your choice: ");
            
            if (!scanner.hasNextInt()) { scanner.next(); continue; }
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) createBag();
            else if (choice == 2) addItemToCategory();
            else if (choice == 3) showAndExportBags();
            else if (choice == 0) break;
        }
    }

    private static void createBag() {
        System.out.print("Bag Owner Name (e.g., 'FamilyBag'): ");
        String owner = scanner.nextLine();
        
        System.out.print("Bag capacity (kg): ");
        double capacity = scanner.nextDouble();
        EmergencyBag bag = new EmergencyBag(owner, capacity);

        System.out.print("How many family members? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        List<Person> family = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.print(i + ". name: ");
            String name = scanner.nextLine();
            System.out.print("Category: 1-Adult 2-Elderly 3-Baby 4-Chronic: ");
            int cat = scanner.nextInt();
            scanner.nextLine();
            switch (cat) {
                case 1 -> family.add(new Adult(name));
                case 2 -> family.add(new Elderly(name));
                case 3 -> family.add(new Baby(name));
                case 4 -> family.add(new ChronicPatient(name));
            }
        }

        System.out.print("Risk level: 1-HIGH 2-MEDIUM 3-LOW: ");
        int riskChoice = scanner.nextInt();
        String riskFile = switch (riskChoice) {
            case 1 -> "base_items_high.txt";
            case 2 -> "base_items_medium.txt";
            default -> "base_items_low.txt";
        };

        // Eşyaları yükle
        for (Person p : family) {
            List<Item> baseItems = ItemLoader.loadItems(riskFile);
            for (Item item : baseItems) {
                try { bag.addItem(item); } catch (OverweightBagException e) { System.out.println(e.getMessage()); }
            }
            List<Item> personalItems = ItemLoader.loadItems(p.getCategoryFile());
            for (Item item : personalItems) {
                try { bag.addItem(item); } catch (OverweightBagException e) { System.out.println(e.getMessage()); }
            }
        }

        allBags.add(bag);
        System.out.println("Bag created successfully and added to the list!");
    }

    private static void showAndExportBags() {
        if (allBags.isEmpty()) {
            System.out.println("No bags created yet.");
            return;
        }
        System.out.println("\n--- ALL REGISTERED BAGS ---");
        for (EmergencyBag b : allBags) {
            System.out.printf("Owner: %s | Weight: %.2f/%.2f kg\n", b.getOwnerName(), b.getTotalWeight(), b.getMaxWeight());
            b.exportToFile(); // BONUS: Otomatik olarak .txt dosyasına aktarır
        }
    }

    private static void addItemToCategory() {
        System.out.println("Select category: 1-Adult 2-Baby 3-Elderly 4-Chronic patient"); 
        int cat = scanner.nextInt();
        scanner.nextLine();
        String file = switch (cat) {
            case 1 -> "adult_items.txt";
            case 2 -> "baby_items.txt";
            case 3 -> "elderly_items.txt";
            default -> "chronic_items.txt";
        };

        System.out.print("Item name: "); 
        String name = scanner.nextLine();
        System.out.print("Weight: "); 
        double weight = scanner.nextDouble();
        scanner.nextLine();
        
        ItemLoader.appendItemToFile(file, name, weight);
        System.out.println("Item appended to file.");
    }
}

