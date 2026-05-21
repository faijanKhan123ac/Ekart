package flipkartlocal.faijane_kart.Controller;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class PaymentController {

    @PostMapping("/payment/create")
    public ResponseEntity<?> createOrder(@RequestParam int amount) {
        try {
            RazorpayClient client = new RazorpayClient(
                    "YOUR_KEY_ID",
                    "YOUR_KEY_SECRET"
            );

            JSONObject data = new JSONObject();
            data.put("amount", amount * 100); // Convert Rs → paise
            data.put("currency", "INR");
            data.put("receipt", "txn_" + System.currentTimeMillis());

            Order order = client.Orders.create(data);

            return ResponseEntity.ok(order.toString());
        }
        catch (Exception e) {
            return ResponseEntity.status(500).body("Payment init failed: " + e.getMessage());
        }
    }
}
