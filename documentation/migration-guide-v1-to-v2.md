# Migrating from version 1.x to 2.0

## ObfuscatingToStringStyle.Builder

### ObfuscatingToStringStyle.Builder.Snapshot

Apart from multi-line recursive obfuscating styles, all provided `ObfuscatingToStringStyle` implementations are now immutable. As a result, the need for snapshots has become mostly unnecessary, and class `ObfuscatingToStringStyle.Builder.Ssnapshot` and all uses of it have been removed; this includes method `ObfuscatingToStringStyle.Builder.supplier`. You need to either use a built `ObfuscatingToStringStyle` or use the builder instead. For example:

```java
/*
Supplier<ObfuscatingToStringStyle> defaultStyleSupplier = ObfuscatingToStringStyle.defaultStyle()
        ...
        .supplier();
 */
ObfuscatingToStringStyle defaultStyle = ObfuscatingToStringStyle.defaultStyle()
        ...
        .build();
```

```java
/*
Supplier<ObfuscatingToStringStyle> multiLineRecursiveStyleSupplier = ObfuscatingToStringStyle.multiLineRecursiveStyle()
        ...
        .supplier();
 */
Supplier<ObfuscatingToStringStyle> multiLineRecursiveStyleSupplier = ObfuscatingToStringStyle.multiLineRecursiveStyle()
        ...
        ::build;
```

### create

The second parameter of `ObfuscatingToStringStyle.Builder.create` has been removed. If you called this method you need to remove the second argument. For example:

```java
/* old:
return Builder.create(MyToStringStyle::new, MyToStringStyle::new);
 */
return Builder.create(MyToStringStyle::new);
```

### withField

`ObfuscatingToStringStyle.Builder.withField` no longer returns a `FieldConfigurer`. Instead it is overloaded to take a `Consumer<FieldConfigurer>`. If you called any `FieldConfigurer` methods you need to provide a lambda instead. For example:

```java
/* old:
ObfuscatingToStringStyle.builder()
        .withField("foo", obfuscator)
                .includeSummariesByDefault()
 */
ObfuscatingToStringStyle.builder()
        .withField("foo", obfuscator, field -> field
                .includeSummariesByDefault())
```

#### Case sensitivity

`ObfuscatingToStringStyle.Builder.withField` no longer accepts a `CaseSensitivity` argument. You need to use new methods `caseSensitive()` and `caseInsensitive()` of class `FieldConfigurer` instead. For example:

```java
/* old:
ObfuscatingToStringStyle.builder()
        .withField("foo", obfuscator, CaseSensitivity.CASE_INSENSITIVE)
 */
ObfuscatingToStringStyle.builder()
        .withField("foo", obfuscator, FieldConfigurer::caseInsensitive)
```
