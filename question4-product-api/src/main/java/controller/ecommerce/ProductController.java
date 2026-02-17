package controller.ecommerce; // CHANGE TO YOUR BASE PACKAGE

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import model.ecommerce.Product;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    // In-memory database (required per assignment instructions)
    private static List<Product> products = new ArrayList<>();
    private static long nextId = 1;

    // Initialize with 10+ sample products (MEETS REQUIREMENT)
    static {
        products.add(new Product(nextId++, "Wireless Headphones", "Noise-cancelling Bluetooth headphones", 129.99, "Electronics", 45, "SoundMax"));
        products.add(new Product(nextId++, "Running Shoes", "Lightweight athletic shoes", 89.99, "Footwear", 32, "StrideFit"));
        products.add(new Product(nextId++, "Smart Watch", "Fitness tracker with heart rate monitor", 199.99, "Electronics", 28, "TechWear"));
        products.add(new Product(nextId++, "Yoga Mat", "Non-slip exercise mat", 24.99, "Fitness", 60, "ZenFlex"));
        products.add(new Product(nextId++, "Coffee Maker", "Programmable 12-cup brewer", 49.99, "Home Appliances", 18, "BrewMaster"));
        products.add(new Product(nextId++, "Desk Lamp", "LED adjustable brightness lamp", 34.99, "Home Office", 25, "BrightSpace"));
        products.add(new Product(nextId++, "Backpack", "Waterproof laptop backpack", 59.99, "Accessories", 40, "CarryAll"));
        products.add(new Product(nextId++, "Wireless Mouse", "Ergonomic Bluetooth mouse", 29.99, "Electronics", 55, "ClickPro"));
        products.add(new Product(nextId++, "Water Bottle", "Insulated stainless steel bottle", 19.99, "Fitness", 75, "HydraMax"));
        products.add(new Product(nextId++, "Notebook Set", "Set of 3 lined notebooks", 12.99, "Stationery", 100, "WriteWell"));
        products.add(new Product(nextId++, "Phone Case", "Shockproof protective case", 15.99, "Accessories", 85, "GuardTech"));
        products.add(new Product(nextId++, "Bluetooth Speaker", "Portable waterproof speaker", 79.99, "Electronics", 30, "SoundMax"));
    }

    // ===== CORE ENDPOINTS =====

    // GET /api/products (with optional pagination)
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit) {
        
        if (page != null && limit != null && page >= 0 && limit > 0) {
            int startIndex = page * limit;
            int endIndex = Math.min(startIndex + limit, products.size());
            if (startIndex > products.size()) {
                return ResponseEntity.ok(new ArrayList<>());
            }
            return ResponseEntity.ok(products.subList(startIndex, endIndex));
        }
        return ResponseEntity.ok(products);
    }

    // GET /api/products/{productId}
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/products/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> result = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // GET /api/products/brand/{brand}
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> result = products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // GET /api/products/search?keyword={keyword}
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        List<Product> result = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword) || 
                            p.getDescription().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // GET /api/products/price-range?min={min}&max={max}
    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam double min, 
            @RequestParam double max) {
        List<Product> result = products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // GET /api/products/in-stock
    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> result = products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // POST /api/products
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        product.setProductId(nextId++);
        products.add(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    // PUT /api/products/{productId}
    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long productId, 
            @RequestBody Product productDetails) {
        
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                Product updated = new Product(
                    productId,
                    productDetails.getName(),
                    productDetails.getDescription(),
                    productDetails.getPrice(),
                    productDetails.getCategory(),
                    productDetails.getStockQuantity(),
                    productDetails.getBrand()
                );
                products.set(i, updated);
                return ResponseEntity.ok(updated);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // PATCH /api/products/{productId}/stock?quantity={quantity}
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(
            @PathVariable Long productId, 
            @RequestParam int quantity) {
        
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/products/{productId}
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}