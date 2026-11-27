# 设备管理系统（后端）

【一两句话：这是个什么系统，用来做什么。比如：用于登记和查看车间里的传感器设备，支持增删改查、分页和按条件筛选。】

## 技术栈

- Java 17、Spring Boot 3.4
- MyBatis、MySQL 8.0
- Maven、Git

## 功能

- 设备的新增、修改、删除、按编号查询
- 分页查询，支持按名称关键字搜索、按状态筛选
- 统一返回格式、全局异常处理、业务参数校验

## 快速开始

1. 环境：JDK 17、Maven 3.9、MySQL 8.0
2. 新建数据库：`CREATE DATABASE device_manager DEFAULT CHARACTER SET utf8mb4;`
3. 执行 `src/main/resources/sql/init.sql` 建表
4. 在 `src/main/resources` 下新建 `application-local.yaml`，填入自己的数据库密码：
   ```yaml
   spring:
     datasource:
       password: 你的密码
   ```
5. 运行 `DeviceManagerApplication`，服务监听 8080 端口
6. 接口测试用例见根目录的 `api.http`

## 接口列表

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | /devices?page=1&size=5&keyword=&status= | 分页查询，参数均可选 |
| GET | /devices/{id} | 按编号查询 |
| POST | /devices | 新增，请求体传 name、status、location |
| PUT | /devices/{id} | 修改 |
| DELETE | /devices/{id} | 删除 |

## 目录结构

- `controller` 接口层：接收请求
- `service` 业务层：校验和处理逻辑
- `mapper` 数据访问层：执行 SQL
- `entity` 实体类
- `common` 统一返回格式、分页结构
- `exception` 业务异常、全局异常处理

## 开发中解决的问题

【写两到三个。比如：查不到数据时返回空的成功响应，改为抛业务异常并由全局处理器统一返回；分页查询条件不固定，注解写不了，改用 XML 动态 SQL。】

## 后续计划

- 登录鉴权（JWT）
- 引入 Redis 缓存
- Vue 3 前端页面
- Docker 部署
