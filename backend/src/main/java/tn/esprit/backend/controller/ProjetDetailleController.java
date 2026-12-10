package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin("http://localhost:8083")
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;
    private final IProjetService projetService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleDto dto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        applyDto(projetDetaille, dto);
        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleDto dto) {
        ProjetDetaille projetDetaille = projetDetailleService.getProjetDetailleById(dto.id());
        if (projetDetaille == null) {
            return null;
        }
        applyDto(projetDetaille, dto);
        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    private void applyDto(ProjetDetaille projetDetaille, ProjetDetailleDto dto) {
        projetDetaille.setDescription(dto.description());
        projetDetaille.setTechnologie(dto.technologie());
        projetDetaille.setCoutProvisoire(dto.coutProvisoire());
        projetDetaille.setDateDebut(dto.dateDebut());
        if (dto.projet() != null && dto.projet().id() != null) {
            projetDetaille.setProjet(projetService.getProjetById(dto.projet().id()));
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
