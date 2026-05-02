package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repo;

    public Shipment addShipment(Shipment s) {
        return repo.save(s);
    }

    public Shipment updateShipment(int id, Shipment s) {
        Optional<Shipment> existing = repo.findById(id);
        if(existing.isPresent()) {
            Shipment obj = existing.get();
            obj.setName(s.getName());
            obj.setDate(s.getDate());
            obj.setStatus(s.getStatus());
            obj.setSource(s.getSource());
            obj.setDestination(s.getDestination());
            obj.setWeight(s.getWeight());
            return repo.save(obj);
        }
        return null;
    }
}
