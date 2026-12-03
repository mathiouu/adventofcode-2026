# Advent of Code 2026

Solutions en Scala 3 aux énigmes de [Advent of Code 2026](https://adventofcode.com/2026), une par jour.
Il faut un JDK et sbt.

## Lancer

```sh
sbt run                 # le dernier jour
sbt "run 1"             # le jour 1
sbt test                # les tests
```

Les commandes se lancent depuis la racine du projet.

Les données des énigmes ne sont pas versionnées : placer son propre fichier dans
`src/main/resources/dayNN.txt`.

## Organisation

```
src/main/scala/Main.scala       choisit le jour à lancer
src/main/scala/utils/           code commun (readLines lit un fichier ligne par ligne)
src/main/scala/dayNN/           la solution du jour NN
src/main/resources/dayNN.txt    les données du jour NN
src/test/scala/dayNN/           les tests du jour NN
```

Pour ajouter un jour : créer le package `dayNN` avec une fonction `run()`, ajouter ses données,
puis l'inscrire dans `days` dans `Main.scala`.

## Jour 1 : Dusty Shed

La liste contient un ID par ligne, un par contenant.

- **Partie 1 :** multiplier les trois ID les **plus** fréquents.
- **Partie 2 :** multiplier les trois ID les **moins** fréquents.

La fonction `rankByFrequency` répond aux deux :

1. compter les apparitions de chaque ID (`groupMapReduce`) ;
2. trier par nombre d'apparitions, décroissant (`Frequency.Most`) ou croissant (`Frequency.Least`) ;
3. à égalité, placer le plus petit ID en premier ;
4. garder les trois premiers.

`run` multiplie ensuite ces trois ID. Le produit est calculé en `Long` pour éviter un dépassement
de capacité.

| Partie | Exemple de l'énoncé | Avec `day01.txt` |
|---|---|---|
| 1 | 186276 | 281965740 |
| 2 | 193050 | 143638748 |
