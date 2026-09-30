/*
 * CustomBuilderToStringStyle.java
 * Copyright 2020 Rob Spoor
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

package com.github.robtimus.obfuscation.commons.lang3.extending;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import com.github.robtimus.obfuscation.Obfuscator;
import com.github.robtimus.obfuscation.commons.lang3.ObfuscatingToStringStyle;
import com.github.robtimus.obfuscation.commons.lang3.extending.CustomBuilderToStringStyle.Builder.Snapshot;

/*
 * A sub class of ObfuscatingToStringStyle that uses a custom builder. This builder will use an ObfuscatingToStringStyle.Builder Builder as delegate.
 */
final class CustomBuilderToStringStyle extends ObfuscatingToStringStyle {

    private static final long serialVersionUID = 1L;

    private CustomBuilderToStringStyle(Builder builder) {
        super(builder.delegate);
        setUseFieldNames(builder.useFieldNames);
        setUseClassName(builder.useClassName);
    }

    private CustomBuilderToStringStyle(Snapshot snapshot) {
        super(snapshot.delegate);
        setUseFieldNames(snapshot.useFieldNames);
        setUseClassName(snapshot.useClassName);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private final ObfuscatingToStringStyle.Builder delegate;

        // two fields copied from ToStringStyle
        private boolean useFieldNames;
        private boolean useClassName;

        private final FieldConfigurer fieldConfigurer;

        private Builder() {
            // the two factories will not be used, so provide bogus methods
            delegate = ObfuscatingToStringStyle.Builder.create(b -> null, s -> null);

            useFieldNames = true;
            useClassName = true;

            fieldConfigurer = new FieldConfigurer();
        }

        public Builder withField(String fieldName, Obfuscator obfuscator) {
            delegate.withField(fieldName, obfuscator);
            return this;
        }

        public Builder withField(String fieldName, Obfuscator obfuscator, Consumer<FieldConfigurer> configurer) {
            delegate.withField(fieldName, obfuscator, c -> {
                try {
                    fieldConfigurer.delegate = c;
                    configurer.accept(fieldConfigurer);
                } finally {
                    fieldConfigurer.delegate = null;
                }
            });
            return this;
        }

        public Builder caseSensitiveByDefault() {
            delegate.caseSensitiveByDefault();
            return this;
        }

        public Builder caseInsensitiveByDefault() {
            delegate.caseInsensitiveByDefault();
            return this;
        }

        public Builder includeSummariesByDefault() {
            delegate.includeSummariesByDefault();
            return this;
        }

        public Builder excludeSummariesByDefault() {
            delegate.excludeSummariesByDefault();
            return this;
        }

        public Builder useFieldNames(boolean useFieldNames) {
            this.useFieldNames = useFieldNames;
            return this;
        }

        public Builder useClassName(boolean useClassName) {
            this.useClassName = useClassName;
            return this;
        }

        public <R> R transform(Function<? super Builder, ? extends R> f) {
            return f.apply(this);
        }

        public Snapshot snapshot() {
            return new Snapshot(this);
        }

        public ObfuscatingToStringStyle build() {
            return new CustomBuilderToStringStyle(this);
        }

        public Supplier<ObfuscatingToStringStyle> supplier() {
            Snapshot snapshot = snapshot();
            return snapshot::build;
        }

        public static final class Snapshot {

            private final ObfuscatingToStringStyle.Builder.Snapshot delegate;

            private final boolean useFieldNames;
            private final boolean useClassName;

            private Snapshot(Builder builder) {
                delegate = builder.delegate.snapshot();
                useFieldNames = builder.useFieldNames;
                useClassName = builder.useClassName;
            }

            public ObfuscatingToStringStyle build() {
                return new CustomBuilderToStringStyle(this);
            }
        }
    }

    public static final class FieldConfigurer {

        private ObfuscatingToStringStyle.FieldConfigurer delegate;

        private FieldConfigurer() {
            super();
        }

        public FieldConfigurer caseSensitive() {
            delegate.caseSensitive();
            return this;
        }

        public FieldConfigurer caseInsensitive() {
            delegate.caseInsensitive();
            return this;
        }

        public FieldConfigurer includeSummaries() {
            delegate.includeSummaries();
            return this;
        }

        public FieldConfigurer excludeSummaries() {
            delegate.excludeSummaries();
            return this;
        }
    }
}
