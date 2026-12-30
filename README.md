# obfuscation-commons-lang
[![Maven Central](https://img.shields.io/maven-central/v/com.github.robtimus/obfuscation-commons-lang)](https://search.maven.org/artifact/com.github.robtimus/obfuscation-commons-lang)
[![Build Status](https://github.com/robtimus/obfuscation-commons-lang/actions/workflows/build.yml/badge.svg)](https://github.com/robtimus/obfuscation-commons-lang/actions/workflows/build.yml)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=com.github.robtimus%3Aobfuscation-commons-lang&metric=alert_status)](https://sonarcloud.io/summary/overall?id=com.github.robtimus%3Aobfuscation-commons-lang)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=com.github.robtimus%3Aobfuscation-commons-lang&metric=coverage)](https://sonarcloud.io/summary/overall?id=com.github.robtimus%3Aobfuscation-commons-lang)

Provides extensions to [Apache Commons Lang](https://commons.apache.org/proper/commons-lang/) for obfuscating objects.

Currently it has one extension: an obfuscating [ToStringStyle](https://commons.apache.org/proper/commons-lang/javadocs/api-release/org/apache/commons/lang3/builder/ToStringStyle.html). This can obfuscate fields when used with [ToStringBuilder](https://commons.apache.org/proper/commons-lang/javadocs/api-release/org/apache/commons/lang3/builder/ToStringBuilder.html) or similar classes.

To create an obfuscating `ToStringStyle`, use one of the factory methods of class 
[ObfuscatingToStringStyle](https://robtimus.github.io/obfuscation-commons-lang/apidocs/com/github/robtimus/obfuscation/commons/lang3/ObfuscatingToStringStyle.html) to create a builder, add fields, and build the result. For instance, using the default style:

```java
ToStringStyle style = ObfuscatingToStringStyle.defaultStyle()
        .withField("password", Obfuscator.fixedLength(3))
        .build();
```

## Available styles

Most of the styles available in Apache Commons Lang 3 are available, including the recursive and multi-line recursive style. The only style that has been omitted is the [JSON toString style](https://commons.apache.org/proper/commons-lang/javadocs/api-release/org/apache/commons/lang3/builder/ToStringStyle.html#JSON_STYLE).

## Immutability

Most of the styles available in Apache Commons Lang 3 are immutable. Their obfuscating counterparts are also immutable. Only the multi-line recursive obfuscating style is not immutable or thread-safe.

## Serializability

Obfuscating `ToStringStyle` instances are not serializable, even though most `ToStringStyle` implementations are.

## Extending ObfuscatingToStringStyle

See [examples](https://github.com/robtimus/obfuscation-commons-lang/tree/master/src/examples/java/com/github/robtimus/obfuscation/commons/lang3/extending) for some examples. These include both an example that simply reuses [ObfuscatingToStringStyle.Builder](https://robtimus.github.io/obfuscation-commons-lang/apidocs/com/github/robtimus/obfuscation/commons/lang3/ObfuscatingToStringStyle.Builder.html), and one that provides a builder with more properties.
