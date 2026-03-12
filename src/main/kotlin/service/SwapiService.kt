package org.example.service

import org.example.client.ApiClient
import org.example.model.*
import org.example.util.JsonUtil

object SwapiService {

    // Personagens
    fun getAllPeople(): List<Person> {

        val allPeople = mutableListOf<Person>()
        var url: String? = "https://swapi.dev/api/people/"

        while (url != null) {

            val json = ApiClient.get(url) ?: break
            val response = JsonUtil.json.decodeFromString<PeopleResponse>(json)

            allPeople.addAll(response.results)

            url = response.next
        }

        return allPeople
    }

    fun searchPerson(name: String): PeopleResponse? {

        val url = "https://swapi.dev/api/people/?search=$name"
        val json = ApiClient.get(url) ?: return null

        return JsonUtil.json.decodeFromString<PeopleResponse>(json)
    }


    // Planetas
    fun getAllPlanets(): List<Planet> {

        val allPlanets = mutableListOf<Planet>()
        var url: String? = "https://swapi.dev/api/planets/"

        while (url != null) {

            val json = ApiClient.get(url) ?: break
            val response = JsonUtil.json.decodeFromString<PlanetResponse>(json)

            allPlanets.addAll(response.results)

            url = response.next
        }

        return allPlanets
    }

    fun searchPlanet(name: String): PlanetResponse? {

        val url = "https://swapi.dev/api/planets/?search=$name"
        val json = ApiClient.get(url) ?: return null

        return JsonUtil.json.decodeFromString<PlanetResponse>(json)
    }


    // Naves
    fun getAllStarships(): List<Starship> {

        val allShips = mutableListOf<Starship>()
        var url: String? = "https://swapi.dev/api/starships/"

        while (url != null) {

            val json = ApiClient.get(url) ?: break
            val response = JsonUtil.json.decodeFromString<StarshipResponse>(json)

            allShips.addAll(response.results)

            url = response.next
        }

        return allShips
    }

    fun searchStarship(name: String): StarshipResponse? {

        val url = "https://swapi.dev/api/starships/?search=$name"
        val json = ApiClient.get(url) ?: return null

        return JsonUtil.json.decodeFromString<StarshipResponse>(json)
    }


    // Filmes
    fun getAllFilms(): List<Film> {

        val json = ApiClient.get("https://swapi.dev/api/films/") ?: return emptyList()
        val response = JsonUtil.json.decodeFromString<FilmResponse>(json)

        return response.results
    }

    fun searchFilm(name: String): FilmResponse? {

        val url = "https://swapi.dev/api/films/?search=$name"
        val json = ApiClient.get(url) ?: return null

        return JsonUtil.json.decodeFromString<FilmResponse>(json)
    }
}