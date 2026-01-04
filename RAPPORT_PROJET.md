# RAPPORT DE MINI-PROJET ANDROID
# "Student Utility App"

---

## 1. Page de Garde

**Université :** Université Sidi Mohamed Ben Abdellah (USMBA)
**École :** ENSA (École Nationale des Sciences Appliquées)
**Filière :** [VOTRE FILIÈRE ICI]
**Groupe :** [VOTRE GROUPE ICI]
**Module :** Développement Mobile Android
**Année Universitaire :** 2024 - 2025

<br>
<br>

# Titre du Projet : Student Utility App

<br>
<br>

**Réalisé par :**
[VOTRE NOM ET PRÉNOM]

**Encadré par :**
[NOM DU PROFESSEUR]

---

## 2. Introduction

### Contexte du projet
Dans le cadre du module de Développement Mobile, il nous a été demandé de réaliser une application Android fonctionnelle. Ce projet vise à mettre en pratique les concepts fondamentaux de la programmation mobile, notamment la gestion des interfaces utilisateurs (UI), la navigation entre les écrans et le traitement des événements.

### Objectif du mini-projet
L'objectif principal est de développer "Student Utility App", une application utilitaire destinée aux étudiants. Elle permet de centraliser les informations essentielles telles que la liste des modules, l'accès au site de l'université, l'emploi du temps et la vie étudiante. Le projet a été réalisé nativement en utilisant le langage **Java**.

### Outils utilisés
*   **Environnement de développement (IDE) :** Android Studio (Ladybug / Koala Feature Drop).
*   **Langage de programmation :** Java.
*   **Conception d'interface :** XML (Extensible Markup Language).
*   **Outils de build :** Gradle.

---

## 3. Description générale de l’application

### Présentation globale
L'application se présente comme un "compagnon de poche" pour l'étudiant. Elle offre une interface fluide, moderne et intuitive permettant d'accéder rapidement aux services universitaires.

