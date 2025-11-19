package com.levelup.backend.util;

import com.levelup.backend.entity.Producto;
import com.levelup.backend.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductoRepository repository) {
        return args -> {
            if (repository.count() == 0) { // Solo si está vacío
                crearProducto(repository, "Ajedrez Nación", "juegos", 29990,
                        "https://nacionajedrez.cl/cdn/shop/files/DSC016357_5000x.jpg?v=1702304297",
                        "Juego de ajedrez de alta calidad.");
                crearProducto(repository, "Mouse Logitech G203", "mouse", 15990,
                        "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcQwP2AEHOs4GsuUT50WrRrwru940WJqRerBIy-Iq0hHz7-Pd_iUFqwNq6w96u_1uYzj2NUFkTMLPWezkCdGy2pwG3Lb8hv9jbbv5DLb6Wg1Hm1rMxHsP7DoSg",
                        "Mouse gamer con iluminación RGB.");
                crearProducto(repository, "Silla Gamer Cougar", "sillas", 89990,
                        "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcTi5eNOilyfzNVmsxMqbdClMluvDVBzB3XpUTEyTlfTH-bIdmfMkwisrQpaAJk17UWc_tCfKU3WmLWD5grW9yPk4qm4BWKWgoLrvax_R4O_GTZyGlSP_p5KxQ",
                        "Silla ergonómica para gamers.");
                crearProducto(repository, "Polera personalizada", "poleras", 12990,
                        "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcRLvt4kNzmCE4zAmJJ13pilIVsF-MaTRVMgHYmXo5nQD-JP90IX_Ay7YHS-6cyngVMXPYv5iCNADjHql48LkGCHet4MdfrQL7VEY0u4b47ok7afIFGO5XiC",
                        null);
                crearProducto(repository, "PS5", "consolas", 500990,
                        "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcSn4yUVa6SfDCMN_XTpTBBWzGZLAdEGASk3Qag1OxZF_gP7uzZj-L-MM75Ir6kX0G-BsM8TbQ1vCPkgyAVm8ez177Z2vErrwj9oqnAT5X5pT8pbGJV49jWk",
                        null);
                crearProducto(repository, "Monitor Curvo", "computadores", 250000,
                        "https://placehold.co/120x120/222/FFF?text=Monitor", null);

                System.out.println("✅ Productos cargados en la base de datos exitosamente!");
            }
        };
    }

    private void crearProducto(ProductoRepository repo, String nombre, String cat, Integer precio, String img,
            String desc) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCategoria(cat);
        p.setPrecio(precio);
        p.setImagen(img);
        p.setDescripcion(desc);
        repo.save(p);
    }
}