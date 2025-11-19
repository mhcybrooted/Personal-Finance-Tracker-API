package root.cyb.mh.transactionmanagment;

import lombok.Data;

@Data
public class Transaction {
    private Long id;
    private String type;
    private Double amount;
    private String description;
    private String date;
    private String paymentMethod;
}
