package com.example.user.management.system.dto;

import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import jakarta.servlet.http.HttpServletRequest;



public class ExceptionDetailBuilder {
	 /**
     * The ExceptionDetail object under construction.
     */
    private final ExceptionDetails exceptionDetail;

    /**
     * Constructs a new ExceptionDetailBuilder.
     */
    public ExceptionDetailBuilder() {
        exceptionDetail = new ExceptionDetails();
    }

    /**
     * Invoke this method to obtain the ExceptionDetail object after using builder methods to populate it.
     * 
     * @return An ExceptionDetail object.
     */
    public ExceptionDetails build() {
        return exceptionDetail;
    }

    /**
     * Populate the ExceptionDetail attributes with information from the Exception. Returns this ExceptionDetailBuilder
     * to chain method invocations.
     * 
     * @param ex An Exception.
     * @return This ExceptionDetailBuilder object.
     */
    public ExceptionDetailBuilder exception(final Exception ex) {
        if (ex != null) {
            
            exceptionDetail.setMessage(ex.getMessage());
        }
        return this;
    }
    
    public ExceptionDetailBuilder exceptionMsg(final String exMsg) {
        if (exMsg != null) {
            
            exceptionDetail.setMessage(exMsg);
        }
        return this;
    }

    /**
     * Populate the ExceptionDetail attributes with information from a HttpStatus. Returns this ExceptionDetailBuilder
     * to chain method invocations.
     * 
     * @param status A HttpStatus.
     * @return This ExceptionDetailBuilder object.
     */
    public ExceptionDetailBuilder httpStatus(final HttpStatus status) {
        if (status != null) {
            exceptionDetail.setStatus(status.value());
         
        }
          return this;
    }

    /**
     * Populate the ExceptionDetail attributes with information from a WebRequest. Typically use either a WebRequest or
     * HttpServletRequest, but not both. Returns this ExceptionDetailBuilder to chain method invocations.
     * 
     * @param request A WebRequest.
     * @return This ExceptionDetailBuilder object.
     */
    public ExceptionDetailBuilder webRequest(final WebRequest request) {
        if (request instanceof ServletWebRequest) {
            final HttpServletRequest httpRequest = ((ServletWebRequest) request)
                    .getNativeRequest(HttpServletRequest.class);
            return httpServletRequest(httpRequest);
        }
        return this;
    }

    /**
     * Populate the ExceptionDetail attributes with information from a HttpServletRequest. Typically use either a
     * WebRequest or HttpServletRequest, but not both. Returns this ExceptionDetailBuilder to chain method invocations.
     * 
     * @param request A HttpServletRequest.
     * @return This ExceptionDetailBuilder object.
     */
    public ExceptionDetailBuilder httpServletRequest(final HttpServletRequest request) {
        if (request != null) {
            exceptionDetail.setMethod(request.getMethod());
            exceptionDetail.setPath(request.getServletPath());
        }
        return this;
    }
}
