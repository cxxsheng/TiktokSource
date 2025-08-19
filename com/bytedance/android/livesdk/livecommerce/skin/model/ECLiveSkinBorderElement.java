package com.bytedance.android.livesdk.livecommerce.skin.model;

import X.C0OQ8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinBorderElement implements Serializable {
    public static final C0OQ8 Companion = new Object() { // from class: X.0OQ8
    };

    @SerializedName("border_width")
    public final float borderWidth;

    @SerializedName("color")
    public final List<String> color;

    public final ECLiveSkinBorderElement copy(List<String> list, float f) {
        return new ECLiveSkinBorderElement(list, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinBorderElement)) {
            return false;
        }
        ECLiveSkinBorderElement eCLiveSkinBorderElement = (ECLiveSkinBorderElement) obj;
        return Intrinsics.areEqual(this.color, eCLiveSkinBorderElement.color) && Float.compare(this.borderWidth, eCLiveSkinBorderElement.borderWidth) == 0;
    }

    public int hashCode() {
        List<String> list = this.color;
        return ((list == null ? 0 : list.hashCode()) * 31) + Float.floatToIntBits(this.borderWidth);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinBorderElement(color=");
        sb.append(this.color);
        sb.append(", borderWidth=");
        sb.append(this.borderWidth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getBorderWidth() {
        return this.borderWidth;
    }

    public final List<String> getColor() {
        return this.color;
    }

    public ECLiveSkinBorderElement() {
        this(null, 0.3f);
    }

    public ECLiveSkinBorderElement(List<String> list, float f) {
        this.color = list;
        this.borderWidth = f;
    }
}
