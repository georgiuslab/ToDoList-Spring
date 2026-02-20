package lab.georgius.entity;

public class Record {
    private final String task;
    private RecordStatus status;

    public Record(String task){
        this.task = task;
        this.status = RecordStatus.ACTIVE;
    }

    public Record(String task, RecordStatus status) {
        this.task = task;
        this.status = status;
    }

    public String getTask() {
        return task;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }
}
