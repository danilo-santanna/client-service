package br.com.challenge.fase5.automotors.adapters.out.persistence.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import br.com.challenge.fase5.automotors.core.port.out.customer.CustomerRepositoryPort
import org.springframework.stereotype.Component
import org.springframework.data.repository.findByIdOrNull

@Component
class CustomerJpaAdapter(
    private val repo: CustomerJpaRepository,
    private val mapper: CustomerMapper
) : CustomerRepositoryPort {

    override fun save(c: Customer): Customer {
        val saved = repo.save(CustomerMapper.toEntity(c))
        return CustomerMapper.toDomain(saved)
    }

    override fun findById(id: Long): Customer =
        repo.findByIdOrNull(id)?.let { mapper.toDomain(it) }
            ?: throw NoSuchElementException("Customer $id not found")

    override fun deleteById(id: Long) {
        repo.deleteById(id)
    }

    override fun existsByCpf(cpf: String): Boolean = repo.existsByCpf(cpf)

    override fun existsByEmail(email: String): Boolean = repo.existsByEmail(email)
}
