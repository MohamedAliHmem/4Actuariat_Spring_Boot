package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long idVehicule);

    Vehicule findVehiculeById(Long idVehicule);

    List<Vehicule> findAllVehicules();

    // Partie I
    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByStatutDisponible();

    // Partie II
    List<Vehicule> findByMarqueContaining(String marque);

    List<Vehicule> findByModeleStartingWith(String modele);

    // Partie III
    List<Vehicule> findByTarifGreaterThan(BigDecimal tarif);

    List<Vehicule> findByTarifLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifGreaterThanEqual(BigDecimal tarif);

    // Partie IV
    List<Vehicule> findByMarqueAndDisponible(String marque);

    List<Vehicule> findBySuvOuBerline();

    List<Vehicule> findByMarqueAndTarifLessThan(String marque, BigDecimal tarif);

    // Partie VI
    List<Vehicule> findDisponiblesOrderByTarifAsc();

    List<Vehicule> findAllOrderByTarifDesc();

    // Affectation
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
