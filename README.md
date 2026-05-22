````markdown
# User Management System

一个基于 Spring Boot + MySQL + JWT 的用户管理系统，实现了用户注册、登录、JWT 身份认证、密码加密、用户信息管理等功能。

是一个 Java 后端入门项目。

---

## 技术栈

- Java 17
- Spring Boot
- MySQL
- MyBatis-Plus
- JWT
- BCrypt
- Maven

---

## 功能

- 用户注册
- 用户登录
- 密码加密存储
- 查询用户列表
- 修改密码
- 删除用户
- JWT Token 生成与解析
- 根据 Token 获取当前登录用户信息
- 统一返回结果 Result


---

## 项目结构

```text
controller  接收请求
service     业务逻辑
mapper      数据库操作
entity      数据库实体
dto         接收前端参数
vo          返回前端数据
common      通用返回类
utils       工具类
````

---

## 接口列表

| 方法     | 路径                   | 说明       |
| ------ | -------------------- | -------- |
| POST   | /users/register      | 用户注册     |
| POST   | /users/login         | 用户登录     |
| GET    | /users               | 查询用户列表   |
| GET    | /users/me            | 获取当前登录用户 |
| PUT    | /users/{id}/password | 修改密码     |
| DELETE | /users/{id}          | 删除用户     |

---

## JWT 使用方式

登录成功后会返回 token：

```json
{
  "token": "xxxxx"
}
```

访问需要登录的接口时，需要在 Header 中携带：

```http
Authorization:  xxxxx
```

---

## 运行方式

### 1. 创建数据库

```sql
CREATE DATABASE user_system DEFAULT CHARACTER SET utf8mb4;
```

### 2. 创建 user 表

```sql
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 3. 修改 application.yml

配置自己的 MySQL 用户名和密码。

### 4. 启动项目

运行：

```text
UserSystemApplication.java
```

### 5. 使用 Postman 测试接口

可测试：

* 注册
* 登录
* JWT Token 验证
* 获取当前用户
* 修改密码
* 删除用户

---

## 项目特点

* 使用 BCrypt 对密码进行加密存储
* 使用 JWT 实现无状态登录认证
* 使用 DTO / VO 实现数据分层
* 使用统一 Result 返回结构
* 使用 MyBatis-Plus 简化数据库操作

---

## 作者

zhy

```
```
