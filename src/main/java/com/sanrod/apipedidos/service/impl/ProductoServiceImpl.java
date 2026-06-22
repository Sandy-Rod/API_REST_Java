package com.sanrod.apipedidos.service.impl;

import com.sanrod.apipedidos.entity.Producto;
import com.sanrod.apipedidos.repository.ProductoRepository;
import com.sanrod.apipedidos.service.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;

    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Producto> findAll(Pageable pageable, String search) {
        if(search == null || search.trim().isEmpty()){
            return repository.findAll(pageable);
        }
        return repository.findByNombreContainingIgnoreCase(pageable, search);
    }

    @Override
    public Producto findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public Producto create(Producto obj) {
        return repository.save(obj);
    }

    @Override
    public Producto update(Long id, Producto obj) {
        if(repository.existsById(id)){
            obj.setId(id);
            return repository.save(obj);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
