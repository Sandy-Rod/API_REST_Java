package com.sanrod.apipedidos.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PageableService <T, ID> {
    Page<T> findAll(Pageable pageable, String search);
    T findById(ID id);
    T create(T obj);
    T update(ID id, T obj);
    void delete(ID id);


}
