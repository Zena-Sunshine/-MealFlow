package com.sky.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.sky.context.BaseContext;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component // 注入Spring容器
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入时的填充策略
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // 填充 createTime：当前时间
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        // 填充 updateTime：插入时和createTime一致
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());

        // 填充 createUser：从当前登录用户中获取ID（示例：假设从ThreadLocal中获取）
        Long currentUserId = BaseContext.getCurrentId(); // 自定义方法：获取当前登录用户ID
        this.strictInsertFill(metaObject, "createUser", Long.class, currentUserId);
        // 填充 updateUser：插入时和createUser一致
        this.strictInsertFill(metaObject, "updateUser", Long.class, currentUserId);
    }

    /**
     * 更新时的填充策略
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 填充 updateTime：更新时的当前时间
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        // 填充 updateUser：更新时的当前登录用户ID
        Long currentUserId = BaseContext.getCurrentId();
        this.strictUpdateFill(metaObject, "updateUser", Long.class, currentUserId);
    }



}