# Scala3 元组示例

## 简介

展示 Scala 3 中元组（Tuple）的基本用法，包括创建、访问、解构等操作。

## 基本原理

元组是一种可以存储多个不同类型值的数据结构。元组中的每个元素可以是不同的类型，这与数组和列表不同。

## 启动和使用

### 环境要求
- Scala 3.x
- scala-cli 或 scala

### 安装和运行
```bash
scala-cli run .
# 或
scala main.scala
```

## 教程

### 什么是元组？

元组是一个可以包含多个不同类型值的容器。与列表不同，元组可以存储不同类型的元素。与 Case Class 相比，元组更轻量，适合临时组合少量数据。

### 创建元组

在 Scala 3 中，使用圆括号创建元组：
```scala
val person = ("Alice", 30, "Beijing")
```

元组可以是任意多个元素：Tuple1 到 Tuple22。

### 访问元组元素

两种方式访问元素：
1. 使用索引：`person(0)`（从 0 开始）
2. 使用 `_N` 语法：`person._1`

### 元组解构

元组最强大的特性是可以解构：
```scala
val (name, age, city) = person
```

这会提取元组中的每个元素到独立变量。

### 元组作为返回值

函数可以轻松返回多个值：
```scala
def divide(a: Int, b: Int): (Int, Int) =
  (a / b, a % b)
```

## 关键代码详解

```scala
val person = ("Alice", 30, "Beijing")
```
创建一个包含三个元素的元组，类型为 (String, Int, String)。

```scala
val (name, age, city) = person
```
将元组解构为三个独立变量，这是函数式编程的常用模式。
