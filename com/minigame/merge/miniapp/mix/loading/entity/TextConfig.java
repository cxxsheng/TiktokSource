package com.minigame.merge.miniapp.mix.loading.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TextConfig {
    public final TextStyle style;

    public final TextConfig copy(TextStyle textStyle) {
        return new TextConfig(textStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TextConfig) && Intrinsics.areEqual(this.style, ((TextConfig) obj).style);
    }

    public int hashCode() {
        TextStyle textStyle = this.style;
        if (textStyle == null) {
            return 0;
        }
        return textStyle.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextConfig(style=");
        sb.append(this.style);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextStyle getStyle() {
        return this.style;
    }

    public TextConfig(TextStyle textStyle) {
        this.style = textStyle;
    }
}
