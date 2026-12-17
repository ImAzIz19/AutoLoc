package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.Test;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import tn.esprit.autoloc.autolocapi.aspect.ServiceLoggingAspect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServiceLoggingAspectTest {

  @Test
  void logsSuccessfulServiceExecution() {
    SampleService proxy = createProxy();

    assertEquals("ok", proxy.successfulOperation());
  }

  @Test
  void logsServiceExecutionFailure() {
    SampleService proxy = createProxy();

    assertThrows(IllegalStateException.class, proxy::failingOperation);
  }

  private SampleService createProxy() {
    AspectJProxyFactory factory = new AspectJProxyFactory(new SampleService());
    factory.addAspect(new ServiceLoggingAspect());
    return factory.getProxy();
  }

  public static class SampleService {
    public String successfulOperation() {
      return "ok";
    }

    public void failingOperation() {
      throw new IllegalStateException("Expected test exception");
    }
  }
}