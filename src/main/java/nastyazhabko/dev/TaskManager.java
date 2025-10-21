package nastyazhabko.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import nastyazhabko.dev.aop.Loggable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {
    private final Task task;


    @Autowired
    public TaskManager(Task task) {
        this.task = task;
    }


    @Loggable
    public Integer printTask(){
        if (task == null) {
            System.out.println("No current task");
        }
        else {
            System.out.println("Current Task: " + task.toString());
        }
//        throw new RuntimeException("Exception in printTask");

        return task.getDuration();
    }

    @PostConstruct
    public void postConstract() {
//        System.out.println("TaskManager post constract");
    }

    @PreDestroy
    public void preDestroy() {

//        System.out.println("TaskManager predestroy");
    }
}
