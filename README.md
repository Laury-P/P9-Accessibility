# ♿ Projet 9 – Accessibilité Android

## 📌 Contexte
Projet réalisé dans le cadre de ma formation **OpenClassrooms – Développeur d’Application Android**, visant à **améliorer l’accessibilité d’interfaces existantes**.  
Objectif : rendre des composants Android utilisables par le plus grand nombre, en suivant les directives **WCAG** et les recommandations **Google / Material Design**.

Le code de base était fourni en **Kotlin + XML**, et j’ai travaillé de manière autonome pour optimiser les composants tout en respectant les consignes.

---

## ⚙️ Stack technique et méthodologie
- **Langage / UI** : Kotlin + XML  
- **Outils d’accessibilité** : TalkBack, Accessibility Scanner  
- **Design / UI** : Material Design 3 (TextInputLayout, helperText / errorText)  
- **Méthodologie** : Agile / Kanban avec **Jira** pour découper les tâches et suivre les corrections

---

## 🧩 Modules optimisés

1. **Case1Activity** : composant ajout produit (boutons “plus” / “moins”)  
   - Ajout d’alternatives textuelles pour TalkBack  
   - Correction du feedback immédiat de la quantité avec accessibilityLiveRegion

2. **Case2Activity** : carte recette  
   - Navigation simplifiée avec **Custom Accessibility Actions** : les actions secondaires “Ajouter” et “Favoris” sont désormais accessibles via le menu TalkBack, permettant de parcourir toutes les cartes d’un seul geste.  
   - Les boutons ne sont plus focalisables directement, ce choix améliore la fluidité et l’efficacité de la navigation pour les utilisateurs de lecteurs d’écran.  
   - Contraste et visibilité des images améliorés  

3. **Case3Activity** : champ pseudonyme  
   - Migration vers **Material Design 3 TextInputLayout / TextInputEditText** pour gérer label, helperText et errorText
   - Retour utilisateur assuré par texte et couleur, améliorant l’accessibilité globale du champ  
   - Outline laissé par défaut du thème Material Design 3, contraste testé suffisant

---

## 🧠 Vérifications
- Tests manuels avec **TalkBack**  
- Évaluation avec **Accessibility Scanner**  
- Contrôle de la navigation, contrastes, tailles de texte et labels des composants  

---

## 📎 Ressources et ouverture
- J’ai rédigé un **article Medium** pour partager **mon expérience**, **mes difficultés** et **les solutions que j’ai trouvées** lors de la mise en place des **Custom Accessibility Actions** :  
[Improving TalkBack navigation in Android XML](https://medium.com/@prinlauryy/improving-talkback-navigation-in-android-xml-with-custom-accessibility-actions-f425d266ccfd)  
- Objectif futur : mettre en pratique ces bonnes pratiques de manière systématique et automatique dans mes prochains projets Android
