package com.krish.ecommerce.service;


import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final String KEY_ID="rzp_test_SQBNy1VLYMXqE1";
    private static final String KEY_SECRET="cVQCfTY6DBnKvoiez0pKjBMd";

    public String createOrder(Double amount)throws RazorpayException{
        RazorpayClient client=new RazorpayClient(KEY_ID,KEY_SECRET);

        JSONObject option=new JSONObject();
        option.put("amount",amount*10);
        option.put("currency", "INR");
        option.put("receipt", "txn_123456");

        Order order = client.orders.create(option);

        return order.toString();
    }
}
