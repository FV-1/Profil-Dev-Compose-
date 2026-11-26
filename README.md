# Profil développeur Compose

Cette application Android présente le profil fictif d’une développeuse Android junior.
La fiche affiche son rôle, une présentation, ses compétences et sa disponibilité.
Une action « Contacter Camille » transmet le clic à un callback.
Une deuxième preview utilise la même fiche pour présenter un développeur full-stack.

## Notions utilisées

- Fonctions composables paramétrées et composants réutilisables
- Chaînage de `Modifier`, padding externe et padding interne
- Callback de clic et rôle accessible
- `Scaffold`, `innerPadding` et deux previews

## Questions du devoir

1. **Quels composables avez-vous créés ?** `EcranProfil`, `FicheProfil`, `EnteteProfil`, `LigneCompetence`, `InformationProfil` et `ActionProfil`. Les fonctions `ApercuAndroid` et `ApercuWeb` servent aux previews.
2. **Quel composable représente l’écran principal ?** `EcranProfil` place la fiche dans un `Scaffold`.
3. **Où utilisez-vous un padding externe ?** Dans `EcranProfil`, le parent transmet à `FicheProfil` un modifier avec `padding(innerPadding)` pour respecter les marges système, puis `padding(20.dp)` pour écarter la fiche des bords.
4. **Où utilisez-vous un padding interne ?** La `Column` à l’intérieur de la `Surface` de `FicheProfil` applique `padding(24.dp)`. Cet espace sépare le contenu des bords de la fiche.
5. **Quel composant reçoit un callback ?** `ActionProfil` reçoit `onClick` et le passe à `clickable`. Le clic ne change pas l’écran.
6. **Quelle information d’accessibilité avez-vous ajoutée ?** L’action personnalisée expose `Role.Button`. Son texte visible fournit le libellé annoncé par le lecteur d’écran.
7. **Pourquoi vos composants sont-ils réutilisables ?** Ils reçoivent les données et les callbacks en paramètres, et leur paramètre `modifier` laisse le parent gérer le placement. Les deux previews utilisent les mêmes composants avec des données différentes.

## Ouvrir le projet

Ouvrir le dossier du projet dans Android Studio et synchroniser Gradle avec le SDK Android 35 et un JDK 17 ou 21. Lancer la configuration `app`, ou ouvrir `MainActivity.kt` en mode **Split** ou **Design** pour voir les deux previews.

## Captures des previews

Les deux aperçus ont été rendus avec Paparazzi.

| Android junior | Full-stack |
| --- | --- |
| ![Fiche de Camille Laurent, développeuse Android junior](docs/profil-android.png) | ![Fiche de Malik Bernard, développeur full-stack](docs/profil-web.png) |

## Dépôt public

[Profil développeur Compose sur GitHub](https://github.com/FV-1/Profil-Dev-Compose-)
