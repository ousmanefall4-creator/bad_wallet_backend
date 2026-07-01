# ⚙️ Bad Wallet Backend (API REST)

L'API Backend de l'application de gestion de portefeuille (Wallet), développée avec **Java** et **Spring Boot**. Cette API fournit tous les services nécessaires au fonctionnement de l'application mobile Flutter.

---

## 🛠️ Technologies Utilisées

* **Framework :** Spring Boot (Java)
* **Architecture :** REST API
* **Gestion des dépendances :** Maven

---

## 🚀 Points d'entrée de l'API (Endpoints)

* `POST /api/auth/login` : Authentification des utilisateurs (Login)
* `GET /api/auth/login` : Récupération des données de test d'authentification

---

## 🏗️ Structure du Projet

Le backend est structuré de manière simple et efficace pour l'examen :

```text
src/main/java/com/example/bad_wallet_backend/
│
├── AuthController.java            # Gestion des routes d'authentification
└── BadWalletBackendApplication.java # Point d'entrée de l'application Spring Boot