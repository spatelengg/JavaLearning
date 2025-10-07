package com.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.demo.application.repository.IBaseRepository;
import com.demo.domain.BaseEntity;

public class BaseController<T extends BaseEntity<Tid>, Tid> {

    protected final IBaseRepository<T, Tid> repo;

    public BaseController(IBaseRepository<T, Tid> baseRepository) {
        this.repo = baseRepository;
    }

    @GetMapping()
    public List<T> getAll() {
        var abc = repo.findAll();
        return abc;
    }

    @GetMapping("/{id}")
    public T getById(@PathVariable("id") Tid id) {
        return repo.findById(id).orElse(null);
    }

    @PostMapping()
    public boolean save(T entity) {
        repo.save(entity);
        return true;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Tid id) {
        repo.deleteById(id);
    }
}
