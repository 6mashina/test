package com.example.test.controller;


import com.example.test.model.Label;
import com.example.test.service.LabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.NoSuchElementException;

@Controller
@RequestMapping("/labels")
public class LabelController {

    private final String folder = "src/main/resources/static/";
    @Autowired
    private LabelService labelService;

    @GetMapping("")
    public ModelAndView getAllLabels(Model model) {
        ModelAndView mav = new ModelAndView("labels");
        mav.addObject("labels", labelService.getAllLabels());
        mav.addObject("label", new Label());
        return mav;
    }

    @PostMapping("/save")
    public String saveLabel(@ModelAttribute("label") Label label,
                            @RequestParam("imageFile") MultipartFile imageFile,
                            BindingResult bindingResult) throws IOException {
        if (!imageFile.isEmpty()) {
            String imagePath = saveImage(imageFile);
            System.out.println(imagePath);
            label.setImage(imagePath);
        }
        labelService.updateLabel(label);
        return "redirect:/labels";
    }

    @PostMapping("/delete")
    public String deleteLabel(@RequestParam(value = "labelId",required = false)  Long id, Model model) {
        if (id == null) {
            model.addAttribute("logError", "Выберите запись");
            return "redirect:/labels";
        }
        deleteImage(folder + labelService.getById(id).orElseThrow(() -> new NoSuchElementException("Not found label")).getImage());

        labelService.deleteLabelById(id);
        return "redirect:/labels";
    }

    @PostMapping("/update")
    public String deleteLabel(@ModelAttribute("label") Label label,
                              @RequestParam("imageFile") MultipartFile imageFile,
                              @RequestParam("updId") Long id,
                              BindingResult bindingResult) throws IOException {
        if (!imageFile.isEmpty()) {
            String imagePath = saveImage(imageFile);
            label.setImage(imagePath);
        }
        Label oldLabel = labelService.getById(id).orElseThrow(() ->
                new NoSuchElementException("Not found label"));

        oldLabel.setNumber(label.getNumber());
        oldLabel.setText(label.getText());
        oldLabel.setDate(label.getDate());
        labelService.updateLabel(label);
        return "redirect:/labels";
    }


    private String saveImage(MultipartFile imageFile) throws IOException {

        byte[] bytes = imageFile.getBytes();
        Path path = Paths.get(folder + "images/" + imageFile.getOriginalFilename());
        Files.write(path, bytes);
        return "/images/" + imageFile.getOriginalFilename();
    }


    private boolean deleteImage(String path) {
        try {
            File image = new File(path);
            return image.delete();
        } catch (Exception e) {
            return false;
        }
    }
}
