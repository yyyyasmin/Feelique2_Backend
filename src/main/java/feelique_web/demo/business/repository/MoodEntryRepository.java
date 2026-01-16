package feelique_web.demo.business.repository;

import org.springframework.stereotype.Repository;
import feelique_web.demo.rest.model.MoodEntry;
import org.springframework.data.repository.CrudRepository;


@Repository
public interface MoodEntryRepository extends CrudRepository<MoodEntry, Long> {
    // Standard-Methoden wie save, findById, findAll, deleteById sind automatisch verfügbar
}