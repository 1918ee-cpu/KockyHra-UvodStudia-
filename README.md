KockaPanel.java: vykresľuje hraciu kocku (biely štvorec s čiernym rámom) a bodky pre hodnoty 1 až 6.
TestHraKocky.java: slúži na otestovanie logiky hry bez grafického okna - overuje platné a neplatné vstupy, jeden hod a celú simuláciu hry.
Main.java: hlavný súbor, ktorý spúšťa celú hru a otvorí jej okno na obrazovke.
HraKocky.java: hlavná logika hry - nastavuje a overuje cieľové hodnoty (1 až 6), generuje náhodné hody, počíta počet hodov a kontroluje zhodu. Metódy ulozNastavenia() a nacitajNastavenia() automaticky zapisujú a čítajú posledné zvolené hodnoty zo súboru nastavenia.txt
OknoHry.java: hlavné grafické okno, obsahuje zelenú hraciu plochu, stavový riadok s počtom hodov a 3 tlačidlá (1. Zobraziť kocky, 2. Nastaviť hodnoty, 3. Hádzať kocky).
