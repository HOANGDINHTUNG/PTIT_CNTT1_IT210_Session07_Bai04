package com.re.bai04.configuration;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    private static final String UPLOAD_TEMP_DIR = "C:/RikkeiFood_Temp/";

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{AppConfiguration.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        long maxFileSize = 2 * 1024 * 1024;      // 2MB
        long maxRequestSize = 2 * 1024 * 1024;   // 2MB
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfigElement =
                new MultipartConfigElement(
                        UPLOAD_TEMP_DIR,
                        maxFileSize,
                        maxRequestSize,
                        fileSizeThreshold
                );

        registration.setMultipartConfig(multipartConfigElement);
    }
}