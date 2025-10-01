package br.com.challenge.fase5.automotors.core.usecase.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import br.com.challenge.fase5.automotors.core.port.`in`.customer.ManageCustomerUseCase
import br.com.challenge.fase5.automotors.core.port.out.customer.CustomerRepositoryPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ManageCustomerService(
    private val repo: CustomerRepositoryPort
) : ManageCustomerUseCase {

    @Transactional
    override fun create(c: Customer): Customer {
        require(!repo.existsByEmail(c.email)) { "Email already in use" }
        require(!repo.existsByCpf(c.cpf)) { "CPF already in use" }
        return repo.save(c)
    }

    @Transactional
    override fun update(id: Long, c: Customer): Customer {
        val current: Customer = repo.findById(id)
            //.orElseThrow { NoSuchElementException("Customer $id not found") }

        val toSave = current.copy(
            name = c.name,
            email = c.email,
            phone = c.phone
        )
        return repo.save(toSave)
    }

    @Transactional
    override fun delete(id: Long) {
        // garante 404/erro se não existir
        repo.findById(id) //.orElseThrow { NoSuchElementException("Customer $id not found") }
        repo.deleteById(id)
    }

    override fun get(id: Long): Customer =
        repo.findById(id) //.orElseThrow { NoSuchElementException("Customer $id not found") }
}
