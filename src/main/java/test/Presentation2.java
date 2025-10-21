package test;

import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        // Initialisation du contexte Spring avec la configuration Hibernate
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du bean DAO pour Product
        @SuppressWarnings("unchecked")
        IDao<Product> productDao = (IDao<Product>) context.getBean("productDaoImpl");

        // Création d'un nouveau produit
        Product product = new Product();
        product.setName("Produit 1");
        product.setPrice(100.0);

        // Sauvegarde du produit en base
        productDao.create(product);

        System.out.println("Produit sauvegardé : " + product.getName());

        // Optionnel : lecture de tous les produits
        System.out.println("Liste des produits en base :");
        for (Product p : productDao.findAll()) {
            System.out.println(p);
        }
    }
}
