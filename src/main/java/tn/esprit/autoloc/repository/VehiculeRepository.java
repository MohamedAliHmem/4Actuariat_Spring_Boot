package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1 – Rechercher tous les véhicules ayant une marque précise
    List<Vehicule> findByMarque(String marque);

    // 2 – Rechercher tous les véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3 – Rechercher les véhicules ayant un statut DISPONIBLE
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 5 – Rechercher les véhicules dont la marque contient une chaîne saisie
    List<Vehicule> findByMarqueContaining(String marque);

    // 6 – Rechercher les véhicules dont le modèle commence par une chaîne saisie
    List<Vehicule> findByModeleStartingWith(String modele);

    // 8 – Rechercher les véhicules dont le tarif est supérieur à 100 DT
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9 – Rechercher les véhicules dont le tarif est inférieur à 50 DT
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10 – Rechercher les véhicules dont le tarif est supérieur ou égal à 80 DT
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // 11 – Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12 – Rechercher les véhicules appartenant à la catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule cat1, CategorieVehicule cat2);

    // 13 – Rechercher les véhicules d'une marque donnée ET dont le tarif est inférieur à 100 DT
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // 17 – Afficher les véhicules disponibles classés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18 – Afficher les véhicules classés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
