package model;

public abstract class AbstractTask {
    protected int taskId;
    protected String taskName;
    protected String taskDescription;

    public AbstractTask() {
        this.taskId = 0;
        this.taskName = "blank";
        this.taskDescription = "blank";
    }

    public AbstractTask(int taskId, String taskName, String taskDescription) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    public abstract String getTaskStatus();
    public abstract void setTaskStatus(String status);

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }
}
