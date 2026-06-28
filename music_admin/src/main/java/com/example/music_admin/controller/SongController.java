package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.entity.Song;
import com.example.music_admin.entity.SongList;
import com.example.music_admin.service.ISingerService;
import com.example.music_admin.service.ISongListService;
import com.example.music_admin.service.ISongService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.xml.crypto.Data;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 歌曲 前端控制器
 * </p>
 *
 * @author jerry
 * @since 2025-11-15
 */
@RestController
@RequestMapping("/song")
public class SongController {
    @Autowired //自动注入
    ISongService songService;
    @Autowired //自动注入
    ISingerService singerService;
    @Autowired //自动注入
    ISongListService songListService;

    ObjectMapper jsonTool = new ObjectMapper();

    @RequestMapping(value = "/likeTitle/detail", method = RequestMethod.GET)
    public String likeTitleDetail(String title) throws JsonProcessingException {
        //hashmap
        HashMap result = new HashMap();
        //
        QueryWrapper<SongList> wrapper = new QueryWrapper<>();
        wrapper.like("title", title);
        // 条件查询-title进行歌单模糊查询
        List<SongList> list = songListService.list(wrapper);
        //存放集合数据
        result.put("list", list);
        //返回json格式
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping(value = "/singerName/detail", method = RequestMethod.GET)
    public String singerNameDetail(String name) throws JsonProcessingException {
        //hashmap
        HashMap result = new HashMap();
        //查询条件like[模糊查询]
        QueryWrapper<Song> wrapper = new QueryWrapper<>();
        wrapper.like("name", name);
        //返回中间表的数据集合
        List<Song> list = songService.list(wrapper);
        //存放集合数据
        result.put("list", list);
        //返回json格式
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/singer/detail")
    public String singerDetail(Integer singerId) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //
        QueryWrapper<Song> wrapper = new QueryWrapper<>();
        wrapper.eq("singer_id", singerId);
        //调用了业务层的查询
        List<Song> list = songService.list(wrapper);
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/detail")
    public String detail(Integer id) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的查询
        Song song = songService.getById(id);
        // key - value
        result.put("song", song);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/update")
    public String update(@RequestBody Song song) throws JsonProcessingException {
        //map集合【键值对】
        HashMap<String, Object> result = new HashMap();

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date_time = simpleDateFormat.format(new Date());
        if (song.getId() != null && song.getId() != 0) {
            song.setUpdateTime(date_time);
        }else{
            song.setCreateTime(date_time);
            song.setUpdateTime(date_time);
        }
        //调用了业务层的update方法
        boolean success = songService.saveOrUpdate(song);
        // key - value
        result.put("success", success);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }


    @RequestMapping("/list")
    public String list(@RequestParam(required = false, defaultValue = "") String name,
                       @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                       @RequestParam(required = false, defaultValue = "4") Integer size
    ) throws JsonProcessingException {
        //map集合【键值对】
        HashMap<String, Object> result = new HashMap<>();
        //构建查询条件
        QueryWrapper<Song> queryWrapper = new QueryWrapper<>();
        //条件：username的like模糊查询
        queryWrapper.like(name != null && !name.equals(""), "name", name);

        IPage<Song> page = new Page<>(pageNum,size);
        IPage<Song> songIPage = songService.page(page, queryWrapper);
        //调用了业务层的list方法查询列表
        List<Song> list = songIPage.getRecords();

        list.forEach(entity-> {
            Singer singer = singerService.getById(entity.getSingerId());

            if(singer!=null){
                entity.setSingerName(singer.getName());
            }

        });



        // key - value
        result.put("list", list);
        result.put("total", songIPage.getTotal());
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

}
