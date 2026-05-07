package com.example.ledgrbackend.service;

import com.example.ledgrbackend.model.TestItem;
import com.example.ledgrbackend.repository.TestItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TestItemService {

    private final TestItemRepository testItemRepository;

    public TestItemService(TestItemRepository testItemRepository) {
        this.testItemRepository = testItemRepository;
    }

    public TestItem createTestItem(TestItem testItem) {
        testItem.setCreatedAt(System.currentTimeMillis());
        return testItemRepository.save(testItem);
    }

    public List<TestItem> getAllTestItems() {
        return testItemRepository.findAll();
    }

    public Optional<TestItem> getTestItemById(Long id) {
        return testItemRepository.findById(id);
    }

    public TestItem updateTestItem(Long id, TestItem testItem) {
        return testItemRepository.findById(id).map(existing -> {
            existing.setName(testItem.getName());
            existing.setDescription(testItem.getDescription());
            return testItemRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("TestItem not found"));
    }

    public void deleteTestItem(Long id) {
        testItemRepository.deleteById(id);
    }
}

