/*
 * FieldConfig.java
 * Copyright 2026 Rob Spoor
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.github.robtimus.obfuscation.commons.lang3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import com.github.robtimus.obfuscation.Obfuscator;
import com.github.robtimus.obfuscation.support.CaseSensitivity;

record FieldConfig(
        Obfuscator obfuscator,
        boolean obfuscateSummaries
) {
    FieldConfig {
        Objects.requireNonNull(obfuscator);
    }

    static final class Lookup {

        private final Map<String, FieldConfig> caseSensitiveFields;
        private final Map<String, FieldConfig> caseInsensitiveFields;

        private Lookup(Builder builder) {
            caseSensitiveFields = copy(builder.caseSensitiveFields, new HashMap<>());
            caseInsensitiveFields = copy(builder.caseInsensitiveFields, new TreeMap<>(String.CASE_INSENSITIVE_ORDER));
        }

        private static <K> Map<K, FieldConfig> copy(Map<K, FieldConfig> map,
                                                    Map<K, FieldConfig> target) {

            target.putAll(map);
            return Collections.unmodifiableMap(target);
        }

        FieldConfig find(String field) {
            FieldConfig config = find(caseSensitiveFields, field);
            if (config != null) {
                return config;
            }
            return find(caseInsensitiveFields, field);
        }

        private FieldConfig find(Map<String, FieldConfig> fields, String field) {
            return fields.get(field);
        }

        static Builder builder() {
            return new Builder();
        }

        static final class Builder {

            private final Map<String, FieldConfig> caseSensitiveFields;
            private final Map<String, FieldConfig> caseInsensitiveFields;

            private Builder() {
                caseSensitiveFields = new HashMap<>();
                caseInsensitiveFields = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            }

            Builder add(String field, CaseSensitivity caseSensitivity, FieldConfig config) {
                Map<String, FieldConfig> fields = switch (caseSensitivity) {
                    case CASE_SENSITIVE -> caseSensitiveFields;
                    case CASE_INSENSITIVE -> caseInsensitiveFields;
                };
                fields.merge(field, config, (a, b) -> {
                    throw new IllegalArgumentException(Messages.ObfuscatingToStringStyle.duplicateField(caseSensitivity, field));
                });
                return this;
            }

            Lookup build() {
                return new Lookup(this);
            }
        }
    }
}
