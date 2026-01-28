package com.example.job_portal_app;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class InputValidationAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(InputValidationAspect.class);

    // Assume there's a getJob() method in service
    @Around("execution(* com.example.job_portal_app.service.getJob(..)) && args(postId)")
    public Object validateAndUpdate(ProceedingJoinPoint pjp, int postId) throws Throwable {
        if (postId < 0) {
            LOGGER.info("postId is negative, updating it");
            postId = -postId;
            LOGGER.info("New postId value: " + postId);
        }

        Object obj = pjp.proceed(new Object[]{postId});

        return obj;
    }
}
