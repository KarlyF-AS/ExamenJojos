package org.example;

import org.example.model.Saga;
import org.example.service.ConexionService;
import org.example.service.SagaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Secuencia {

    @Autowired
    private ConexionService conexionService;
    @Autowired
    private SagaService sagaService;

    public void executar(Secuencia secuencia) {


    }
}
