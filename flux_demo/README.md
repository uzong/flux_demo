# Spring Boot Flux 流式接口 Demo

## 项目结构

```
flux-demo/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/example/fluxdemo/
│   │   │   ├── FluxDemoApplication.java          # 主启动类
│   │   │   ├── controller/
│   │   │   │   ├── StreamController.java         # 流式数据控制器
│   │   │   │   ├── ServerSentEventsController.java  # SSE控制器
│   │   │   │   └── FluxDemoController.java       # Flux演示控制器
│   │   │   └── service/
│   │   │       └── StreamService.java            # 流式数据服务
│   │   └── resources/
│   │       └── application.yml                   # 配置文件
│   └── test/
│       └── java/com/example/fluxdemo/
│           ├── FluxDemoApplicationTests.java
│           ├── controller/
│           │   ├── StreamControllerTest.java
│           │   ├── ServerSentEventsControllerTest.java
│           │   └── FluxDemoControllerTest.java
│           └── service/
│               └── StreamServiceTest.java
```

## API接口说明

### 1. 流式消息接口
- **路径**: `/stream/messages`
- **说明**: 每秒发送一条消息，共5条消息
- **返回**: Hello, World, Flux, Streaming, Demo

### 2. 流式数字接口
- **路径**: `/stream/numbers`
- **说明**: 每秒发送一个递增数字，从1到10
- **返回**: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10

### 3. 流式事件接口
- **路径**: `/stream/events`
- **说明**: 每2秒发送一个事件，包含当前时间戳，共5个事件

### 4. SSE通知接口
- **路径**: `/sse/notifications`
- **说明**: Server-Sent Events格式的通知消息

### 5. SSE倒计时接口
- **路径**: `/sse/countdown`
- **说明**: Server-Sent Events格式的倒计时

### 6. 基础Flux接口
- **路径**: `/flux/basic`
- **说明**: 基础的Flux流式数据

### 7. 范围Flux接口
- **路径**: `/flux/range`
- **说明**: 生成1-10的数字流

### 8. 间隔Flux接口
- **路径**: `/flux/interval`
- **说明**: 每秒生成一个递增的长整型数字

## 运行项目

```bash
# 编译项目
mvn clean install

# 运行项目
mvn spring-boot:run

# 或使用IDE运行 FluxDemoApplication.java
```

## 测试接口

### 使用curl测试
```bash
# 测试流式消息
curl -N http://localhost:8080/stream/messages

# 测试流式数字
curl -N http://localhost:8080/stream/numbers

# 测试流式事件
curl -N http://localhost:8080/stream/events
```

### 使用浏览器测试
打开浏览器访问:
- http://localhost:8080/stream/messages
- http://localhost:8080/stream/numbers
- http://localhost:8080/stream/events

### 使用JavaScript测试
```javascript
const eventSource = new EventSource('http://localhost:8080/stream/messages');

eventSource.onmessage = function(event) {
    console.log('Received:', event.data);
};

eventSource.onerror = function(error) {
    console.error('Error:', error);
    eventSource.close();
};
```

## 技术要点

1. **MediaType.TEXT_EVENT_STREAM**: 使用Server-Sent Events格式
2. **Flux**: Reactor的响应式流，支持背压
3. **delayElements**: 控制数据流的发送间隔
4. **take**: 限制流的长度
5. **interval**: 生成时间间隔流

## 依赖说明

- `spring-boot-starter-webflux`: Spring Boot WebFlux starter
- `reactor-test`: Reactor测试工具
- `junit-jupiter`: JUnit 5测试框架
