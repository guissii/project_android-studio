# Rapport de Mini-Projet : Développement Mobile Android
## Application : Student Utility App

**Réalisé par :** Guissi Mohammed N28  
**Date :** 4 Janvier 2026

---

## 1. Introduction

Ce projet consiste en la réalisation d'une application Android native intitulée **"Student Utility App"**. L'objectif est de concevoir une application mobile simple, claire et fonctionnelle destinée aux étudiants, permettant d'accéder à des services pédagogiques de base (liste de modules, site de l'université, informations diverses).

L'application met en pratique les concepts fondamentaux du développement Android : gestion des Activités, navigation par Intents, conception d'interfaces (Layouts), et gestion des événements utilisateurs.

---

## 2. Architecture de l'Application

L'application est structurée autour de plusieurs activités interconnectées, respectant le cahier des charges :

1.  **MainActivity (Écran d'accueil)** : Point d'entrée sécurisé par une identification simple.
2.  **MenuActivity (Menu Principal)** : Hub central de navigation vers les différentes fonctionnalités.
3.  **ModulesActivity (Liste des Modules)** : Affichage dynamique des cours via une ListView.
4.  **Fonctionnalités supplémentaires** :
    *   *ScheduleActivity* : Gestion de l'emploi du temps.
    *   *LifeActivity* : Informations sur la vie étudiante et les clubs.

---

## 3. Description des Interfaces et Fonctionnalités

### 3.1. Activité 1 : Écran d'accueil (MainActivity)

**Objectif :** Identifier l'utilisateur et sécuriser l'accès.

**Composants graphiques :**
*   **ImageView** : Affichage du logo de l'école (ENSA Fès) sur fond transparent.
*   **TextView** : Titre de bienvenue.
*   **EditText** (dans un `TextInputLayout`) : Champ de saisie pour l'email académique.
*   **RadioGroup** : Sélection du rôle (Étudiant / Enseignant), ajouté conformément aux exigences.
*   **Button** : Bouton "ENTRER" pour valider.

**Logique métier :**
*   Vérification que le champ nom/email n'est pas vide.
*   Validation du format (ex: terminaison `@usmba.ac.ma`).
*   Affichage d'un **Toast** de bienvenue en cas de succès.
*   Navigation vers le Menu Principal via un **Intent Explicite**.

### 3.2. Activité 2 : Menu Principal (MenuActivity)

**Objectif :** Offrir une navigation fluide vers les services.

**Composants graphiques :**
*   **TextView** : Affichage personnalisé "Bienvenue [Nom de l'utilisateur]" récupéré depuis l'activité précédente.
*   **GridLayout** : Disposition moderne en grille pour les boutons de menu (Modules, Site Web, Emploi du temps, Vie étudiante).
*   **Bouton "À propos"** : Situé en bas de page.

**Logique métier :**
*   **Bouton Modules** : Ouvre `ModulesActivity`.
*   **Bouton Site de l'université** : Utilise un **Intent Implicite** (`Intent.ACTION_VIEW`) pour ouvrir le navigateur web sur le site `ensaf.ac.ma`.
*   **Bouton À propos** : Affiche une boîte de dialogue (**AlertDialog**) contenant les informations de l'application et de l'auteur.

### 3.3. Activité 3 : Liste des Modules (ModulesActivity)

**Objectif :** Afficher la liste des cours disponibles.

**Composants graphiques :**
*   **ListView** : Composant central pour lister les éléments.
*   **Adapter** : Utilisation d'un `ArrayAdapter` pour lier les données (ArrayList de String) à la vue.

**Données :**
Une liste statique de modules : *Programmation Java, Développement Mobile, Technologies Web, Bases de Données, Réseaux, etc.*

**Logique métier :**
*   Gestion du clic sur un élément de la liste (`OnItemClickListener`).
*   Affichage d'un **Toast** confirmant la sélection du module.
*   Affichage d'une **Dialog** avec le détail du module sélectionné.

---

## 4. Choix Techniques et Réalisation

### 4.1. Langage et Outils
*   **IDE** : Android Studio Ladybug (Dernière version stable).
*   **Langage** : Kotlin (Choisi pour sa concision, sa sécurité contre les *NullPointerExceptions* et sa compatibilité totale avec l'écosystème Android moderne, tout en respectant la logique objet demandée).
*   **UI Design** : XML avec utilisation des **Material Components** (Cards, Ripple Effects, InputLayouts) pour un rendu professionnel et "examen-ready".

### 4.2. Concepts Clés Mis en Œuvre
*   **Cycle de vie des Activités** : Gestion correcte de la création (`onCreate`) et de la navigation.
*   **Intents** :
    *   *Passage de données* : Transfert de l'email de `MainActivity` à `MenuActivity` via `intent.putExtra`.
    *   *Navigation web* : Ouverture d'URL externe.
*   **Ressources** : Externalisation des chaînes de caractères (`strings.xml`), des couleurs (`colors.xml`) et des styles pour faciliter la maintenance.

---

## 5. Conclusion

L'application **Student Utility App** répond intégralement au cahier des charges du mini-projet. Elle offre une interface utilisateur soignée, ergonomique et interactive. Toutes les contraintes fonctionnelles (Authentification, Navigation Web, Listes, Dialogues) ont été implémentées et testées avec succès.

Le projet a permis de consolider les connaissances en développement Android, notamment sur la structuration des interfaces XML et la logique événementielle.
