package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    // ── CRUD de base ──

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        Vehicule created = vehiculeService.addVehicule(vehicule);
        return ResponseEntity.created(URI.create("/vehicules/" + created.getIdVehicule())).body(created);
    }

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAllVehicules();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> findById(@PathVariable Long id) {
        Vehicule vehicule = vehiculeService.findVehiculeById(id);
        return vehicule == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(vehicule);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        if (vehiculeService.findVehiculeById(id) == null) return ResponseEntity.notFound().build();
        vehicule.setIdVehicule(id);
        return ResponseEntity.ok(vehiculeService.updateVehicule(vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (vehiculeService.findVehiculeById(id) == null) return ResponseEntity.notFound().build();
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    // ── Partie I – Recherches simples ──

    // 1 – GET /vehicules/search/marque?marque=Toyota
    @GetMapping("/search/marque")
    public List<Vehicule> findByMarque(@RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    // 2 – GET /vehicules/search/categorie?categorie=SUV
    @GetMapping("/search/categorie")
    public List<Vehicule> findByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    // 3 – GET /vehicules/search/disponibles
    @GetMapping("/search/disponibles")
    public List<Vehicule> findDisponibles() {
        return vehiculeService.findByStatutDisponible();
    }

    // ── Partie II – Recherches partielles ──

    // 5 – GET /vehicules/search/marque-containing?marque=Toy
    @GetMapping("/search/marque-containing")
    public List<Vehicule> findByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    // 6 – GET /vehicules/search/modele-starting?modele=Cor
    @GetMapping("/search/modele-starting")
    public List<Vehicule> findByModeleStartingWith(@RequestParam String modele) {
        return vehiculeService.findByModeleStartingWith(modele);
    }

    // ── Partie III – Comparaisons numériques ──

    // 8 – GET /vehicules/search/tarif-gt?tarif=100
    @GetMapping("/search/tarif-gt")
    public List<Vehicule> findByTarifGreaterThan(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifGreaterThan(tarif);
    }

    // 9 – GET /vehicules/search/tarif-lt?tarif=50
    @GetMapping("/search/tarif-lt")
    public List<Vehicule> findByTarifLessThan(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifLessThan(tarif);
    }

    // 10 – GET /vehicules/search/tarif-gte?tarif=80
    @GetMapping("/search/tarif-gte")
    public List<Vehicule> findByTarifGreaterThanEqual(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifGreaterThanEqual(tarif);
    }

    // ── Partie IV – Combinaison de critères ──

    // 11 – GET /vehicules/search/marque-disponible?marque=Toyota
    @GetMapping("/search/marque-disponible")
    public List<Vehicule> findByMarqueAndDisponible(@RequestParam String marque) {
        return vehiculeService.findByMarqueAndDisponible(marque);
    }

    // 12 – GET /vehicules/search/suv-ou-berline
    @GetMapping("/search/suv-ou-berline")
    public List<Vehicule> findBySuvOuBerline() {
        return vehiculeService.findBySuvOuBerline();
    }

    // 13 – GET /vehicules/search/marque-tarif?marque=Toyota&tarif=100
    @GetMapping("/search/marque-tarif")
    public List<Vehicule> findByMarqueAndTarifLessThan(@RequestParam String marque, @RequestParam BigDecimal tarif) {
        return vehiculeService.findByMarqueAndTarifLessThan(marque, tarif);
    }

    // ── Partie VI – Tri ──

    // 17 – GET /vehicules/search/disponibles-tri-asc
    @GetMapping("/search/disponibles-tri-asc")
    public List<Vehicule> findDisponiblesOrderByTarifAsc() {
        return vehiculeService.findDisponiblesOrderByTarifAsc();
    }

    // 18 – GET /vehicules/search/tri-tarif-desc
    @GetMapping("/search/tri-tarif-desc")
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeService.findAllOrderByTarifDesc();
    }

    // ── Affectation ──

    // PUT /vehicules/{idVehicule}/affecter-agence/{idAgence}
    @PutMapping("/{idVehicule}/affecter-agence/{idAgence}")
    public ResponseEntity<Vehicule> affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        Vehicule result = vehiculeService.affecterVehicule(idVehicule, idAgence);
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // PUT /vehicules/{idVehicule}/affecter-equipement/{idEquipement}
    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        Vehicule result = vehiculeService.affecterEquipement(idVehicule, idEquipement);
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // PUT /vehicules/{idVehicule}/desaffecter-equipement/{idEquipement}
    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        Vehicule result = vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }
}
