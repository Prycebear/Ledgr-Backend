package com.example.ledgrbackend.service;

import com.example.ledgrbackend.model.TestItem;
import com.example.ledgrbackend.repository.TestItemRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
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
        List<TestItem> items = testItemRepository.findAll();

        // Add fake data if database is empty
        if (items.isEmpty()) {
            items.addAll(generateFakeData());
        }

        return items;
    }

    public Optional<TestItem> getTestItemById(Long id) {
        Optional<TestItem> item = testItemRepository.findById(id);

        // Return fake data for testing if not found in database
        if (item.isEmpty()) {
            return Optional.of(generateFakeSingleItem(id));
        }

        return item;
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

    private List<TestItem> generateFakeData() {
        List<TestItem> fakeItems = new ArrayList<>();

        fakeItems.add(new TestItem(1L, "Sample Item 1", "This is the first test item with some fake data", System.currentTimeMillis() - 86400000));
        fakeItems.add(new TestItem(2L, "Sample Item 2", "This is the second test item with some fake data", System.currentTimeMillis() - 172800000));
        fakeItems.add(new TestItem(3L, "Sample Item 3", "This is the third test item with some fake data", System.currentTimeMillis() - 259200000));
        fakeItems.add(new TestItem(4L, "Important Task", "Complete the project documentation and testing", System.currentTimeMillis() - 3600000));
        fakeItems.add(new TestItem(5L, "Review Code", "Review pull requests and provide feedback to team members", System.currentTimeMillis() - 1800000));

        return fakeItems;
    }

    private TestItem generateFakeSingleItem(Long id) {
        return new TestItem(id, "Test Item #" + id, "This is a fake test item for demonstration purposes", System.currentTimeMillis());
    }
}

