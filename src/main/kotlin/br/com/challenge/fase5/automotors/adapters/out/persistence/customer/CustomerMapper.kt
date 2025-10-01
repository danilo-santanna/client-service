package br.com.challenge.fase5.automotors.adapters.out.persistence.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import org.springframework.stereotype.Component
import java.time.Instant

@Component
object CustomerMapper {
    fun toDomain(e: CustomerEntity) = Customer(
        id = e.id,
        name = e.name,
        email = e.email,
        cpf = e.cpf,
        phone = e.phone,
        createdAt = e.createdAt,
        updatedAt = e.updatedAt
    )

    fun toEntity(d: Customer) = CustomerEntity(
        id = d.id,
        name = d.name,
        email = d.email,
        cpf = d.cpf,
        phone = d.phone,
        createdAt = d.createdAt ?: Instant.now(),
        updatedAt = d.updatedAt ?: Instant.now()
    )
}
