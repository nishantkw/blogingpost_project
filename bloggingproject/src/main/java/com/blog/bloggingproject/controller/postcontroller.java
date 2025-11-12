package com.blog.bloggingproject.controller;

import com.blog.bloggingproject.model.post;
import com.blog.bloggingproject.repository.postrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class postcontroller {
    @Autowired
    postrepo repo;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listPosts", repo.findAll());
        return "index";
    }

    // Show new post form
    @GetMapping("/new")
    public String newpost(Model model) {
        model.addAttribute("post", new post());
        return "newpost";  // newpost.html page for creating posts
    }

    // Save new post
    @PostMapping("/save")
    public String savepost(@ModelAttribute("post") post post) {
        repo.save(post);
        return "redirect:/";
    }

    // Show edit form for existing post
    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model) {
        post existingPost = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid post ID: " + id));
        model.addAttribute("post", existingPost);
        return "editpost";  // editpost.html page for editing
    }

    // Update existing post
    @PostMapping("/update")
    public String updatepost(@ModelAttribute("post") post post) {
        repo.save(post);  // save updates existing post if ID present
        return "redirect:/";
    }

    // Delete post by ID
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id) {
        post existingPost = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid post ID: " + id));
        repo.delete(existingPost);
        return "redirect:/";
    }
}
