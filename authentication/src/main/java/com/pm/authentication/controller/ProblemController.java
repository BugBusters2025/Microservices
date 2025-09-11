package com.pm.authentication.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.pm.authentication.entity.Problem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProblemController {
    private final List<Problem> list = new ArrayList<>();

    @PostMapping("/add-problem")
    public Problem addProblem(@RequestBody Problem problem) {
        list.add(problem);
        return problem;
    }

    @GetMapping("/show-problems")
    public List<Problem> showProblem() {
        return Collections.unmodifiableList(list);
    }
}
