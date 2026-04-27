package com.re.bai04.controller;

import com.re.bai04.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    private static final List<Food> foods = new ArrayList<>();

    private static long foodIdSequence = 1L;

    @ModelAttribute("categories")
    public List<String> loadCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @ModelAttribute("food") Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn hình ảnh cho món ăn.");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền phải lớn hơn hoặc bằng 0.");
            return "food-add";
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null || originalFileName.trim().isEmpty()) {
            model.addAttribute("error", "Tên file không hợp lệ.");
            return "food-add";
        }

        String lowerFileName = originalFileName.toLowerCase();

        boolean validExtension =
                lowerFileName.endsWith(".jpg")
                        || lowerFileName.endsWith(".jpeg")
                        || lowerFileName.endsWith(".png");

        if (!validExtension) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh có định dạng .jpg, .jpeg hoặc .png.");
            return "food-add";
        }

        try {
            File uploadFolder = new File(UPLOAD_DIR);

            if (!uploadFolder.exists()) {
                uploadFolder.mkdirs();
            }

            String savedFileName = generateUniqueFileName(originalFileName);

            File destinationFile = new File(uploadFolder, savedFileName);

            file.transferTo(destinationFile);

            food.setId(foodIdSequence++);
            food.setOriginalImageName(originalFileName);
            food.setSavedImageName(savedFileName);
            food.setPhysicalPath(destinationFile.getAbsolutePath());

            foods.add(food);

            System.out.println("===== THÊM MÓN ĂN THÀNH CÔNG =====");
            System.out.println("Món vừa thêm: " + food);
            System.out.println("Tên file gốc: " + originalFileName);
            System.out.println("Tên file sau khi lưu: " + savedFileName);
            System.out.println("Đường dẫn vật lý: " + destinationFile.getAbsolutePath());
            System.out.println("Tổng số món hiện tại: " + foods.size());
            System.out.println("==================================");

            redirectAttributes.addFlashAttribute("message", "Thêm món ăn thành công.");
            redirectAttributes.addAttribute("id", food.getId());

            return "redirect:/merchant/food/detail";

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Có lỗi xảy ra khi lưu file ảnh.");
            return "food-add";
        }
    }

    @GetMapping("/detail")
    public String showFoodDetail(
            @RequestParam("id") Long id,
            Model model
    ) {
        Food food = findFoodById(id);

        if (food == null) {
            model.addAttribute("error", "Không tìm thấy món ăn có ID: " + id);
            return "food-detail";
        }

        model.addAttribute("food", food);
        return "food-detail";
    }

    private Food findFoodById(Long id) {
        for (Food food : foods) {
            if (food.getId().equals(id)) {
                return food;
            }
        }

        return null;
    }

    private String generateUniqueFileName(String originalFileName) {
        String cleanFileName = originalFileName.replaceAll("\\s+", "_");

        String uuid = UUID.randomUUID().toString();

        return uuid + "_" + cleanFileName;
    }
}
