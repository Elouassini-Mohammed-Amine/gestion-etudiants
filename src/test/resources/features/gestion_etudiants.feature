# language: fr
Fonctionnalité: Gestion des étudiants via l'API REST

  Scénario: Ajouter un étudiant avec succès
    Quand j'ajoute un étudiant avec le nom "Sara Alaoui" et l'email "sara@univ.ma"
    Alors le code de réponse est 201
    Et la liste des étudiants contient "Sara Alaoui"

  Scénario: Refuser un doublon d'email
    Étant donné qu'un étudiant existe avec le nom "Sara Alaoui" et l'email "sara@univ.ma"
    Quand j'ajoute un étudiant avec le nom "Autre Nom" et l'email "sara@univ.ma"
    Alors le code de réponse est 409
    Et le message d'erreur est "Cet email est déjà utilisé"

  Scénario: Refuser un étudiant sans nom
    Quand j'ajoute un étudiant avec le nom "" et l'email "vide@univ.ma"
    Alors le code de réponse est 400
    Et le message d'erreur est "Le nom est obligatoire"

  Scénario: Refuser un email invalide
    Quand j'ajoute un étudiant avec le nom "Youssef" et l'email "email-invalide"
    Alors le code de réponse est 400
    Et le message d'erreur est "L'email est invalide"
