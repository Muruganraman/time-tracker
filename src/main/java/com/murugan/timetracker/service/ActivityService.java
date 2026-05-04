package com.murugan.timetracker.service;

import com.murugan.timetracker.model.Activity;
import com.murugan.timetracker.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository repo;

    public String add(Activity a) {

        int total = getTotal();

        if (total + a.getHours() > 24) {
            return "❌ Cannot exceed 24 hours";
        }

        repo.save(a);   // 🔥 DB la save
        return "✅ Saved in DB";
    }

    public List<Activity> getAll() {
        return repo.findAll();   // 🔥 DB la fetch
    }

    public int getTotal() {
        int sum = 0;
        for (Activity a : repo.findAll()) {
            sum += a.getHours();
        }
        return sum;
    }

    public int getRemaining() {
        return 24 - getTotal();
    }

    public int getProductiveTime() {
        int sum = 0;
        for (Activity a : repo.findAll()) {
            if ("Productive".equalsIgnoreCase(a.getCategory())) {
                sum += a.getHours();
            }
        }
        return sum;
    }
}