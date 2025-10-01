package br.com.challenge.fase5.automotors.adapters.out.persistence.customer

import jakarta.persistence.*
import java.time.Instant
import java.time.OffsetDateTime

@Entity
@Table(name = "customers")
data class CustomerEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, length = 150)
    val name: String,

    @Column(nullable = false, unique = true, length = 150)
    val email: String,

    @Column(nullable = false, unique = true, length = 11)
    val cpf: String,

    @Column(nullable = true, length = 20)
    val phone: String? = null,

    @Column(name = "created_at", nullable = false)
    val createdAt: Instant = Instant.now(),

    @Column(name = "updated_at", nullable = false)
    val updatedAt: Instant = Instant.now()
)
