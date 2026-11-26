package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {
    private final IMaintenanceService maintenanceService;

    // ── CRUD de base ──

    @PostMapping
    public ResponseEntity<Maintenance> create(@RequestBody Maintenance maintenance) {
        Maintenance created = maintenanceService.addMaintenance(maintenance);
        return ResponseEntity.created(URI.create("/maintenances/" + created.getIdMaintenance())).body(created);
    }

    @GetMapping
    public List<Maintenance> findAll() {
        return maintenanceService.findAllMaintenances();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> findById(@PathVariable Long id) {
        Maintenance maintenance = maintenanceService.findMaintenanceById(id);
        return maintenance == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(maintenance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Maintenance> update(@PathVariable Long id, @RequestBody Maintenance maintenance) {
        if (maintenanceService.findMaintenanceById(id) == null) return ResponseEntity.notFound().build();
        maintenance.setIdMaintenance(id);
        return ResponseEntity.ok(maintenanceService.updateMaintenance(maintenance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (maintenanceService.findMaintenanceById(id) == null) return ResponseEntity.notFound().build();
        maintenanceService.deleteMaintenance(id);
        return ResponseEntity.noContent().build();
    }

    // ── Partie V – Dates ──

    // 16 – GET /maintenances/search/date-fin-between?dateDebut=2025-01-01&dateFin=2025-12-31
    @GetMapping("/search/date-fin-between")
    public List<Maintenance> findByDateFinBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return maintenanceService.findByDateFinBetween(dateDebut, dateFin);
    }
}
