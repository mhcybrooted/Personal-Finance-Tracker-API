package root.cyb.mh.transactionmanagment.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import root.cyb.mh.transactionmanagment.Transaction;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

    private final List<Transaction> transactions;

    @GetMapping
    public ResponseEntity<List<Transaction>> getTransactions() {
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransaction(@PathVariable Long id) {
        return ResponseEntity.ok(transactions.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null));
    }

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {
        transactions.add(transaction);
        return ResponseEntity.ok(transaction);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Transaction> deleteTransaction(@PathVariable Long id) {
        transactions.removeIf(t -> t.getId().equals(id));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(@PathVariable Long id, @RequestBody Transaction updatedtransaction) {
        transactions.forEach(t -> {
            if (t.getId().equals(id)) {
                t.setDescription(updatedtransaction.getDescription());
                t.setDate(updatedtransaction.getDate());
                t.setPaymentMethod(updatedtransaction.getPaymentMethod());
                t.setType(updatedtransaction.getType());
                t.setAmount(updatedtransaction.getAmount());
            }
        });
        return ResponseEntity.ok(updatedtransaction);
    }

}
