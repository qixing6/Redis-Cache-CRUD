# redis-crud-template
[![Version](https://img.shields.io/badge/version-1.0.0-brightgreen.svg)](https://github.com/qixing6/redis-crud-template)

基于 Redis 缓存优化的通用 CRUD 快速开发模板，已完成全流程跑通，可直接作为后端项目基础骨架复用，兼顾数据操作效率与代码复用性。

## 🎯 核心功能
| 功能模块                | 详细说明                                                                 |
|-------------------------|--------------------------------------------------------------------------|
| 通用 CRUD 底层封装      | 抽象通用 Mapper/Service 层，封装单表增删改查、分页、条件查询等基础操作，无需重复编码 |
| Redis 缓存分层优化      | 读操作优先命中 Redis 缓存，写操作自动同步更新/删除缓存，大幅降低数据库访问压力       |

## 🛠 核心技术栈
| 技术分类       | 核心组件                                                                 |
|----------------|--------------------------------------------------------------------------|
| 核心框架       | Spring Boot （快速开发）、Spring Context（依赖注入/切面）                 |
| 数据持久层     | MyBatis-Plus（通用 CRUD 封装）、MySQL（关系型数据库）                     |
| 缓存层         | Redis（高性能缓存）、Spring Cache（缓存注解）、Lettuce（Redis 客户端）    |

## 🚀 快速体验
1. 配置数据库、Redis 连接信息（application.properties）；
2. 继承 BaseMapper/BaseService 实现业务表操作；
3. 在 Service 方法上添加 @Cacheable/@CachePut/@CacheEvict 注解启用缓存；
4. 启动项目，通过 RESTful 接口测试 CRUD + 缓存功能。
