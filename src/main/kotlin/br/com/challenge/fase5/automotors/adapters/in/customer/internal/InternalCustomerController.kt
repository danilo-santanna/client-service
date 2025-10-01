package br.com.challenge.fase5.automotors.adapters.`in`.customer.internal

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import br.com.challenge.fase5.automotors.core.port.`in`.customer.ManageCustomerUseCase
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/internal/customers")
class InternalCustomerController(
    private val useCase: ManageCustomerUseCase
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody c: Customer): Customer = useCase.create(c)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = useCase.delete(id)
}
