package com.example.ep1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before(
            "execution(* com.example.ep1.controller.*.*(..))"
    )
    public void beforeController(
            JoinPoint joinPoint) {

        System.out.println(
                "[BEFORE] Method: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "[BEFORE] Args: "
                        + Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterReturning(
            pointcut =
                    "execution(* com.example.ep1.service.*.*(..))",
            returning = "result"
    )
    public void afterReturningService(
            JoinPoint joinPoint,
            Object result) {

        System.out.println(
                "[AFTER RETURNING] Method: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "[AFTER RETURNING] Result: "
                        + result
        );
    }

    @Around(
            "execution(* com.example.ep1.controller.*.*(..))"
    )
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println(
                "[AROUND] "
                        + joinPoint.getSignature().getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}