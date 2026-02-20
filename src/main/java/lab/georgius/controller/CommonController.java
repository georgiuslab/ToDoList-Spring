package lab.georgius.controller;

import lab.georgius.entity.Record;
import lab.georgius.entity.RecordStatus;
import lab.georgius.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CommonController {
    private final RecordService recordService;

    @Autowired
    public CommonController(RecordService recordService) {
        this.recordService = recordService;
    }

    @RequestMapping("/")
    public String getToHomePage(){
        return "redirect:/home";
    }

    @RequestMapping("/home")
    public String getMainPage(Model model){
        List<Record> records = recordService.getAllRecords();
        int activeRecords = (int)records.stream().filter(record -> record.getStatus() == RecordStatus.ACTIVE).count();
        int done = (int)records.stream().filter(record -> record.getStatus() == RecordStatus.DONE).count();
        model.addAttribute("records", records);
        model.addAttribute("activeTasks", activeRecords);
        model.addAttribute("done", done);
        return "main-page";
    }

    @RequestMapping(value = "/add-record", method = RequestMethod.POST)
    public String addRecord(@RequestParam String task){
        recordService.addRecord(task);
        return "redirect:/home";
    }

    @RequestMapping(value = "/make-task-done", method = RequestMethod.POST)
    public String updateStatus(@RequestParam String task){
        recordService.updateStatus(task, RecordStatus.DONE);
        return "redirect:/home";
    }

    @RequestMapping(value = "/delete-record", method = RequestMethod.POST)
    public String deleteRecord(@RequestParam String task){
        recordService.deleteRecord(task);
        return "redirect:/home";
    }
}
