package root.cyb.mh.transactionmanagment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
public class TransactionConfig {
    @Bean
    public List<Transaction> transactions() {
        return new ArrayList<Transaction>();
    }
}
