package com.example.test.service;

import com.example.test.model.Label;
import com.example.test.repository.LabelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LabelService {


    @Autowired
    LabelRepository labelRepository;

    public List<Label> getAllLabels() {
        return labelRepository.findAll();
    }

    public Optional<Label> getById(Long id) {
        return labelRepository.findById(id);
    }

    public void updateLabel(Label label) {
        labelRepository.save(label);

    }

    public void deleteLabelById(Long id) {
        labelRepository.deleteById(id);
    }

    public void deleteLabel(Label label) {

        labelRepository.delete(label);
    }
}
