package org.example

import org.example.service.SwapiService

fun main() {

    while (true) {

        println("\n===== STAR WARS API =====")
        println("1 - Buscar personagem")
        println("2 - Buscar planeta")
        println("3 - Buscar nave")
        println("4 - Buscar filme")

        println("5 - Listar personagens")
        println("6 - Listar planetas")
        println("7 - Listar naves")
        println("8 - Listar filmes")

        println("9 - Sair")
        print("Escolha uma opção: ")

        val opcao = readLine()

        when (opcao) {
            "1" -> buscarPersonagem()
            "2" -> buscarPlaneta()
            "3" -> buscarNave()
            "4" -> buscarFilme()
            "5" -> listarPersonagens()
            "6" -> listarPlanetas()
            "7" -> listarNaves()
            "8" -> listarFilmes()

            "9" -> {
                println("Encerrando programa. . .")
                return
            }
            else -> println("Opção inválida!")
        }
    }
}

// Buscas

fun buscarPersonagem() {

    println("\nDigite o nome do personagem: ")
    val nome = readLine() ?: return

    val response = SwapiService.searchPerson(nome)

    if (response != null && response.results.isNotEmpty()) {

        println("\n===== RESULTADOS =====")

        response.results.forEach { person ->
            println("\nNome: ${person.name}")
            println("Nascimento: ${person.birth_year}")
            println("Gênero: ${person.gender}")
            println("Altura: ${person.height}")
            println("Peso: ${person.mass}")
        }

    } else {
        println("Personagem não encontrado.")
    }
}

fun buscarPlaneta() {

    println("\nDigite o nome do planeta: ")
    val nome = readLine() ?: return

    val response = SwapiService.searchPlanet(nome)

    if (response != null && response.results.isNotEmpty()) {

        val planet = response.results[0]

        println("\n===== PLANETA =====")
        println("Nome: ${planet.name}")
        println("Clima: ${planet.climate}")
        println("Terreno: ${planet.terrain}")
        println("População: ${planet.population}")
        println("Diâmetro: ${planet.diameter}")

    } else {
        println("Planeta não encontrado.")
    }
}

fun buscarNave() {

    println("\nDigite o nome da nave:")
    val nome = readLine() ?: return

    val response = SwapiService.searchStarship(nome)

    if (response != null && response.results.isNotEmpty()) {

        val ship = response.results[0]

        println("\n===== NAVE =====")
        println("Nome: ${ship.name}")
        println("Modelo: ${ship.model}")
        println("Fabricante: ${ship.manufacturer}")
        println("Velocidade: ${ship.max_atmosphering_speed}")

    } else {
        println("Nave não encontrada.")
    }
}

fun buscarFilme() {

    println("\nDigite o nome do filme:")
    val nome = readLine() ?: return

    val response = SwapiService.searchFilm(nome)

    if (response != null && response.results.isNotEmpty()) {

        val film = response.results[0]

        println("\n===== FILME =====")
        println("Título: ${film.title}")
        println("Diretor: ${film.director}")
        println("Produtor: ${film.producer}")
        println("Lançamento: ${film.release_date}")

    } else {
        println("Filme não encontrado.")
    }
}

//Listas

fun listarPersonagens() {

    val people = SwapiService.getAllPeople()

    println("\n===== PERSONAGENS =====")

    people.forEachIndexed { index, person ->
        println("${index + 1} - ${person.name}")
    }
}

fun listarPlanetas() {

    val planets = SwapiService.getAllPlanets()

    println("\n===== PLANETAS =====")

    planets.forEachIndexed { index, planet ->
        println("${index + 1} - ${planet.name}")
    }
}

fun listarNaves() {

    val ships = SwapiService.getAllStarships()

    println("\n===== NAVES =====")

    ships.forEachIndexed { index, ship ->
        println("${index + 1} - ${ship.name}")
    }
}

fun listarFilmes() {

    val films = SwapiService.getAllFilms()

    println("\n===== FILMES =====")

    films.forEachIndexed { index, film ->
        println("${index + 1} - ${film.title}")
    }
}