package dao;

import java.util.List;

/**
 * Interface générique pour les opérations CRUD
 * @param <T> Type d'entité
 */
public interface IDao<T> {

    /**
     * Crée une entité dans la base de données
     * @param o l'entité à créer
     * @return true si la création a réussi, false sinon
     */
    boolean create(T o);

    /**
     * Supprime une entité de la base de données
     * @param o l'entité à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    boolean delete(T o);

    /**
     * Met à jour une entité dans la base de données
     * @param o l'entité à mettre à jour
     * @return true si la mise à jour a réussi, false sinon
     */
    boolean update(T o);

    /**
     * Recherche une entité par son identifiant
     * @param id identifiant de l'entité
     * @return l'entité trouvée ou null si non trouvée
     */
    T findById(int id);

    /**
     * Retourne la liste de toutes les entités
     * @return liste des entités
     */
    List<T> findAll();
}
