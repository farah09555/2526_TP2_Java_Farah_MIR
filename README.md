**🌍 TP2 – Partie 2**

**Visualisation 3D de la Terre et localisation d’aéroports**

**🧭 1. Objectif de la partie 2**

Cette deuxième partie du TP étend le travail réalisé précédemment (chargement d’aéroports, calcul de distances, recherche du plus proche) en ajoutant une interface graphique 3D basée sur JavaFX.
L’objectif est de :
- afficher une Terre en 3D qui tourne en continu
- permettre à l’utilisateur de zoomer/dézoomer
- détecter un clic droit sur la sphère
- convertir ce clic en coordonnées géographiques (latitude/longitude)
- trouver l’aéroport réel le plus proche
- afficher une petite sphère rouge à l’endroit correspondant

Cette partie combine donc :

- géométrie 3D
- transformations mathématiques
- interaction utilisateur
- JavaFX
- réutilisation des classes de la partie 1
- 
**🧱 2. Structure du projet (Partie 2)**

tp_1/
│
├── src/
│   ├── Aeroport.java
│   ├── World.java
│   ├── Earth.java
│   ├── Interface.java
│   └── main.java   (tests partie 1)
│
├── data/
│   ├── airport-codes no comma.csv
│   └── earth.jpg
│
└── README.md

**✈️ 3. Rappel : classes de la partie 1**

**Aeroport.java :** 

- Représente un aéroport (nom, latitude, longitude, code IATA)
- Méthode calculDistance() pour calculer la distance entre deux aéroports

**World.java :** 

- Charge un fichier CSV d’aéroports
- Filtre les large_airport
- Méthodes :

- - findByCode(code)
- - findNearest(lat, lon)
- - distance(lon1, lat1, lon2, lat2)
Ces classes sont réutilisées dans la partie 2.
- 
**🌐 4. Nouveautés de la partie 2**

**4.1. Classe Earth.java :** 

Cette classe crée une sphère 3D représentant la Terre.
Fonctionnalités :

- Création d’une sphère JavaFX (Sphere(300))
- Application d’une texture (earth.jpg)
- Rotation continue grâce à un AnimationTimer
- Conversion latitude/longitude → coordonnées 3D (x, y, z)
- Affichage d’une sphère rouge pour marquer un aéroport

**Conversion géographique → 3D:**

Formules utilisées :


- x = R * cos(lat) * sin(lon) 
- y = -R * sin(lat) 
- z = -R * cos(lat) * cos(lon)

Ces équations placent correctement les points sur la sphère.

**4.2. Classe Interface.java :**

C’est la classe principale de la partie 2. Elle crée une fenêtre JavaFX avec :
- une Terre 3D
- une caméra perspective
- un zoom contrôlé par la souris
- un clic droit permettant de sélectionner un point sur la Terre

- Fonctionnalités principales :
✔️ Zoom avec la souris  :En glissant verticalement, la caméra avance ou recule.
✔️ Clic droit → localisation d’un aéroport

1- L’utilisateur clique sur la Terre

2- JavaFX renvoie les coordonnées 3D du point cliqué

3- Ces coordonnées sont converties en latitude/longitude

4-world.findNearest(lat, lon) trouve l’aéroport réel le plus proche

5- Une sphère rouge est affichée à cet endroit

6- Le nom de l’aéroport est affiché dans la console


**🖥️ 5. Fonctionnement global de l’application**

1- Lancement de l’application JavaFX

2- Chargement des aéroports depuis le CSV

3- Affichage de la Terre en rotation
4- L’utilisateur peut :
- zoomer/dézoomer
- cliquer droit sur la Terre
5- Le programme :
- récupère la position 3D du clic
- calcule latitude/longitude
- trouve l’aéroport le plus proche
- affiche une sphère rouge à cet endroit

**📊 6. Résultats observés**

- Lors de l’exécution :
- La Terre tourne en continu
- Le zoom fonctionne correctement
- Le clic droit affiche dans la console :

**Nearest airport: Paris Charles de Gaulle (CDG) [49.0097, 2.5479]**
Une petite sphère rouge apparaît sur la Terre à l’emplacement de l’aéroport sélectionné**

**🧠 7. Analyse et interprétation**

Cette partie du TP montre comment :

- intégrer des données réelles (aéroports du monde)
- manipuler des coordonnées géographiques
- convertir des points 3D ↔ latitude/longitude
- utiliser JavaFX pour créer une interface 3D interactive
- combiner géométrie, interface graphique et algorithmique

Le résultat final est une visualisation 3D dynamique permettant d’explorer la planète et de localiser des aéroports en temps réel.
