package freelance.test.pdfformparser.controller;

import freelance.test.pdfformparser.response.generic.ErrorPayload;
import freelance.test.pdfformparser.response.generic.SuccessPayload;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class BaseController {

    protected ResponseEntity<SuccessPayload> sendSuccessResponse(String message) {
        return new ResponseEntity<>(new SuccessPayload(message), HttpStatus.OK);
    }
    protected ResponseEntity<SuccessPayload> sendSuccessResponse(String message, HttpStatus status) {
        return new ResponseEntity<>(new SuccessPayload(message), status);
    }
    protected ResponseEntity<SuccessPayload> sendSuccessResponse(String message, Object data) {
        return new ResponseEntity<>(new SuccessPayload(message, data), HttpStatus.OK);
    }
    protected ResponseEntity<SuccessPayload> sendSuccessResponse(String message, Object data, HttpStatus status) {
        return new ResponseEntity<>(new SuccessPayload(message, data), status);
    }

    protected ResponseEntity<ErrorPayload> sendErrorResponse(String message) {
        return new ResponseEntity<>(new ErrorPayload(message), HttpStatus.OK);
    }
    protected ResponseEntity<ErrorPayload> sendErrorResponse(String message, HttpStatus status) {
        return new ResponseEntity<>(new ErrorPayload(message), status);
    }
    protected ResponseEntity<ErrorPayload> sendErrorResponse(String message, Object errors) {
        return new ResponseEntity<>(new ErrorPayload(message, errors), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    protected ResponseEntity<ErrorPayload> sendErrorResponse(String message, Object errors, HttpStatus status) {
        return new ResponseEntity<>(new ErrorPayload(message, errors), status);
    }
}
