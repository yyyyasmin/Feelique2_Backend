package feelique_web.demo.rest.controller;

import feelique_web.demo.business.service.MoodEntryService;
import feelique_web.demo.rest.model.MoodEntry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MoodEntryController {

    private final MoodEntryService moodEntryService;

    public MoodEntryController(MoodEntryService moodEntryService) {
        this.moodEntryService = moodEntryService;
    }


    @GetMapping("/moods")
    public List<MoodEntry> getMoodEntries() {
        return moodEntryService.getAllMoods();
    }
}