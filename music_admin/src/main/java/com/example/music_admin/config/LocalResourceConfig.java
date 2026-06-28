package com.example.music_admin.config;

/**
 * @author 27551
 * @ClassName: LocalResourceConfig
 * @Description: T000(这里用一句话描述这个类的作用)
 * @date 2025- 11-16 17:14
 * @Version:
 */
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//本地文件的映射    虚拟url映射本地的文件路径
@Configuration
public class LocalResourceConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/avatorImages/**").addResourceLocations("file:D:\\Was\\JAVA\\SX\\music-server\\avatorImages\\");
        registry.addResourceHandler("/img/songPic/**").addResourceLocations("file:D:\\Was\\JAVA\\SX\\music-server\\img\\songPic\\");
        registry.addResourceHandler("/img/**").addResourceLocations("file:D:\\Was\\JAVA\\SX\\music-server\\img\\");
        registry.addResourceHandler("/song/**").addResourceLocations("file:D:\\Was\\JAVA\\SX\\music-server\\song\\");
        registry.addResourceHandler("/img/songListPic/**").addResourceLocations("file:D:\\Was\\JAVA\\SX\\music-server\\img\\songListPic\\");
    }
}
