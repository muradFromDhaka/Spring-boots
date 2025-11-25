package com.abc.springRestCRUD.Config;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ApiLoggingAspect {

	// Match only your REST Controllers
	@Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
	public void restControllerMethods() {
	}

//	@Around("restControllerMethods()")
//	public Object logRestApi(ProceedingJoinPoint pjp) throws Throwable {
//
//		long start = System.currentTimeMillis();
//
//		MethodSignature methodSignature = (MethodSignature) pjp.getSignature();
//
//		String className = methodSignature.getDeclaringType().getSimpleName();
//		String methodName = methodSignature.getName();
//
//		Object[] args = pjp.getArgs();
//
//		System.out.println("════════════════════════════════════");
//		System.out.println("▶ API CALL");
//		System.out.println("Controller : " + className);
//		System.out.println("Method     : " + methodName);
//		System.out.println("Arguments  : " + Arrays.toString(args));
//
//		// Execute actual controller method
//		Object response = pjp.proceed();
//
//		long duration = System.currentTimeMillis() - start;
//
//		System.out.println("◀ API RESPONSE");
//		System.out.println("Returned   : " + response);
//		System.out.println("⏱ Time     : " + duration + " ms");
//		System.out.println("════════════════════════════════════\n");
//
//		return response;
//	}

	// Pointcut for all controller methods
	@Pointcut("execution(* com.abc.springRestCRUD.service.ProductService.*(..))")
	public void productMethods() {
	}

	// Pointcut for all controller methods
	@Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
	public void controllerMethods() {
	}

//	@Around("controllerMethods()")
//	public Object logApiCall(ProceedingJoinPoint pjp) throws Throwable {
//
//		long start = System.currentTimeMillis();
//
//		String methodName = pjp.getSignature().toShortString();
//		Object[] args = pjp.getArgs();
//		System.out.println("▶ API Call: " + methodName);
//		System.out.println("   Arguments: " + Arrays.toString(args));
//
//		Object result = pjp.proceed(); // execute actual method
//
//		long timeTaken = System.currentTimeMillis() - start;
//
//		System.out.println("◀ API Response: " + result);
//		System.out.println("⏱ Execution Time: " + timeTaken + " ms");
//
//		return result;
//	}

	// Before advice
	@Before("productMethods()")
	public void beforeAdvice(JoinPoint joinPoint) {
		System.out.println("Before method: " + joinPoint.getSignature());
	}

	// Before advice
//    @After("productMethods()")
//    public void afterAdvice(JoinPoint joinPoint) {
//    	System.out.println("after method: " + joinPoint.getSignature());
//    }

}
