package br.com.challenge.fase5.automotors.adapters.`in`.web.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import br.com.challenge.fase5.automotors.core.port.`in`.customer.ManageCustomerUseCase
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/customers")
class CustomerController(
    private val useCase: ManageCustomerUseCase
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody @Valid request: CreateCustomerRequest): CustomerResponse {
        val created = useCase.create(request.toDomain())
        return created.toResponse()
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): CustomerResponse {
        val cust = useCase.get(id)
        return cust.toResponse()
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody @Valid request: UpdateCustomerRequest): CustomerResponse {
        // Fetch current to reuse timestamps/id if you prefer; or delegate to use case directly
        val updated = useCase.update(id, request.toDomainForUpdate(id))
        return updated.toResponse()
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        useCase.delete(id)
    }
}

/* Helper to create a domain object for update keeping the same id */
private fun UpdateCustomerRequest.toDomainForUpdate(id: Long) = Customer(
    id = id,
    name = name,
    email = email,
    cpf = "",
    phone = phone,
    createdAt = null,
    updatedAt = null
)
