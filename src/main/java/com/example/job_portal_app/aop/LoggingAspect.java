package com.example.job_portal_app.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // return type, fully qualified class name, method name, args - to specify the particular method

    // @Before("execution(String com.example.job_portal_app.JobController.home())") for the home() method
    // @Before("execution(* *.*(..))")     // For all methods in all classes
    @Before("execution(* com.example.job_portal_app.service.JobService.addJob(..)) || execution(* com.example.job_portal_app.service.JobService.getAllJobs(..))")
    public void logMethodCall(JoinPoint jp) {
        LOGGER.info("Method called: " + jp.getSignature().getName());
    }

    @After("execution(* com.example.job_portal_app.service.JobService.addJob(..)) || execution(* com.example.job_portal_app.service.JobService.getAllJobs(..))")
    public void logMethodExecuted(JoinPoint jp) {
        LOGGER.info("Method executed: " + jp.getSignature().getName());
    }

    
}
