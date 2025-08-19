package com.minigame.merge.miniapp.mix.loading.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class IconConfig {
    public final IconStyle style;
    public final boolean visible;

    public final IconConfig copy(IconStyle iconStyle, boolean z) {
        return new IconConfig(iconStyle, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconConfig)) {
            return false;
        }
        IconConfig iconConfig = (IconConfig) obj;
        return Intrinsics.areEqual(this.style, iconConfig.style) && this.visible == iconConfig.visible;
    }

    public int hashCode() {
        IconStyle iconStyle = this.style;
        return ((iconStyle == null ? 0 : iconStyle.hashCode()) * 31) + (this.visible ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconConfig(style=");
        sb.append(this.style);
        sb.append(", visible=");
        sb.append(this.visible);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IconStyle getStyle() {
        return this.style;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public IconConfig(IconStyle iconStyle, boolean z) {
        this.style = iconStyle;
        this.visible = z;
    }
}
