package com.murugan.timetracker.controller;

import com.murugan.timetracker.model.Activity;
import com.murugan.timetracker.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
public class ActivityController {

    @Autowired
    private ActivityService service;

    @PostMapping
    public String add(@RequestBody Activity a) {
        return service.add(a);
    }

    @GetMapping
    public List<Activity> getAll() {
        return service.getAll();
    }

    @GetMapping("/total")
    public int total() {
        return service.getTotal();
    }

    @GetMapping("/remaining")
    public int remaining() {
        return service.getRemaining();
    }

    @GetMapping("/productive")
    public int productive() {
        return service.getProductiveTime();
    }
}