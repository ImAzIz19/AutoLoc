# AutoLoc

## Requêtes de consultation

L'API est disponible sous `http://localhost:8081/api`. La documentation interactive
Swagger UI se trouve à `http://localhost:8081/api/swagger-ui/index.html` (OpenAPI JSON :
`http://localhost:8081/api/v3/api-docs`). Les requêtes ci-dessous sont des `GET` sans
corps; renseigner les identifiants correspondant aux données présentes dans la base.

### Requêtes dérivées (keyword)

| Besoin | Endpoint à essayer dans Swagger ou Postman |
| --- | --- |
| Contrats d'un client par nom et prénom | `GET /contrats/recherche/client?nom=Ben%20Ali&prenom=Amine` |
| Réservations d'un client pour un véhicule, entre deux dates de fin, triées de la plus récente à la plus ancienne | `GET /reservations/recherche/client-vehicule?clientId=1&vehiculeId=1&dateDebut=2026-01-01&dateFin=2026-12-31` |
| Agences ayant au moins un contrat dont le montant est supérieur au seuil | `GET /agences/avec-contrats?montantMin=500.00` |

### Requêtes JPQL (`@Query`)

| Besoin | Endpoint à essayer dans Swagger ou Postman |
| --- | --- |
| Véhicules disponibles dans une ville, pour une catégorie et une période, sans réservation chevauchante | `GET /vehicules/disponibles?ville=Tunis&categorie=CITADINE&dateDebut=2026-12-20&dateFin=2026-12-25` |
| Chiffre d'affaires des contrats par agence | `GET /agences/chiffre-affaires` |
| Contrats valides arrivant à échéance sous N heures | `GET /contrats/echeance?heures=48` |
| Cinq clients ayant le plus de réservations | `GET /clients/top-reservations` |

Les catégories autorisées sont `CITADINE`, `BERLINE`, `SUV` et `UTILITAIRE`.
Les dates de réservation sont inclusives : deux périodes qui se touchent sur une même
journée sont considérées comme chevauchantes. Les réservations `ANNULEE` ne bloquent
pas la disponibilité. Le champ `dateFin` du modèle étant de type `LocalDate`, l'heure
d'échéance d'un contrat est interprétée à minuit au début de cette date.

Exemple de test rapide :

```bash
curl "http://localhost:8081/api/vehicules/disponibles?ville=Tunis&categorie=CITADINE&dateDebut=2026-12-20&dateFin=2026-12-25"
```

Les endpoints sont également listés sous les tags « Clients », « Contrats »,
« Réservations », « Agences » et « Véhicules » dans Swagger UI. Les captures d'écran
de l'exécution doivent être prises dans Swagger UI ou Postman après démarrage de l'API
et avec des données présentes dans la base.