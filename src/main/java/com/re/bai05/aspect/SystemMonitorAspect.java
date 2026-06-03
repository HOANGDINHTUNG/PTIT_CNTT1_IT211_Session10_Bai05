package com.re.bai05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SystemMonitorAspect {
    private static final Logger log = LoggerFactory.getLogger(SystemMonitorAspect.class);

    @Pointcut("execution(* com.re.bai05.service.*.*(..))")
    public void serviceLayer() {}

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String requestId = MDC.get("requestId");
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        log.error("[{}] - [{}.{}] - Error: [{}]", requestId, className, methodName, ex.getMessage());
    }
}
