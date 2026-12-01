<div align="center">

# 🧭 La Papeterie — EarthHudFix

**Un correctif client ciblé pour masquer certaines lignes de debug d’Earth Platform lorsque l’écran F3 est fermé.**

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-62B47A)
![Forge](https://img.shields.io/badge/Forge-47.x-E04E14)
![Java](https://img.shields.io/badge/Java-17-007396)
![Version](https://img.shields.io/badge/version-1.0.0-6C5CE7)

</div>

---

## Sommaire

- [Fonctionnement](#-fonctionnement)
- [Installation](#-installation)
- [Commandes et configuration](#-commandes-et-configuration)
- [Compiler depuis les sources](#-compiler-depuis-les-sources)
- [La suite La Papeterie](#-mods-de-la-suite-la-papeterie)
- [Licence](#-licence)

## ✨ Fonctionnement

EarthHudFix traite les lignes de debug ciblées associées à Earth Platform qui peuvent apparaître sur l’écran de jeu alors que F3 est fermé. Lorsque l’affichage de debug est désactivé, le mod retire de la liste d’affichage les lignes correspondantes, notamment certaines lignes `Cubic:` et `Far`.

**Ce correctif ne masque pas l’ensemble du HUD et ne modifie pas le contenu normal de l’écran F3** : les informations de debug restent visibles lorsque F3 est ouvert.

## 📦 Installation

1. Utilisez **Minecraft 1.20.1 avec Forge 47.x**.
2. Téléchargez [`earthhudfix-1.0.0.jar`](../../releases/latest) depuis les [Releases](../../releases).
3. Placez le JAR dans `mods/` du **client**.
4. Installez également **Earth Platform pour Forge 1.20.1**, le mod dont les lignes de debug sont ciblées.

EarthHudFix est un mod client : il n’a pas à être ajouté au serveur dédié.

## 💬 Commandes et configuration

Aucune commande ni option de configuration propre au mod n’est nécessaire. Le correctif s’applique automatiquement côté client.

## 🛠️ Compiler depuis les sources

Prérequis : **JDK 17**.

```bash
# Windows
./gradlew.bat build

# Linux / macOS
./gradlew build
```

Le JAR est généré dans `build/libs/`.

## 🧩 Mods de la suite La Papeterie

La Papeterie est une suite de mods développée par **Bready**, en collaboration avec **Yahiito**. Les projets sont indépendants; consultez chaque dépôt pour connaître ses dépendances.

| Mod | Auteur | Description |
|---|---|---|
| [Économie](https://github.com/Yahiito/LaPapeterie-Economie) | Yahiito | Euros, comptes bancaires, cartes bancaires et distributeurs. |
| [Véhicules](https://github.com/Yahiito/LaPapeterie-Vehicules) | Yahiito | Addon Immersive Vehicles : stations-service, radars, amendes et cartes grises. |
| [ArchitectureCraft](https://github.com/Bready214/LaPapeterie-ArchitectureCraft) | Bready | Formes et éléments de construction architecturale. |
| [CinemaTV](https://github.com/Bready214/LaPapeterie-CinemaTV) | Bready | Écrans, médias et équipements de cinéma. |
| [ColonyLife](https://github.com/Bready214/LaPapeterie-ColonyLife) | Bready | Des citoyens MineColonies avec mémoire et interactions. |
| [Electricity Age](https://github.com/Bready214/LaPapeterie-Electricity) | Bready | Réseaux et machines électriques pour Create. |
| [FlenixRoads](https://github.com/Bready214/LaPapeterie-FlenixRoads) | Bready | Routes et marquages routiers. |
| [Malisis’ Doors](https://github.com/Bready214/LaPapeterie-MalisisDoors) | Bready | Portage 1.20.1 de portes et mécanismes animés. |
| [MinePhone](https://github.com/Bready214/LaPapeterie-MinePhone) | Bready | Téléphone, applications et services en jeu. |
| [PersoManager](https://github.com/Bready214/LaPapeterie-PersoManager) | Bready | Création et personnalisation du personnage. |
| [EarthHudFix](https://github.com/Bready214/LaPapeterie-EarthHudFix) | Bready | Correctif client des lignes de debug d’Earth Platform. |

## 📄 Licence

EarthHudFix est distribué sous licence **MIT**. Consultez le fichier de licence du dépôt pour les conditions complètes.
