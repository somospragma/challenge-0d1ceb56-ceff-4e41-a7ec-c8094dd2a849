package com.example.eda.infrastructure;

import com.amazonaws.services.sqs.AmazonSQSAsync;
import com.amazonaws.services.sqs.model.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class AWSSQSListener {

    private final SqsAsyncClient sqsAsyncClient;
    @Value("${aws.sqs.queue.url}")
    private String queueUrl;

    public AWSSQSListener(SqsAsyncClient sqsAsyncClient) {
        this.sqsAsyncClient = sqsAsyncClient;
    }

    public CompletableFuture<List<Message>> listenToSQS() {
        ReceiveMessageRequest receiveMessageRequest = ReceiveMessageRequest.builder()
               .queueUrl(queueUrl)
               .maxNumberOfMessages(10)
               .build();
        return sqsAsyncClient.receiveMessage(receiveMessageRequest).thenApply(receiveMessageResponse -> receiveMessageResponse.messages());
    }
}