package org.example.springaop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

  /* =========================
  SCOPE (prevents proxying Spring/Boot internals)
  ========================= */

  @Pointcut("within(org.example.springaop..*)")
  private void inMyApp() {}

  /* =========================
  NON-ANNOTATED POINTCUTS
  ========================= */

  // 1) execution — method signature
  @Pointcut("execution(* org.example.springaop.service.PersonService.getPersonByName(..))")
  private void executionExample() {}

  @Before("executionExample()")
  public void beforeExecutionExample() {
    System.out.println("execution -> PersonService.getPersonByName()");
  }

  // 2) within — declaring class
  @Pointcut("within(org.example.springaop.controller.PersonController)")
  private void withinExample() {}

  @After("withinExample()")
  public void afterWithinExample() {
    System.out.println("within -> PersonController method");
  }

  // 3) this — proxy type
  @Pointcut("this(org.example.springaop.service.PersonService)")
  private void thisExample() {}

  @Before("thisExample()")
  public void beforeThisExample() {
    System.out.println("this -> proxy implements PersonService");
  }

  // 4) target — target object type
  @Pointcut("target(org.example.springaop.service.PersonService)")
  private void targetExample() {}

  @AfterReturning("targetExample()")
  public void afterTargetExample() {
    System.out.println("target -> real object is PersonService");
  }

  // 5) args — runtime argument types (SCOPED to your app!)
  @Pointcut("inMyApp() && args(String, ..)")
  private void argsExample() {}

  @Before("argsExample()")
  public void beforeArgsExample() {
    System.out.println("args -> first argument is String (org.example.springaop..*)");
  }

  /* =========================
  ANNOTATED POINTCUTS
  ========================= */

  // 6) @annotation — method annotation (SCOPED to your app)
  @Pointcut("inMyApp() && @annotation(org.springframework.web.bind.annotation.GetMapping)")
  private void annotationExample() {}

  @Around("annotationExample()")
  public Object aroundAnnotationExample(ProceedingJoinPoint joinPoint) throws Throwable {
    System.out.println("annotation -> before @GetMapping: " + joinPoint.getSignature());
    Object result = joinPoint.proceed();
    System.out.println("annotation -> after @GetMapping: " + joinPoint.getSignature());
    return result;
  }

  // 7) @within — declaring class annotation (SCOPED to your app)
  @Pointcut("inMyApp() && @within(org.springframework.web.bind.annotation.RestController)")
  private void withinAnnotationExample() {}

  @Before("withinAnnotationExample()")
  public void beforeWithinAnnotationExample() {
    System.out.println("within (annotation) -> class annotated with @RestController");
  }

  // 8) @target — target class annotation (SCOPED to your app)
  @Pointcut("inMyApp() && @target(org.springframework.stereotype.Service)")
  private void targetAnnotationExample() {}

  @After("targetAnnotationExample()")
  public void afterTargetAnnotationExample() {
    System.out.println("target (annotation) -> target annotated with @Service");
  }

  // 9) @args — argument annotations (SCOPED to your app)
  @Pointcut("inMyApp() && @args(org.springframework.validation.annotation.Validated)")
  private void argsAnnotationExample() {}

  @Before("argsAnnotationExample()")
  public void beforeArgsAnnotationExample() {
    System.out.println("args (annotation) -> argument class annotated with @Validated");
  }
}
