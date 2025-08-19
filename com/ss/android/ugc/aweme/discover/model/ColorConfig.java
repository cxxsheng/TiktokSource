package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ColorConfig implements Serializable {

    @SerializedName("dark")
    public final Color dark;

    @SerializedName("light")
    public final Color light;

    public final ColorConfig copy(Color color, Color color2) {
        return new ColorConfig(color, color2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorConfig)) {
            return false;
        }
        ColorConfig colorConfig = (ColorConfig) obj;
        return Intrinsics.areEqual(this.light, colorConfig.light) && Intrinsics.areEqual(this.dark, colorConfig.dark);
    }

    public int hashCode() {
        Color color = this.light;
        int iHashCode = (color == null ? 0 : color.hashCode()) * 31;
        Color color2 = this.dark;
        return iHashCode + (color2 != null ? color2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorConfig(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Color getDark() {
        return this.dark;
    }

    public final Color getLight() {
        return this.light;
    }

    public ColorConfig() {
        this(null, null);
    }

    public ColorConfig(Color color, Color color2) {
        this.light = color;
        this.dark = color2;
    }
}
