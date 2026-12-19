# Smart Earthquake Emergency Bag Assistant
A Java console application that builds capacity-controlled emergency bags for families, based on each member's category and the earthquake risk level.

## Features
- Create and manage multiple bags
- Add family members by category: Adult, Elderly, Baby, Chronic Patient
- Choose the base item list by risk level (High / Medium / Low)
- Load items from text files and add new items to any category
- Warn with a custom exception when the bag capacity is exceeded
- Export a bag summary (items, total weight, capacity, status) to a `.txt` file

## Concepts Used
- **OOP:** abstract class (`Person`), inheritance (`Adult`, `Baby`, `Elderly`, `ChronicPatient`), polymorphism
- **Interface:** `Weighable`
- **Enum:** `RiskLevel`
- **Custom exception:** `OverweightBagException`
- **File I/O:** reading, writing and appending with `Scanner`, `FileWriter` and `PrintWriter`
- **Collections:** `List`, `ArrayList`

## Item File Format
Each line is `item name;weight in kg`:
```
Water (1 liter);1.0
First aid kit;0.8
```

## Project Structure
```
├── project/Main.java
├── base_items_high.txt
├── base_items_medium.txt
├── base_items_low.txt
├── adult_items.txt
├── elderly_items.txt
├── baby_items.txt
└── chronic_items.txt
```

## Example Menu
```
1- Create New Earthquake Bag
2- Add New Item to Category
3- View All Bags and Export
0- Exit
```

## About
Developed for a university course.
