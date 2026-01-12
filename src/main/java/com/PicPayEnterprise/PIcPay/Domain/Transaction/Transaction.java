package com.PicPayEnterprise.PIcPay.Domain.Transaction;

import com.PicPayEnterprise.PIcPay.Domain.User.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity(name = "transactions")
@Table(name = "transactions")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    @ManyToOne
    @JoinColumn(name ="sender_id")
    private User sender;
    @ManyToOne
    @JoinColumn(name ="receiver_id")
    private User receiver;
    private LocalDateTime timestemp;
}
