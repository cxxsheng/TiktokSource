package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TopRightBtnConfig {
    public final String content;
    public final boolean isShow;
    public final Type type;

    public final String getContent() {
        return this.content;
    }

    public final Type getType() {
        return this.type;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public TopRightBtnConfig() {
        this(false, Type.TEXT, "");
    }

    public TopRightBtnConfig(boolean z, Type type, String content) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.isShow = z;
        this.type = type;
        this.content = content;
    }
}
