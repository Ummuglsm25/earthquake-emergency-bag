# Smart Earthquake Emergency Bag Assistant

Aile üyelerinin kategorisine ve deprem risk seviyesine göre kapasite kontrollü acil durum çantası hazırlayan Java konsol uygulaması.

## Özellikler
- Birden fazla çanta oluşturma ve yönetme
- Aile üyelerini kategoriye göre ekleme: Yetişkin, Yaşlı, Bebek, Kronik Hasta
- Risk seviyesine göre (Yüksek / Orta / Düşük) temel eşya listesi seçme
- Eşyaları metin dosyalarından okuma, kategorilere yeni eşya ekleme
- Çanta kapasitesi aşıldığında özel exception ile uyarı verme
- Çanta özetini (eşyalar, toplam ağırlık, kapasite, durum) `.txt` dosyasına aktarma

## Kullanılan Kavramlar
- **OOP:** Soyut sınıf (`Person`) ve kalıtım (`Adult`, `Baby`, `Elderly`, `ChronicPatient`), polimorfizm
- **Interface:** `Weighable`
- **Enum:** `RiskLevel`
- **Custom exception:** `OverweightBagException`
- **Dosya işlemleri:** `Scanner`, `FileWriter`, `PrintWriter` ile okuma, yazma ve ekleme
- **Collections:** `List`, `ArrayList`

## Eşya Dosyası Formatı
Her satır `eşya adı;ağırlık(kg)` şeklindedir:
```
Su (1 litre);1.0
İlk yardım çantası;0.8
```

## Dosya Yapısı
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

## Örnek Kullanım
```
1- Create New Earthquake Bag
2- Add New Item to Category
3- View All Bags and Export
0- Exit
```

## Proje Hakkında
Üniversite dersi kapsamında geliştirildi.
