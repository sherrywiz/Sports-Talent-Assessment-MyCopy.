package com.SportTelentAssesment.SportTelentAssesment.utill;

import com.SportTelentAssesment.SportTelentAssesment.dto.ResponseModel;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class CommonResponse {

    public static ResponseModel createResponse(HttpStatus status, String message, Object data, Object error) {

        return ResponseModel.builder()
                .status(status)
                .message(message)
                .data(data)
                .errors(error)
                .build();
    }
}
