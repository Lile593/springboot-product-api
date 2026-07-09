# Spring Boot 商品管理 API

基于 Spring Boot + MyBatis + MySQL + Redis 的商品管理后端接口，支持商品增删改查与 Redis 缓存加速。

## 技术栈

| 层级 | 技术 |
|------|------|
| 框架 | Spring Boot 3.5 |
| 持久化 | MyBatis 3.0 + MySQL 9.7 |
| 缓存 | Redis + Spring Data Redis |
| 数据校验 | Hibernate Validator（@Valid + @NotBlank/@NotNull/@Positive） |
| 接口测试 | Apifox |
| 构建工具 | Maven |
| 版本管理 | Git |

## 功能

- 商品增删改查（GET / POST / DELETE / PUT）
- 请求参数校验（商品名不能为空、价格必须大于 0）
- MyBatis 注解方式操作 MySQL，数据持久化存储
- Redis 缓存热点商品数据，读性能大幅提升
- RESTful 风格接口，返回 JSON 数据

## 项目结构

```
src/main/java/com/lile/demo/
├── Product.java                 # 商品实体类
├── ProductMapper.java           # MyBatis 数据访问层
├── ProductController.java      # RESTful 接口控制层
├── RedisConfig.java            # Redis 序列化配置
└── DemoApplication.java        # Spring Boot 启动入口

src/main/resources/
├── application.properties      # 数据库、Redis、MyBatis 配置
```

## 本地运行

1. 确保本地已安装 JDK 21+、MySQL、Redis
2. 在 MySQL 中创建数据库并建表：

```sql
CREATE DATABASE IF NOT EXISTS my_study;
USE my_study;
CREATE TABLE IF NOT EXISTS product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL
);
```

3. 修改 `application.properties` 中的数据库密码
4. 启动项目，访问 `http://localhost:8080/product/1`

## 接口列表

| 方法 | URL | 说明 |
|------|-----|------|
| GET | /product/{id} | 查询单个商品（优先走 Redis 缓存） |
| GET | /product | 查询全部商品 |
| POST | /product | 新增商品 |
| PUT | /product/{id} | 修改商品 |
| DELETE | /product/{id} | 删除商品 |
