---
title: yanfayun-screen
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
code_clipboard: true
highlight_theme: darkula
headingLevel: 2
generator: "@tarslib/widdershins v4.0.30"

---

# yanfayun-screen

Base URLs:

# Authentication

# Default

## GET 展示人员情况模块

GET /personnelStatus

> 返回示例

> 200 Response

```json
{
  "msg": "人员情况统计",
  "code": 200,
  "data": {
    "newPeople": 1,
    "gwStats": [
      {
        "gw": "AI工程师",
        "rs": 19,
        "percent": 8.2
      },
      {
        "gw": "UI设计",
        "rs": 8,
        "percent": 3.4
      },
      {
        "gw": "产品经理",
        "rs": 40,
        "percent": 17.2
      },
      {
        "gw": "前端开发",
        "rs": 42,
        "percent": 18.1
      },
      {
        "gw": "后端开发",
        "rs": 67,
        "percent": 28.9
      },
      {
        "gw": "大数据开发",
        "rs": 25,
        "percent": 10.8
      },
      {
        "gw": "总监",
        "rs": 2,
        "percent": 0.9
      },
      {
        "gw": "测试工程师",
        "rs": 12,
        "percent": 5.2
      },
      {
        "gw": "运维工程师",
        "rs": 4,
        "percent": 1.7
      },
      {
        "gw": "需求分析",
        "rs": 4,
        "percent": 1.7
      },
      {
        "gw": "项目经理",
        "rs": 9,
        "percent": 3.9
      }
    ],
    "totalPeople": 232,
    "monthMss": 4524,
    "avgMonthMss": 19.5
  }
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

状态码 **200**

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|» msg|string|true|none||none|
|» code|integer|true|none||none|
|» data|object|true|none||none|
|»» newPeople|integer|true|none||none|
|»» gwStats|[object]|true|none||none|
|»»» gw|string|true|none||none|
|»»» rs|integer|true|none||none|
|»»» percent|number|true|none||none|
|»» totalPeople|integer|true|none||none|
|»» monthMss|integer|true|none||none|
|»» avgMonthMss|number|true|none||none|

## GET 展示项目成果模块

GET /achievement/summary

> 返回示例

> 200 Response

```json
{
  "msg": "返回成果统计结果",
  "code": 200,
  "data": {
    "groupDone": 1,
    "groupRate": "16.67%",
    "microTarget": 22,
    "microRate": "36.36%",
    "microDone": 8
  }
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

状态码 **200**

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|» msg|string|true|none||none|
|» code|integer|true|none||none|
|» data|object|true|none||none|
|»» groupDone|integer|true|none||none|
|»» groupRate|string|true|none||none|
|»» microTarget|integer|true|none||none|
|»» microRate|string|true|none||none|
|»» microDone|integer|true|none||none|

## GET 展示项目进度模块

GET /projectPerformance

获取项目进度

> 返回示例

> 200 Response

```json
{
  "msg": "项目进度绩效指标",
  "code": 200,
  "data": {
    "devProgressRatio": 58.9423,
    "costProgressPercent": 138.81899473441365,
    "scheduleVariancePercent": -8.575296201038448,
    "costVariancePercent": 27.9637486272549,
    "devProgressRatioStr": "58.94%",
    "costProgressPercentStr": "138.82%",
    "scheduleVariancePercentStr": "-8.58%",
    "costVariancePercentStr": "27.96%"
  }
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

状态码 **200**

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|» msg|string|true|none||none|
|» code|integer|true|none||none|
|» data|object|true|none||none|
|»» devProgressRatio|number|true|none||none|
|»» costProgressPercent|number|true|none||none|
|»» scheduleVariancePercent|number|true|none||none|
|»» costVariancePercent|number|true|none||none|
|»» devProgressRatioStr|string|true|none||none|
|»» costProgressPercentStr|string|true|none||none|
|»» scheduleVariancePercentStr|string|true|none||none|
|»» costVariancePercentStr|string|true|none||none|

## GET 展示项目概况模块

GET /projectOverview

> 返回示例

> 200 Response

```json
{
  "msg": "项目概况统计",
  "code": 200,
  "data": {
    "totalProjects": 52,
    "statusStats": {
      "进行中": 52
    },
    "categoryStats": {
      "产品": 39,
      "委托开发": 4,
      "项目": 9
    },
    "newProjects": 0
  }
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

状态码 **200**

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|» msg|string|true|none||none|
|» code|integer|true|none||none|
|» data|object|true|none||none|
|»» totalProjects|integer|true|none||none|
|»» statusStats|object|true|none||none|
|»»» 进行中|integer|true|none||none|
|»» categoryStats|object|true|none||none|
|»»» 产品|integer|true|none||none|
|»»» 委托开发|integer|true|none||none|
|»»» 项目|integer|true|none||none|
|»» newProjects|integer|true|none||none|

## GET 展示项目成本模块

GET /stats

> 返回示例

> 200 Response

```json
{
  "msg": "统计成功",
  "code": 200,
  "data": {
    "项目立项总金额": 26413100,
    "2025年6月立项总金额": 2494000,
    "项目类别-产品个数": 39,
    "项目类别-项目个数": 9,
    "项目类别-委托开发个数": 4,
    "预估使用成本总和": "11288852.97",
    "2025年6月预估使用成本": 585391.63
  }
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

状态码 **200**

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|» msg|string|true|none||none|
|» code|integer|true|none||none|
|» data|object|true|none||none|
|»» 项目立项总金额|integer|true|none||none|
|»» 2025年6月立项总金额|integer|true|none||none|
|»» 项目类别-产品个数|integer|true|none||none|
|»» 项目类别-项目个数|integer|true|none||none|
|»» 项目类别-委托开发个数|integer|true|none||none|
|»» 预估使用成本总和|string|true|none||none|
|»» 2025年6月预估使用成本|number|true|none||none|

# 数据模型

