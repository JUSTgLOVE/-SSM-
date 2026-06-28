package com.example.music_admin.service.impl;

import com.example.music_admin.entity.Comment;
import com.example.music_admin.mapper.CommentMapper;
import com.example.music_admin.service.ICommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 评论 服务实现类
 * </p>
 *
 * @author jerry
 * @since 2025-11-23
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {

}