> **[FIGURE 1 : Vue globale de l'application ou diagramme de navigation]**
> *Insérer ici une capture d'écran montrant l'enchaînement des écrans ou un schéma simple.*

### Public cible
L'application est destinée principalement aux étudiants de l'université (vérification via l'email institutionnel `@usmba.ac.ma`).

### Fonctionnalités principales
1.  **Authentification :** Vérification de l'email étudiant.
2.  **Tableau de bord :** Menu centralisé sous forme de grille.
3.  **Consultation des modules :** Liste des cours avec détails.
4.  **Accès Web :** Redirection vers le site officiel de l'université.
5.  **Vie étudiante :** Présentation des clubs universitaires.
6.  **Emploi du temps :** Accès aux plannings.

---

## 4. Description des interfaces (Activités)

L'application est composée de plusieurs activités interconnectées. Chaque activité répond à des critères précis de conception (Layouts) et d'interaction (Events).

### Activité 1 : Écran d’accueil (MainActivity)
C'est la porte d'entrée de l'application.

*   **Description de l’interface (Layouts & Views) :**
    *   **LinearLayout** vertical pour centrer les éléments.
    *   **ImageView :** Affiche le logo de l'application ou de l'école.
    *   **TextView :** Titre de bienvenue ("Bienvenue Étudiant").
    *   **EditText :** Champ de saisie pour l'adresse email de l'étudiant.
    *   **Button :** Bouton "Entrer" pour valider la connexion.

> **[FIGURE 2 : Capture d'écran de la page de connexion (MainActivity)]**
> *Insérer ici une capture de l'écran d'accueil avec le champ email vide ou rempli.*

*   **Fonctionnement et Événements :**
    *   L'utilisateur saisit son email.
    *   **Gestion des clics :** Un `OnClickListener` est attaché au bouton.
    *   **Validation :** Le code Java vérifie si le champ est vide ou si l'email ne se termine pas par `@usmba.ac.ma`.
    *   **Feedback utilisateur (Toast) :** Si l'email est invalide, un `Toast` (message éphémère) avertit l'utilisateur.
    *   **Navigation (Intent) :** Si l'email est valide, un `Intent` explicite lance l'activité suivante (Menu).

> **[FIGURE 3 : Capture du message d'erreur (Toast)]**
> *Insérer ici une capture montrant le Toast "Email universitaire requis" lors d'une saisie incorrecte.*

### Activité 2 : Menu principal (MenuActivity)
Le tableau de bord de navigation.

*   **Description de l’interface :**
    *   Utilisation d'un `GridLayout` pour une disposition en grille 2 colonnes.
    *   Utilisation de `CardView` (Cartes Material Design) pour une présentation moderne et tactile.
    *   Affichage dynamique du nom de l'utilisateur via `TextView` (récupéré depuis la page de connexion).

> **[FIGURE 4 : Capture du Menu Principal (Tableau de bord)]**
> *Insérer ici une capture montrant la grille des options (Modules, Emploi du temps, etc.).*

*   **Rôle des boutons (Cartes) :**
    *   **Modules :** Ouvre la liste des cours.
    *   **Emploi du temps :** Ouvre la page de planning.
    *   **Site Web :** Utilise un `Intent` implicite pour ouvrir le navigateur web sur le site de l'université.
    *   **Vie Étudiante :** Ouvre la liste des clubs.
    *   **À propos :** Affiche un `Toast` d'information sur l'application.

### Activité 3 : Liste des modules (ModulesActivity)
Cette page affiche les matières enseignées.

*   **Description du ListView :**
    *   Utilisation d'un composant `ListView` pour afficher une liste déroulante verticale efficace.
*   **Données utilisées :**
    *   Les données sont stockées dans un tableau de chaînes de caractères (`String[]`) ou une `ArrayList` (ex: "Développement Mobile", "Java Avancé", "Bases de Données").
    *   Un `ArrayAdapter` fait le lien entre ces données et l'interface graphique.

> **[FIGURE 5 : Capture de la liste des modules]**
> *Insérer ici une capture montrant la liste déroulante des matières.*

*   **Action lors du clic (Dialog) :**
    *   L'implémentation de la méthode `setOnItemClickListener` permet de détecter le clic sur un module.
    *   Une boîte de dialogue (`AlertDialog`) s'ouvre pour afficher des détails simulés sur le module (ex: "Contenu en cours de validation").

> **[FIGURE 6 : Capture de la boîte de dialogue (Dialog)]**
> *Insérer ici une capture de la fenêtre pop-up qui s'ouvre au clic sur un module.*

### Activité 4 : Vie Étudiante (LifeActivity & ClubDetailActivity)
*   **Description :** Affiche une liste de clubs (NeuroSec, Olympiades, etc.) avec des descriptions riches.
*   **Navigation :** Le clic sur un club ouvre une page de détail dédiée passant les informations (titre, description) via des `Intent extras`.

> **[FIGURE 7 : Capture de la page Vie Étudiante]**
> *Insérer ici une capture montrant les cartes des différents clubs.*

---

## 5. Architecture et fonctionnement technique

### Organisation du projet Android
Le projet respecte l'architecture standard Android :
*   `manifests/AndroidManifest.xml` : Déclare toutes les activités et les permissions (Internet).
*   `java/com.example...` : Contient le code logique (fichiers `.java`).
*   `res/layout` : Contient les fichiers XML pour l'interface graphique.
*   `res/values` : Contient les ressources (couleurs, chaînes de caractères `strings.xml`).

> **[FIGURE 8 : Capture de l'arborescence du projet dans Android Studio]**
> *Insérer ici une capture de la fenêtre "Project" à gauche dans Android Studio montrant les dossiers java et res.*

### Arborescence détaillée du projet
Voici la structure complète des fichiers du projet avec leurs rôles respectifs :

```text
Projectjavaexamen/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/projectjavaexamen/
│   │   │   │   ├── MainActivity.java       // Écran de connexion (Login)
│   │   │   │   ├── MenuActivity.java       // Menu principal (Tableau de bord)
│   │   │   │   ├── LifeActivity.java       // Liste des clubs (Vie étudiante)
│   │   │   │   ├── ScheduleActivity.java   // Emploi du temps (Redirection Web)
│   │   │   │   ├── ModulesActivity.java    // Liste des modules (Cours)
│   │   │   │   └── ClubDetailActivity.java // Détails d'un club spécifique
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml        // Interface de connexion
│   │   │   │   │   ├── activity_menu.xml        // Grille du menu principal
│   │   │   │   │   ├── activity_life.xml        // Liste des clubs
│   │   │   │   │   ├── activity_schedule.xml    // Page emploi du temps
│   │   │   │   │   ├── activity_modules.xml     // Liste des modules
│   │   │   │   │   ├── activity_club_detail.xml // Vue détail club
│   │   │   │   │   └── list_item_module.xml     // Design d'un élément de liste (Module)
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── bg_gradient.xml          // Dégradé d'arrière-plan
│   │   │   │   │   └── ... (icônes et images)
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml               // Palette de couleurs
│   │   │   │   │   ├── strings.xml              // Textes de l'application
│   │   │   │   │   └── themes.xml               // Thème global (NoActionBar)
│   │   │   └── AndroidManifest.xml              // Déclaration des activités et permissions
│   ├── build.gradle.kts                         // Configuration des dépendances
└── RAPPORT_PROJET.md                            // Documentation du projet
```

### Utilisation des Activities et Intents
*   **Intent Explicite :** Utilisé pour naviguer au sein de l'application (ex: de `MainActivity` vers `MenuActivity`).
    ```java
    Intent intent = new Intent(this, MenuActivity.class);
    intent.putExtra("USER_EMAIL", email); // Passage de paramètres
    startActivity(intent);
    ```
*   **Intent Implicite :** Utilisé pour ouvrir une application tierce (le navigateur web).
    ```java
    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.usmba.ac.ma"));
    ```

### Gestion des événements
L'application utilise des **Listeners** pour réagir aux actions de l'utilisateur, principalement `View.OnClickListener`. L'utilisation des expressions Lambda (Java 8+) rend le code plus concis et lisible.

---

## 6. Tests et résultats

### Tests effectués
1.  **Test de validation :** Essai de connexion avec un email vide ou incorrect -> Le message d'erreur s'affiche correctement.
2.  **Test de navigation :** Vérification que tous les boutons du menu mènent aux bonnes pages.
3.  **Test d'affichage :** Vérification de la visibilité des éléments sur différents écrans (ScrollViews ajoutées pour les petits écrans).

### Résultat final
L'application est stable, ne plante pas ("crash-free") et respecte la charte graphique définie (couleurs institutionnelles bleues).

---

## 7. Conclusion

### Ce que le projet a permis d’apprendre
Ce mini-projet a été une excellente opportunité pour :
*   Comprendre le cycle de vie d'une activité Android.
*   Maîtriser la liaison entre le code Java et les interfaces XML (Layouts et Views).
*   Apprendre à gérer les ressources (Strings, Colors) pour une application maintenable.
*   Découvrir la migration de code (passage de Kotlin à Java).

### Difficultés rencontrées
*   La gestion des layouts pour qu'ils s'adaptent à tous les écrans (résolu avec `GridLayout` et `ScrollView`).
*   La configuration du `AndroidManifest.xml` pour s'assurer que toutes les nouvelles activités sont bien déclarées.

### Améliorations possibles
Pour la suite, nous pourrions envisager :
*   Connecter l'application à une base de données (Firebase ou Room) pour stocker les utilisateurs et les notes.
*   Ajouter une authentification réelle par mot de passe.
*   Intégrer une API pour récupérer l'emploi du temps en temps réel.

---

## 8. Annexe : Extraits de code importants

**MainActivity.java (Logique de connexion et Toast) :**
```java
btnEnter.setOnClickListener(v -> {
    String email = etEmail.getText().toString().trim();
    if (email.isEmpty()) {
        Toast.makeText(this, "Veuillez entrer votre nom", Toast.LENGTH_SHORT).show();
    } else if (!email.endsWith("@usmba.ac.ma")) {
        Toast.makeText(this, "Email universitaire requis", Toast.LENGTH_SHORT).show();
    } else {
        Intent intent = new Intent(this, MenuActivity.class);
        intent.putExtra("USER_EMAIL", email);
        startActivity(intent);
        finish();
    }
});
```

**ModulesActivity.java (Gestion de la ListView et Dialog) :**
```java
ListView listModules = findViewById(R.id.listModules);
ModuleAdapter adapter = new ModuleAdapter(this, modules);
listModules.setAdapter(adapter);

listModules.setOnItemClickListener((parent, view, position, id) -> {
    String selectedModule = modules[position];
    showModuleDetails(selectedModule); // Affiche l'AlertDialog
});
```
