package nastyazhabko.dev;

import nastyazhabko.dev.aop.Loggable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class TaskExecutor {
    private Task task;


    public TaskExecutor(Task task) {
        this.task = task;
    }

    @Loggable(value = "Error", logRepeat = 3)
    public void executeTask() {
        System.out.println("Я выполняю задачу " + task.getName()
                + ". Она занимаем " + task.getDuration() + " времени.");
    }
}
