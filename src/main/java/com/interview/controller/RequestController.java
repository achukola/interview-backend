package com.interview.controller;

import com.interview.entity.UserRequest;
import com.interview.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RequestController {

    @Autowired
    private RequestService service;

    @PostMapping("/submit")
    public UserRequest submit(@RequestBody UserRequest request) {
        return service.saveRequest(request);
    }

    @GetMapping("/requests")
    public List<UserRequest> getRequests() {
        return service.getAllRequests();
    }

    @DeleteMapping("/requests/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteRequest(id);
        return "Deleted request with ID:" + id;
    }

    @PutMapping("/requests/{id}")
    public UserRequest update(@PathVariable Long id, @RequestBody UserRequest request) {
        return service.updateRequest(id, request);
    }

}