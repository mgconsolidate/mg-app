# MIKE MG - APK compilé par GitHub Actions

Ce dossier est un projet Android complet. Tu n'as rien à installer sur ton
PC : GitHub compile l'APK pour toi sur ses propres machines, à chaque envoi.

## 1. Mettre les fichiers sur ton nouveau dépôt

1. Ouvre ton nouveau dépôt GitHub (vide).
2. Clique sur **uploading an existing file**.
3. Glisse-y **tout le contenu de ce dossier** (en gardant les sous-dossiers
   `app/`, `.github/`, et les fichiers `build.gradle.kts`,
   `settings.gradle.kts`, `gradle.properties` à la racine).

Attention : GitHub par upload web ne garde pas toujours les dossiers vides
ou profondément imbriqués correctement selon ton navigateur. Si l'upload web
échoue ou mélange les dossiers, utilise plutôt Git en ligne de commande
(étape 1 bis) ou l'éditeur en ligne (github.dev).

### 1 bis. Avec Git (plus fiable pour toute une arborescence)

Dans ton terminal Kali, à l'intérieur de ce dossier décompressé :
```
git init
git remote add origin https://github.com/TON-COMPTE/TON-DEPOT.git
git add .
git commit -m "Projet Android MIKE MG"
git branch -M main
git push -u origin main
```
GitHub te demandera de t'identifier (nom d'utilisateur + un **token** à
créer dans GitHub > Settings > Developer settings > Personal access tokens,
pas ton mot de passe de compte).

## 2. Vérifie ton lien dans MainActivity.kt

Dans `app/src/main/java/com/mikemg/botparis/MainActivity.kt`, la ligne :
```kotlin
private val BOT_URL = "https://paris-lo40.onrender.com"
```
doit correspondre exactement à l'adresse de ton bot sur Render.

## 3. Lancer la compilation

1. Sur ton dépôt GitHub, va dans l'onglet **Actions**.
2. Tu dois voir le workflow **« Compiler l'APK MIKE MG »**. S'il ne s'est
   pas lancé tout seul après ton envoi, clique dessus, puis **Run workflow**
   (bouton à droite), puis confirme.
3. Attends 3 à 6 minutes. Un rond vert ✅ signifie que l'APK est prêt ; une
   croix rouge ❌ signifie qu'il y a une erreur (ouvre les logs pour voir
   laquelle, et montre-la-moi).

## 4. Récupérer l'APK

1. Clique sur le workflow terminé (celui avec le ✅).
2. Tout en bas de la page, dans **Artifacts**, clique sur
   **mike-mg-apk** : ça télécharge un fichier `.zip`.
3. Ouvre ce zip, il contient `app-debug.apk`.

## 5. Installer sur ton téléphone

1. Transfère `app-debug.apk` sur ton téléphone (câble USB, ou envoie-le-toi
   par WhatsApp/Drive).
2. Ouvre le fichier depuis ton téléphone. Android demandera d'autoriser
   l'installation depuis cette source la première fois : accepte.
3. L'appli **MIKE MG** s'installe avec sa propre icône, comme une vraie
   application.

## Limites à connaître

- C'est un **APK de debug**, pas une version "release" signée : parfait pour
  ton usage personnel, mais ne vise pas le Play Store sans étape
  supplémentaire (signature, version release).
- Si tu changes le lien du bot (`BOT_URL`) ou n'importe quel fichier du
  projet et que tu le renvoies sur GitHub, Actions recompile automatiquement
  un nouvel APK à retélécharger.
