package com.dev.healthysystem.controller;

import com.dev.healthysystem.entity.Pacient;
import com.dev.healthysystem.repository.PacientRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@AllArgsConstructor
public class System {

    PacientRepository  pacientRepository;
    
    @GetMapping( "/listAll")
    public Iterable<Pacient> listAll(){
        return pacientRepository.findAll();
    }
    
    @GetMapping("/listById/{id}")
    public Pacient listById(@PathVariable Long id){
        return pacientRepository.findById(id).get();
    }
    
    @PostMapping("/singup")
    public Pacient singUp(@RequestBody Pacient pacient) {
        return pacientRepository.save(pacient);
    }

    @PutMapping("/update/{id}")
    public Pacient update(@PathVariable Long id, @RequestBody Pacient pacient) {
        pacient.setId(id);
        Pacient updated = pacientRepository.save(pacient);
        return updated;
    }
     
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id ){
        pacientRepository.deleteById(id);
        return  ResponseEntity.ok("Deletado com sucesso");
    }
}
