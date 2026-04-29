## 1.
La classe interne Bras peut accéder directement aux champs privés de Robot car elle est interne à la classe Robot donc elle peut utiliser les champs privé de robot, Java fait automatiquement comme il faisait un 'this.'

## 2.
Depuis une autre classe, la syntaxe est :
```java
Robot r = new Robot("Wili", 50);
Robot.Bras bras = r.new Bras();
```
Cette syntaxe est différente d'une instanciation classique car Bras est une classe interne, pour l'appeler on est obligé d'appeler la classe Robot.

## 3. 
Si `Bras` avait aussi un champ int energie, on distinguerait les deux grâce aux références this :
```java
class Bras {
    private int energie = 5;

    void afficher() {
        int energie = 1;
        System.out.println(energie);           
        System.out.println(this.energie);      
        System.out.println(Robot.this.energie); 
    }
}
```