package com.example.session8_ex4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspect {

    @Pointcut("execution(* com.example.session8_ex4.service.*.*(..))")
    public void serviceLayer() {}

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Exception ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        System.out.println("====== [EXCEPTION LOG] ======");
        System.out.println("Class   : " + className);
        System.out.println("Method  : " + methodName);
        System.out.println("Message : " + ex.getMessage());
        System.out.println("=============================");
    }
}
