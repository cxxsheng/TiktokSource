package com.squareup.wire;

import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;

/* loaded from: classes21.dex */
public class DefaultValueBuilder<M extends Message<M, B>, B extends Message.Builder<M, B>> {
    public final B builder;

    public M build() {
        return (M) this.builder.build();
    }

    public DefaultValueBuilder(B b) {
        this.builder = b;
    }

    public DefaultValueBuilder addDefaultSettingGroup(DefaultValueGroup<M, B> defaultValueGroup) {
        defaultValueGroup.addDefaultValues(this.builder);
        return this;
    }
}
