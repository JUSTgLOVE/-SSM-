package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Consumer;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.service.IConsumerService;
import com.example.music_admin.service.ISingerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 歌手 前端控制器
 * </p>
 *
 * @author jerry
 * @since 2025-11-15
 */
@RestController
@RequestMapping("/singer")
public class SingerController {

    @Autowired //自动注入
    ISingerService singerService;

    ObjectMapper jsonTool = new ObjectMapper();

    @RequestMapping("/sex/detail")
    public String detail(Integer sex) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //查询条件 sex
        QueryWrapper<Singer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sex", sex);
        //调用了业务层的查询
        List<Singer> listSongs = singerService.list(queryWrapper);
        // key - value
        result.put("list", listSongs);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/listAll")
    public String listAll() throws JsonProcessingException {
        //map集合【键值对】
        HashMap<String, Object> result = new HashMap<>();
        //构建查询条件
        //调用了业务层的list方法查询列表
        List<Singer> list = singerService.list();
        // key - value
        result.put("listAll", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }
    @RequestMapping("/list")
    public String list(@RequestParam(required = false, defaultValue = "") String name,
                       @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                       @RequestParam(required = false, defaultValue = "10") Integer size
    ) throws JsonProcessingException {
        //map集合【键值对】
        HashMap<String, Object> result = new HashMap<>();
        //构建查询条件
        QueryWrapper<Singer> queryWrapper = new QueryWrapper<>();
        //条件：username的like模糊查询
        queryWrapper.like(name != null && !name.equals(""), "name", name);

        IPage<Singer> page = new Page<>(pageNum,size);
        IPage<Singer> singerIPage = singerService.page(page, queryWrapper);
        //调用了业务层的list方法查询列表
        List<Singer> list = singerIPage.getRecords();
        // key - value
        result.put("list", list);
        result.put("total", singerIPage.getTotal());
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }
    //查询user的请求    http://localhost:8085/music/consumer/list



}
