package lab.georgius.service;

import lab.georgius.dao.RecordDao;
import lab.georgius.entity.Record;
import lab.georgius.entity.RecordStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordService {
    private final RecordDao recordDao;

    @Autowired
    public RecordService(RecordDao recordDao) {
        this.recordDao = recordDao;
    }

    public List<Record> getAllRecords(){
        return recordDao.getAllRecords();
    }

    public void addRecord(String task){
        if (task != null && !task.isBlank()) {
            recordDao.addRecord(new Record(task));
        }
    }

    public void updateStatus(String title, RecordStatus newStatus){
        recordDao.updateStatus(title, newStatus);
    }

    public void deleteRecord(String task){
        recordDao.deleteRecord(task);
    }
}
