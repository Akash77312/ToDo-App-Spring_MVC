package in.akash.controller;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.akash.binding.Product;
import in.akash.binding.User;
import in.akash.entity.ProductEntity;
import in.akash.repository.ProductRepository;
import jakarta.validation.Valid;

@Controller
public class ProductController {
	@Autowired
    private ProductRepository productRepo;
	
	
	
	@GetMapping("/add")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "addItem";
    }

	@PostMapping("/add")
    public String saveProduct(@Valid Product product, BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "addItem";
        }

        ProductEntity entity = new ProductEntity();
        BeanUtils.copyProperties(product, entity);

        productRepo.save(entity);

        model.addAttribute("msg", "Product saved successfully!");
        model.addAttribute("product", new Product()); // clear form krr ke New blank de dega
        return "addItem";
    }

    @GetMapping("/homepage")
    public String homepage(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "homepage";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Integer id, Model model) {
    	Optional<ProductEntity> byId = productRepo.findById(id);
		
    	ProductEntity existingProduct = byId.get();
        model.addAttribute("product", existingProduct);
        return "update-form"; 
    }

  
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable("id") Integer id, @ModelAttribute("product") ProductEntity updatedProduct) {

    	Optional<ProductEntity> byId = productRepo.findById(id);
    			
    	ProductEntity existingProduct = byId.get();		
        BeanUtils.copyProperties(updatedProduct, existingProduct, "pid");
        productRepo.save(existingProduct);

        return "redirect:/homepage";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) {
        productRepo.deleteById(id);
        return "redirect:/homepage";
    }

}
