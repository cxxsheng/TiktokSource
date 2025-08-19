package com.minigame.merge.miniapp.mix.loading.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BarConfig {
    public final BarStyle style;

    public final BarConfig copy(BarStyle barStyle) {
        return new BarConfig(barStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BarConfig) && Intrinsics.areEqual(this.style, ((BarConfig) obj).style);
    }

    public int hashCode() {
        BarStyle barStyle = this.style;
        if (barStyle == null) {
            return 0;
        }
        return barStyle.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarConfig(style=");
        sb.append(this.style);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BarStyle getStyle() {
        return this.style;
    }

    public BarConfig(BarStyle barStyle) {
        this.style = barStyle;
    }
}
