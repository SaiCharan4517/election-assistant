package com.election_assistant.service;

import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    public String getResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("register")) {
            return "To register as a voter:\n1. Visit NVSP portal\n2. Fill Form 6\n3. Upload documents (Aadhaar, address proof)\n4. Submit and track status.";
        }

        if (message.contains("documents")) {
            return "Required documents:\n- Aadhaar Card\n- Address Proof\n- Age Proof (18+)";
        }

        if (message.contains("vote") || message.contains("how")) {
            return "Steps to vote:\n1. Register\n2. Get Voter ID\n3. Find polling booth\n4. Carry ID\n5. Cast vote on election day.";
        }

        if (message.contains("polling")) {
            return "You can find your polling booth via NVSP website or Google Maps.";
        }

        return "I can help with voter registration, documents, polling booth info, and election process. Ask me anything!";
    }
}
