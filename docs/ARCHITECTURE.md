# Architecture commune Leaf School

## Application Android
- Kotlin + Jetpack Compose + Material 3
- minSdk 26, Java 17, Android Gradle Plugin
- Navigation simple : Accueil, Bibliothèque, Recherche, Favoris, Notes, Révisions, Paramètres
- Architecture par fonctionnalités : ui/, data/, domain/, model/
- Persistance locale Room/DataStore à intégrer dans la prochaine itération
- Export/import JSON versionné ; aucun compte obligatoire pour les fonctions locales

## Modèle pédagogique partagé
Chaque ressource possède : id stable, titre, résumé, contenu, catégorie, sous-catégorie, mots-clés, niveau, langue, sources, date de mise à jour et relations vers d'autres ressources Leaf.

## Interopérabilité
- Partage entrant/sortant Android via ACTION_SEND et MIME types.
- Format d'échange JSON Leaf commun avec version de schéma.
- Les liens externes sont conservés comme références ; le contenu importé doit conserver sa source et sa licence.
- LeafSavoir sera l'indexeur transversal, sans dupliquer silencieusement les données des applications spécialisées.

## Qualité
- Build assembleDebug sur GitHub Actions.
- Tests unitaires du domaine et des parsers JSON.
- Tests UI des parcours principaux.
- Vérification installation/lancement sur Android avant de déclarer une version stable.
