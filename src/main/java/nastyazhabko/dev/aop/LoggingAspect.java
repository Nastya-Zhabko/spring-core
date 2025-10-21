package nastyazhabko.dev.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(* nastyazhabko.dev.TaskManager.*(..))")
//    public void logBefore(JoinPoint joinPoint) {
//        System.out.println("Перед вызовом метода: " + joinPoint.getSignature().getName());
//    }
//
//    @AfterReturning(
//            value = "execution(* nastyazhabko.dev.TaskManager.*(..))",
//            returning = "result")
//    public void logAfterReturning(JoinPoint joinPoint, Object result) {
//        System.out.println("После возвращения результата метода: "
//                + joinPoint.getSignature().getName() + " результат= " + result);
//    }
//
//    @AfterThrowing(value = "execution(* nastyazhabko.dev.TaskManager.*(..))",
//            throwing = "exception")
//    public void logAfterThrowing(JoinPoint joinPoint, Exception exception) {
//        System.out.println("После завершения метода " + joinPoint.getSignature().getName() + " с ошибкой " + exception);
//    }
//
//    @After("execution(* nastyazhabko.dev.TaskManager.*(..))")
//    public void logAfter(JoinPoint joinPoint) {
//        System.out.println("После выполнения метода "+ joinPoint.getSignature().getName());
//    }

//    @Around("execution(* nastyazhabko.dev.TaskManager.*(..))")
//    public Object logAround(
//            ProceedingJoinPoint joinPoint
//    ) throws Throwable {
//        System.out.println("До метода");
//        Integer result = (Integer) joinPoint.proceed();
//        System.out.println("После метода");
//        return result;
//    }

    @Before("@annotation(loggable)")
    public void log(
            JoinPoint joinPoint,
            Loggable loggable
    ) {
        for (int i=0; i<loggable.logRepeat();i++) {
            System.out.printf("LOG %s: before method=%s\n",
                    loggable.value(),
                    joinPoint.getSignature().getName()
            );
        }
    }


}
