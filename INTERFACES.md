# Description des Interfaces - Student Utility App

## 1. Activité 1 : Écran d’accueil (HomeActivity)
**Fichier Layout :** `activity_home.xml`
**Classe Java :** `HomeActivity.java`

### Description Visuelle
Cette interface constitue le point d'entrée de l'application. Elle est conçue pour identifier l'utilisateur.
- **Titre** : Situé en haut, affiche "Student Utility App".
- **Champ de saisie (EditText)** : Permet à l'utilisateur de saisir son nom. Un message d'invite (hint) "Saisir votre nom" guide l'utilisateur.
- **Sélecteur de rôle (RadioGroup)** : Deux boutons radio permettent de choisir entre "Étudiant" et "Enseignant". Le choix par défaut est "Étudiant".
- **Bouton (Button)** : Libellé "Entrer", situé en bas de l'écran.

### Comportement
- L'utilisateur doit saisir son nom.
- Si le champ nom est vide lors du clic sur "Entrer", un message d'erreur s'affiche sur le champ.
- Si le nom est valide, un message "Bienvenue [Nom] !" s'affiche brièvement (Toast) et l'application navigue vers le Menu Principal.

---

## 2. Activité 2 : Menu Principal (MenuActivity)
**Fichier Layout :** `activity_menu.xml`
**Classe Java :** `MenuActivity.java`

### Description Visuelle
Cette interface sert de hub central pour la navigation.
- **Message de Bienvenue** : Affiche le nom de l'utilisateur récupéré de l'écran précédent (ex: "Bienvenue Ali !").
- **Bouton "Liste des modules"** : Permet d'accéder à la liste des cours.
- **Bouton "Site de l’université"** : Permet d'ouvrir le navigateur web.
- **Bouton "À propos"** : Affiche des informations sur l'application.

### Comportement
- **Liste des modules** : Ouvre l'Activité 3.
- **Site de l’université** : Lance un navigateur web externe vers le site de l'université (simulé par google.com dans ce projet).
- **À propos** : Ouvre une fenêtre de dialogue (Dialog) affichant la version et l'auteur de l'application.

---

## 3. Activité 3 : Liste des Modules (ModuleListActivity)
**Fichier Layout :** `activity_module_list.xml`
**Classe Java :** `ModuleListActivity.java`

### Description Visuelle
Cette interface affiche une liste verticale de matières enseignées.
- **Liste (ListView)** : Occupe toute l'interface et contient les éléments textuels.

### Comportement
- La liste est remplie dynamiquement avec des données (Java, Android, Réseaux, etc.).
- **Clic sur un élément** : Affiche un Toast confirmant la sélection (ex: "Module sélectionné : Programmation Java").
