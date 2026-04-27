package com.re.bai04.model;

public class Food {

    private Long id;
    private String name;
    private String category;
    private double price;

    private String originalImageName;
    private String savedImageName;
    private String physicalPath;

    public Food() {
    }

    public Food(Long id, String name, String category, double price,
                String originalImageName, String savedImageName, String physicalPath) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.originalImageName = originalImageName;
        this.savedImageName = savedImageName;
        this.physicalPath = physicalPath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getOriginalImageName() {
        return originalImageName;
    }

    public void setOriginalImageName(String originalImageName) {
        this.originalImageName = originalImageName;
    }

    public String getSavedImageName() {
        return savedImageName;
    }

    public void setSavedImageName(String savedImageName) {
        this.savedImageName = savedImageName;
    }

    public String getPhysicalPath() {
        return physicalPath;
    }

    public void setPhysicalPath(String physicalPath) {
        this.physicalPath = physicalPath;
    }

    @Override
    public String toString() {
        return "Food{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", originalImageName='" + originalImageName + '\'' +
                ", savedImageName='" + savedImageName + '\'' +
                ", physicalPath='" + physicalPath + '\'' +
                '}';
    }
}
