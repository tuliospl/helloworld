package com.code_with_java.helloworld.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("v2")
public class MessageServiceImpv2 implements IMessageService{

    @Override
    public String sayCustomMessage(String message) {
        return message.toLowerCase();
    }
}
