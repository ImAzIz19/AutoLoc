package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceLoggingAspect {

  private static final Logger LOGGER = LoggerFactory.getLogger(ServiceLoggingAspect.class);

  @Pointcut("execution(public * tn.esprit.autoloc.autolocapi.service..*(..))")
  public void serviceMethods() {
  }

  @Before("serviceMethods()")
  public void logMethodEntry(JoinPoint joinPoint) {
    LOGGER.info("Debut de l'appel de {}", joinPoint.getSignature().toShortString());
  }

  @Around("serviceMethods()")
  public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
    long startTime = System.nanoTime();
    try {
      return joinPoint.proceed();
    } finally {
      long durationInMillis = (System.nanoTime() - startTime) / 1_000_000;
      LOGGER.info("Duree d'execution de {} : {} ms",
        joinPoint.getSignature().toShortString(), durationInMillis);
    }
  }

  @AfterReturning("serviceMethods()")
  public void logMethodSuccess(JoinPoint joinPoint) {
    LOGGER.info("Execution reussie de {}", joinPoint.getSignature().toShortString());
  }

  @AfterThrowing(pointcut = "serviceMethods()", throwing = "exception")
  public void logMethodException(JoinPoint joinPoint, Throwable exception) {
    LOGGER.error("Echec de {} : {}", joinPoint.getSignature().toShortString(), exception.getMessage());
  }

  @After("serviceMethods()")
  public void logMethodExit(JoinPoint joinPoint) {
    LOGGER.info("Fin de l'appel de {}", joinPoint.getSignature().toShortString());
  }
}