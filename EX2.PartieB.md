# 1.
Le Builder sert à construire un Ordinateur, il agit avant même que l'objet soit crée. Si il était une Inner class il faudrait avoir un Ordinateur de crée.

Il aurait fallu faire :
```java
Ordinateur ordi = new Ordinateur;                                     
Ordinateur.Builder b = ordi.new Builder();  
```

Les conséquences si ce n'était pas static :
1. Impossible d'instancier le Builder sans un Ordinateur existant
2. Le Builder deviendrait inutilisable


# 2.
le telescoping constructor anti-pattern c est une classe qui a beaucoup d parametres optionnels et que on crée un constructeur pour chaque combinaison possible

```java
public class Ordinateur {
      public Ordinateur(String marque, String processeur, int ram) {}
      public Ordinateur(String marque, String processeur, int ram, int stockage) {}                                                                                                             
      public Ordinateur(String marque, String processeur, int ram, int stockage, boolean ssd) {}
      public Ordinateur(String marque, String processeur, int ram, int stockage, boolean ssd, String gpu) {}
      public Ordinateur(String marque, String processeur, int ram, int stockage, boolean ssd, String gpu, double prix) {}
  }  
```

