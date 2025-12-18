<h2>Design Pattern Decorator</h2>
<h3>Présentation du Pattern Decorator</h3>
Le <strong>pattern Decorator</strong> (ou Décorateur) est un pattern de conception structurel qui permet d'ajouter dynamiquement de nouvelles fonctionnalités à un objet sans modifier sa structure. Il offre une alternative flexible à l'héritage pour étendre les comportements.
<h3>Problématique</h3>
Comment étendre les fonctionnalités d'un objet de manière :<br/>
<ul>
<li><strong>Dynamique</strong> (à l'exécution)</li>
<li><strong>Flexible</strong> (sans créer de sous-classes multiples)</li>
<li><strong>Composable</strong> (pouvoir combiner plusieurs fonctionnalités)</li>
<li><strong>Non intrusive</strong> (sans modifier le code existant)</li>
</ul>

<h3>Solution</h3>
Le pattern Décorateur propose d'emballer l'objet dans des "enveloppes" successives, chacune ajoutant un comportement spécifique. Chaque décorateur implémente la même interface que l'objet décoré, permettant une utilisation transparente.<br/>

<h3>Structure</h3>
<img src="captures/structure.png" alt="Capture Structure"/>
<br/>

<h3>Exemple d'implémentation</h3>
<ul>
<li>Interface - Coffee.java</li>
<br/>
<img src="captures/interface-coffee.png">
<br/>
<li>Composant concret - SimpleCoffee.java</li>
<br/>
<img src="captures/composant-concret.png">
<br/>
<br/>
<li>Décorateur - CoffeeDecorator.java</li>
<br/>
<img src="captures/CoffeeDecorator.png">
<br/>
<br/>
<li>DécorateurConcretA - MilkDecorator.java</li>
<br/>
<img src="captures/DecoratorMilk.png">
<br/>
<br/>
<li>Classe principale - Main.java</li>
<br/>
<img src="captures/Main.png">
<br/>
<br/>
<li>Tests</li>
<br/>
<img src="captures/Tests.png">
</ul>

<h3>Avantages</h3>
<ul>
<li><strong>Principe ouvert/fermé</strong> : Ouvert à l'extension, fermé à la modification</li>
<li><strong>Composition dynamique</strong> :Assemblage flexible à l'exécution</li>
<li><strong>Évite l'explosion de sous-classes</strong></li>
<li><strong>Responsabilités séparées</strong> :Chaque décorateur a une fonction unique</li>
</ul>
<br/>

<h3>Inconvénients</h3>
<ul>
<li><strong>Complexité accrue</strong> : Nombreux objets petits</li>
<li><strong>Ordre des décorateurs important</strong> : La séquence peut affecter le résultat</li>
</ul>

<h3>Cas d'Utilisation Courants</h3>
<ul>
<li><strong>Systèmes de logs</strong> : Ajout de logs, métriques, tracing</li>
<li><strong>Streams I/O</strong> : Buffering, compression, chiffrement</li>
<li><strong>Interfaces graphiques</strong> : Bordures, barres de défilement, ombres</li>
<li><strong>Middleware web</strong> : Authentification, caching, compression</li>
<li><strong>Jeux vidéos</strong> : Ajout de pouvoirs, armures, buffs</li>
</ul>
<br/>

<h3>Conclusion</h3>
Le pattern Décorateur est un outil puissant pour l'extension flexible des fonctionnalités. Il excelle dans les situations où vous devez ajouter des comportements de manière dynamique et composable.