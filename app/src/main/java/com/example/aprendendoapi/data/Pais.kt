package com.example.aprendendoapi.data

    data class Pais(
        val name: Name,
        val capital: List<String>,
        val population: Long,
        val flags: Flags
    )

    data class Name(
        val common: String
    )

    data class Flags(
        val png: String
    )
