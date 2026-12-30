# Demo Spring Batch

Application de démonstration Spring Boot pour traiter des transactions bancaires depuis un fichier CSV avec Spring Batch, les enregistrer dans PostgreSQL et mettre à jour le solde des comptes concernés.

## Fonctionnalités

- Import des transactions de `src/main/resources/transactions.csv` via un job Spring Batch.
- Enregistrement des transactions et mise à jour des soldes des comptes.
- Endpoints REST pour lancer les jobs de démonstration et consulter les comptes et transactions.
- Exemple de job planifié et de flows séquentiels/parallèles.

## Prérequis

- Java 21
- PostgreSQL
- Aucune installation Maven séparée n'est nécessaire : le Maven Wrapper est inclus.

## Configuration

Avant le lancement, créez la base PostgreSQL `ebank_batch_db` et vérifiez les paramètres dans `src/main/resources/application.yaml` :

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/ebank_batch_db
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: create

server:
  port: 8080

cron: "0 0 0 * * *"
```

Adaptez l'URL et les identifiants à votre environnement. Ne stockez pas de vrais mots de passe dans le dépôt. La valeur `ddl-auto: create` recrée le schéma au démarrage et peut supprimer les données existantes ; utilisez une stratégie de migration adaptée hors développement.

## Lancer l'application

Depuis la racine du projet :

```powershell
.\mvnw.cmd spring-boot:run
```

L'API est disponible à l'adresse `http://localhost:8080`. Pour compiler et exécuter les tests :

```powershell
.\mvnw.cmd test
```

## API

Les routes suivantes utilisent la méthode HTTP `GET` :

| Route | Description |
| --- | --- |
| `/startJob` | Lance le job d'import `ebankJob` à partir du CSV. |
| `/accounts` | Retourne les comptes bancaires. |
| `/transactions` | Retourne les transactions enregistrées. |
| `/startSequentialJob` | Lance le job de démonstration séquentiel. |
| `/startParallelJob` | Lance le job de démonstration parallèle. |
| `/startComplexJob` | Lance le job de démonstration composé d'étapes séquentielles et parallèles. |

Exemple :

```text
http://localhost:8080/startJob
```

Les routes de lancement répondent avec le nom du job, son identifiant d'exécution et son statut lorsque l'exécution réussit.

## Fichier d'import CSV

Le fichier d'entrée est `src/main/resources/transactions.csv`. Sa première ligne doit respecter exactement cet en-tête :

```csv
id,accountId,date,amount,currency,type,status
```

Chaque ligne décrit une transaction. La date utilise le format ISO `yyyy-MM-dd`; `type` accepte `CREDIT` ou `DEBIT`, et `status` accepte `EXECUTED` ou `CANCELED`. Le compte indiqué par `accountId` doit exister. Les comptes de démonstration `A001` et `A002` sont créés au démarrage de l'application.

Les transactions exécutées modifient le solde : un crédit l'augmente et un débit le diminue. Les transactions annulées sont importées, mais ne modifient pas le solde.

## Planification

La propriété `cron` définit l'expression cron du planificateur (par défaut, tous les jours à minuit, fuseau `Africa/Casablanca`). Le planificateur lance le job de démonstration `complexJob`. Pour activer son exécution automatique, le support de planification Spring doit être activé avec `@EnableScheduling`.
