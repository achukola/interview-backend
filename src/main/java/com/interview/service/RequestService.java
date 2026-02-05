package com.interview.service;

import com.interview.entity.UserRequest;
import com.interview.repository.RequestRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RequestService {

    @Autowired
    private RequestRepository repository;

    public UserRequest saveRequest(UserRequest request) {
        return repository.save(request);
    }

    public List<UserRequest> getAllRequests() {
        return repository.findAll();
    }

    public void deleteRequest(Long id) {
        repository.deleteById(id);
    }

    public UserRequest updateRequest(Long id, UserRequest updatedInfo) {
        //Find user id first
        Optional<UserRequest> existing = repository.findById(id);

        if(existing.isPresent()) {
            UserRequest request = existing.get();
            //update fields
            request.setName(updatedInfo.getName());
            request.setEmail(updatedInfo.getEmail());
            request.setMessage(updatedInfo.getMessage());
            //save updated version
            return repository.save(request);
        } else {
            return null; //or throw error
        }
    }
}