package vn.iotstar.Controller.admin;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jakarta.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import vn.iotstar.Entity.CategoryEntity;
import vn.iotstar.Entity.ProductEntity;
import vn.iotstar.Model.ProductModel;
import vn.iotstar.Service.ICategoryService;
import vn.iotstar.Service.IProductService;

@Controller
@RequestMapping("admin/products")
public class ProductController {

    @Autowired
    IProductService productService;

    @Autowired
    ICategoryService categoryService;

    // Nạp danh sách Category cho dropdown ở view
    @ModelAttribute("categories")
    public List<CategoryEntity> categories() {
        return categoryService.findAll();
    }

    @GetMapping("add")
    public String add(ModelMap model) {
        ProductModel productModel = new ProductModel();
        productModel.setIsEdit(false);
        model.addAttribute("product", productModel);
        return "admin/products/addOrEdit";
    }

    @PostMapping("saveOrUpdate")
    public ModelAndView saveOrUpdate(ModelMap model,
                                     @Valid @ModelAttribute("product") ProductModel productModel,
                                     BindingResult result) {
        if (result.hasErrors()) {
            return new ModelAndView("admin/products/addOrEdit");
        }

        ProductEntity entity = new ProductEntity();
        BeanUtils.copyProperties(productModel, entity, "category"); // tránh đè category

        // map categoryId -> CategoryEntity
        if (productModel.getCategoryId() != null) {
            Optional<CategoryEntity> cateOpt = categoryService.findById(productModel.getCategoryId());
            cateOpt.ifPresent(entity::setCategory);
        }

        productService.save(entity);

        String message = Boolean.TRUE.equals(productModel.getIsEdit())
                ? "Product is Edited!"
                : "Product is Saved!";
        model.addAttribute("message", message);

        return new ModelAndView("forward:/admin/products/searchpaginated", model);
    }

    @RequestMapping("")
    public String list(ModelMap model) {
        List<ProductEntity> list = productService.findAll();
        model.addAttribute("products", list);
        return "admin/products/list";
    }

    @GetMapping("edit/{productId}")
    public ModelAndView edit(ModelMap model, @PathVariable("productId") Long productId) {
        Optional<ProductEntity> opt = productService.findById(productId);
        ProductModel productModel = new ProductModel();

        if (opt.isPresent()) {
            ProductEntity entity = opt.get();
            BeanUtils.copyProperties(entity, productModel);
            if (entity.getCategory() != null) {
                productModel.setCategoryId(entity.getCategory().getCategoryId());
            }
            productModel.setIsEdit(true);
            model.addAttribute("product", productModel);
            return new ModelAndView("admin/products/addOrEdit", model);
        }

        model.addAttribute("message", "Product is not existed!");
        return new ModelAndView("forward:/admin/products", model);
    }

    @GetMapping("delete/{productId}")
    public ModelAndView delete(ModelMap model, @PathVariable("productId") Long productId) {
        productService.deleteById(productId);
        model.addAttribute("message", "Product is deleted!");
        return new ModelAndView("forward:/admin/products/searchpaginated", model);
    }

    @GetMapping("search")
    public String search(ModelMap model,
                         @RequestParam(name = "name", required = false) String name) {
        List<ProductEntity> list;
        if (StringUtils.hasText(name)) {
            list = productService.findByNameContaining(name);
        } else {
            list = productService.findAll();
        }
        model.addAttribute("products", list);
        return "admin/products/search";
    }

    @RequestMapping("searchpaginated")
    public String searchPaginated(ModelMap model,
                                  @RequestParam(name = "name", required = false) String name,
                                  @RequestParam("page") Optional<Integer> page,
                                  @RequestParam("size") Optional<Integer> size) {

        int currentPage = page.orElse(1);
        int pageSize = size.orElse(3);

        Pageable pageable = PageRequest.of(currentPage - 1, pageSize, Sort.by("name"));
        Page<ProductEntity> resultPage;

        if (StringUtils.hasText(name)) {
            resultPage = productService.findByNameContaining(name, pageable);
            model.addAttribute("name", name);
        } else {
            resultPage = productService.findAll(pageable);
        }

        int totalPages = resultPage.getTotalPages();
        if (totalPages > 0) {
            int start = Math.max(1, currentPage - 2);
            int end = Math.min(currentPage + 2, totalPages);

            if (totalPages > 5) {
                if (end == totalPages) start = end - 4;
                else if (start == 1) end = start + 4;
            }

            List<Integer> pageNumbers = IntStream.rangeClosed(start, end)
                    .boxed()
                    .collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }

        model.addAttribute("productPage", resultPage);
        return "admin/products/searchpaginated";
    }
}
