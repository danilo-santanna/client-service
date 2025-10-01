package br.com.challenge.fase5.automotors.core.port.`in`.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer

interface ManageCustomerUseCase {
    fun create(c: Customer): Customer
    fun update(id: Long, c: Customer): Customer
    fun delete(id: Long)
    fun get(id: Long): Customer
}