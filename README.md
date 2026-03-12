# 🚀 StarWars API - Kotlin

Aplicação Kotlin que consome a **[SWAPI (Star Wars API)](https://swapi.dev/)**, permitindo buscar e listar personagens, planetas, naves e filmes do universo Star Wars.

> Projeto desenvolvido inicialmente como CLI no IntelliJ IDEA, com planos de migração para Android com interface gráfica.

---

## 📋 Funcionalidades

- 🔍 **Buscar** personagem, planeta, nave ou filme por nome
- 📃 **Listar** todos os personagens, planetas, naves e filmes disponíveis na API
- Paginação automática ao listar todos os recursos
- Serialização/desserialização de JSON com `kotlinx.serialization`

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Descrição |
|---|---|
| **Kotlin** | Linguagem principal |
| **OkHttp** | Cliente HTTP para requisições à API |
| **kotlinx.serialization** | Desserialização de JSON |
| **SWAPI** | API pública do universo Star Wars |

---

## 📁 Estrutura do projeto

```
StarWars-API/
└── src/
    └── main/
        └── kotlin/
            ├── client/
            │   └── ApiClient.kt         # Cliente HTTP (OkHttp)
            ├── model/
            │   ├── Film.kt              # Data class de Filme
            │   ├── FilmResponse.kt      # Resposta paginada de Filmes
            │   ├── Person.kt            # Data class de Personagem
            │   ├── PeopleResponse.kt    # Resposta paginada de Personagens
            │   ├── Planet.kt            # Data class de Planeta
            │   ├── PlanetResponse.kt    # Resposta paginada de Planetas
            │   ├── Starship.kt          # Data class de Nave
            │   └── StarshipResponse.kt  # Resposta paginada de Naves
            ├── service/
            │   └── SwapiService.kt      # Lógica de consumo da API
            ├── util/
            │   └── JsonUtil.kt          # Configuração do Json serializer
            └── Main.kt                  # Ponto de entrada (menu interativo)
```

---

## 🖥️ Menu da aplicação

```
===== STAR WARS API =====
1 - Buscar personagem
2 - Buscar planeta
3 - Buscar nave
4 - Buscar filme
5 - Listar personagens
6 - Listar planetas
7 - Listar naves
8 - Listar filmes
9 - Sair
```

---

## 🌐 Sobre a SWAPI

A **[SWAPI](https://swapi.dev/)** é uma API REST pública e gratuita com dados do universo Star Wars. Não requer autenticação.

**Base URL:** `https://swapi.dev/api/`

Recursos utilizados neste projeto:

| Endpoint | Descrição |
|---|---|
| `/people/?search=` | Busca personagens por nome |
| `/planets/?search=` | Busca planetas por nome |
| `/starships/?search=` | Busca naves por nome |
| `/films/?search=` | Busca filmes por título |
