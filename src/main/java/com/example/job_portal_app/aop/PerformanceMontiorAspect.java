package com.example.job_portal_app.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMontiorAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMontiorAspect.class);

    // Monitor the performance of methods - time taken to execute the methods
    @Around("execution(* com.example.job_portal_app.service.JobService.getAllJobs(..))")
    public Object monitorTime(ProceedingJoinPoint pjp) throws Throwable {

        // To be executed before the actual method
        long startTime = System.currentTimeMillis();

        // Execute the actual method
        Object obj = pjp.proceed();

        // To be executed after the actual method
        long endTime = System.currentTimeMillis();

        LOGGER.info("Time taken by " + pjp.getSignature().getName() + ": " + (startTime - endTime) + "ms");

        return obj;
    }
}
