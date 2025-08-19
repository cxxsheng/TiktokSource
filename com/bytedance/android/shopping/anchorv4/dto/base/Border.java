package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Border implements Serializable {

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("border_type")
    public final int borderType;

    @SerializedName("border_width")
    public final int borderWidth;

    public final Border copy(String str, int i, int i2) {
        return new Border(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Border)) {
            return false;
        }
        Border border = (Border) obj;
        return Intrinsics.areEqual(this.borderColor, border.borderColor) && this.borderWidth == border.borderWidth && this.borderType == border.borderType;
    }

    public int hashCode() {
        String str = this.borderColor;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.borderWidth) * 31) + this.borderType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Border(borderColor=");
        sb.append(this.borderColor);
        sb.append(", borderWidth=");
        sb.append(this.borderWidth);
        sb.append(", borderType=");
        sb.append(this.borderType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final int getBorderType() {
        return this.borderType;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    public Border() {
        this(null, 0, 0);
    }

    public Border(String str, int i, int i2) {
        this.borderColor = str;
        this.borderWidth = i;
        this.borderType = i2;
    }
}
