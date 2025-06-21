

# SQLREST 开源项目

## 一、工具介绍

### 1. 功能介绍
SQLREST 是一个开源项目，旨在提供一种简单而强大的方式来将 SQL 查询转化为 RESTful API。它支持多种数据库，允许用户通过配置 SQL 语句来创建 API，无需编写复杂的后端逻辑。项目具备以下核心功能：

- **SQL 配置化 API 创建**：通过配置 SQL 和参数即可生成 RESTful API。
- **缓存支持**：支持 Hazelcast 和 Redis 缓存，提升 API 访问性能。
- **身份认证**：提供基于 Token 的认证机制，保护 API 安全。
- **流控管理**：通过 Sentinel 支持流量控制，防止系统过载。
- **统一告警**：支持统一的告警配置和触发。
- **多数据库支持**：支持包括 MySQL、PostgreSQL、Oracle、SQL Server 筛选和配置。

### 2. 支持的数据库
SQLREST 支持多种数据库，涵盖主流关系型数据库和部分 NoSQL 数据库，包括：
- MySQL (5.x and 8.x)
- MariaDB
- PostgreSQL
- Oracle (12c)
- SQL Server (6.4, 7.2)
- DB2
- Hive
- Doris
- GBase
- Kingbase
- SQLite
- ClickHouse
- OceanBase
- OpenGauss
- Oscar
- Sybase
- TDengine

### 3. 模块结构功能
SQLREST 采用模块化设计，主要模块如下：

- **sqlrest-core**：核心模块，包含 API 执行、缓存、数据源、Token 认证等逻辑。
- **sqlrest-common**：通用类库，包含常量、工具类、数据结构等。
- **sqlrest-cache**：缓存相关模块，支持 Hazelcast 和 Redis。
- **sqlrest-manager**：提供管理后台，支持 API 配置、数据源管理、流控、防火墙配置等。
- **sqlrest-executor**：执行 SQL 的服务模块，处理 API 的请求和响应。
- **sqlrest-gateway**：网关模块，负责请求路由、防火墙控制。
- **sqlrest-manager-ui**：前端管理界面，提供可视化配置和监控。
- **sqlrest-dist**：打包与部署模块，包含启动脚本和配置文件。

### 4. 正在规划中的功能
- **增强 SQL 语法自动提示**：基于数据库元信息的智能提示。
- **支持更多缓存机制**：如 Ehcache、Caffeine。
- **增强流控策略**：支持更灵活的流量控制规则。
- **多租户支持**：支持多用户隔离和权限控制。
- **可视化拓扑管理**：通过 UI 实时查看节点拓扑和状态。

---

## 二、编译打包

### 1. 编译打包
SQLREST 项目采用 Maven 构建，可通过以下命令进行编译：
```bash
mvn clean package
```

### 2. 安装部署
#### 配置项说明
部署前需配置以下信息：

- **manager节点的host地址**：用于服务注册与发现。
- **manager的端口号**：默认为 `9088`。
- **executor的端口号**：SQL 执行服务端口。
- **gateway的端口号**：网关服务端口。
- **MySQL的host地址**：数据库服务地址。
- **MySQL的端口号**：数据库端口。
- **MySQL的库名**：数据库名称。
- **MySQL的账号**：数据库账号。
- **MySQL的密码**：数据库密码。
- **是否开启hazelcast缓存**：是否启用分布式缓存。
- **是否开启redis缓存**：启用 Redis 需配置以下信息：
  - Redis host
  - Redis port
  - Redis ssl
  - Redis database
  - Redis pool 配置

---

## 三、使用教程

### 1. 使用说明文档
项目提供详细的使用文档，包括：
- 数据源配置
- API 创建与调试
- Token 生成与管理
- 流控规则设置
- 防火墙配置
- 系统监控与统计

### 2. 部分系统截图
文档中包含以下截图：
- 数据源管理界面
- API 配置界面
- Token 管理界面
- 流控与防火墙配置
- 系统统计面板

---

## 四、贡献参与
我们欢迎社区的贡献，包括：
- 新增数据库驱动支持
- 优化缓存机制
- 改进前端 UI/UX
- 修复 bug 和性能优化
请参考 Gitee 上的 [贡献指南](https://gitee.com)。

---

## 五、项目推荐
SQLREST 可作为微服务架构下的数据访问中间件，适合以下场景：
- 快速将 SQL 转换为 API
- 企业级数据库访问统一接口
- API 访问控制与流控
- 适用于数据中台、BI 工具、低代码平台等

---

## 六、问题反馈
如在使用过程中遇到问题，请通过以下方式反馈：
- [Gitee Issues](https://gitee.com/issues)
- 邮件：sqlrest@gitee.com
- 社区论坛：[Gitee 社区](https://gitee.com/community)