package br.com.challenge.fase5.automotors.adapters.out.persistence.customer

import org.springframework.data.jpa.repository.JpaRepository

interface CustomerJpaRepository : JpaRepository<CustomerEntity, Long> {
    fun existsByCpf(cpf: String): Boolean
    fun existsByEmail(email: String): Boolean
}
