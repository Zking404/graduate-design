package com.zing.designbackend;

import org.apache.shardingsphere.spring.boot.ShardingSphereAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(exclude = {ShardingSphereAutoConfiguration.class}) // 不加载分库分表
@MapperScan("com.zing.designbackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableAsync
public class DesignBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DesignBackendApplication.class, args);
    }

}
