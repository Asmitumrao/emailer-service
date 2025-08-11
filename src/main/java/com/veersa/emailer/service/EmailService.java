package com.veersa.emailer.service;

import com.veersa.emailer.dto.EmailRequest;

public interface EmailService {


    void sendEmail(EmailRequest request);
}
