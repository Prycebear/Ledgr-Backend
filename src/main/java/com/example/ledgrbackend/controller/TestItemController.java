package com.example.ledgrbackend.controller;

import com.example.ledgrbackend.model.TestItem;
import com.example.ledgrbackend.service.TestItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/test-items")
public class TestItemController {

    private final TestItemService testItemService;

    public TestItemController(TestItemService testItemService) {
        this.testItemService = testItemService;
    }

    @PostMapping
    public ResponseEntity<TestItem> createTestItem(@RequestBody TestItem testItem) {
        TestItem created = testItemService.createTestItem(testItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<TestItem>> getAllTestItems() {
        List<TestItem> items = testItemService.getAllTestItems();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestItem> getTestItemById(@PathVariable Long id) {
        Optional<TestItem> item = testItemService.getTestItemById(id);
        return item.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TestItem> updateTestItem(@PathVariable Long id, @RequestBody TestItem testItem) {
        TestItem updated = testItemService.updateTestItem(id, testItem);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestItem(@PathVariable Long id) {
        testItemService.deleteTestItem(id);
        return ResponseEntity.noContent().build();
    }
}

