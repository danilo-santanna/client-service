package br.com.challenge.fase5.automotors.adapters.`in`.web.customer

import br.com.challenge.fase5.automotors.core.domain.customer.Customer
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class CreateCustomerRequest(
    @field:NotBlank @field:Size(max = 120)
    val name: String,

    @field:NotBlank @field:Email @field:Size(max = 120)
    val email: String,

    // simple pattern: 11 digits; check-digit validation can be in service
    @field:NotBlank @field:Pattern(regexp = "\\d{11}", message = "CPF must contain exactly 11 digits")
    val cpf: String,

    @field:Pattern(regexp = "\\+?\\d{8,20}", message = "Invalid phone number")
    val phone: String? = null
)

data class UpdateCustomerRequest(
    @field:NotBlank @field:Size(max = 120)
    val name: String,

    @field:NotBlank @field:Email @field:Size(max = 120)
    val email: String,

    // keep CPF immutable after create; do not expose here
    @field:Pattern(regexp = "\\+?\\d{8,20}", message = "Invalid phone number")
    val phone: String? = null
)

data class CustomerResponse(
    val id: Long,
    val name: String,
    val email: String,
    val cpf: String,
    val phone: String?,
    val createdAt: java.time.Instant?,
    val updatedAt: java.time.Instant?
)

/* --- Mappers between DTOs and Domain (pure) --- */

fun CreateCustomerRequest.toDomain() = Customer(
    id = null,
    name = name,
    email = email,
    cpf = cpf,
    phone = phone,
    createdAt = null,
    updatedAt = null
)

fun Customer.toResponse() = CustomerResponse(
    id = requireNotNull(id) { "Customer id should not be null when building response" },
    name = name,
    email = email,
    cpf = cpf,
    phone = phone,
    createdAt = createdAt,
    updatedAt = updatedAt
)