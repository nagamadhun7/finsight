package com.finsight.consumer;

import com.finsight.model.Transaction;
import com.finsight.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransactionConsumer {

    private final TransactionRepository transactionRepository;

    @KafkaListener(topics = "transactions", groupId = "finsight-risk-group")
    public void consume(Transaction transaction) {
        log.info("Received transaction: {} | amount: {} | merchant: {}",
            transaction.getTransactionId(),
            transaction.getAmount(),
            transaction.getMerchantCategory());

        transactionRepository.save(transaction);

        log.info("Saved transaction: {}", transaction.getTransactionId());
    }
}