package lab.georgius.dao;

import lab.georgius.entity.Record;
import lab.georgius.entity.RecordStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Repository
public class RecordDao {
    private final List<Record> recordList = new ArrayList<>(
            Arrays.asList(
                    new Record("Go To Gym", RecordStatus.ACTIVE),
                    new Record("Learn Spring", RecordStatus.DONE),
                    new Record("Get a new Job", RecordStatus.ACTIVE)
            )
    );

    public List<Record> getAllRecords(){
        return new ArrayList<>(recordList);
    }

    public void addRecord(Record record){
        recordList.add(record);
    }

    public void updateStatus(String task, RecordStatus newStatus){
        for(Record record : recordList){
            if(record.getTask().equals(task)){
                record.setStatus(newStatus);
                break;
            }
        }
    }

    public void deleteRecord(String task){
        recordList.removeIf(i -> i.getTask().equals(task));
    }
}
