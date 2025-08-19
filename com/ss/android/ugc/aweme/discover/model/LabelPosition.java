package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LabelPosition implements Serializable {

    @SerializedName("arch_position")
    public final String archPosition;

    @SerializedName("margin_bottom")
    public final int marginBottom;

    @SerializedName("margin_left")
    public final int marginLeft;

    @SerializedName("margin_right")
    public final int marginRight;

    @SerializedName("margin_top")
    public final int marginTop;

    public final LabelPosition copy(int i, int i2, int i3, int i4, String str) {
        return new LabelPosition(i, i2, i3, i4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelPosition)) {
            return false;
        }
        LabelPosition labelPosition = (LabelPosition) obj;
        return this.marginTop == labelPosition.marginTop && this.marginLeft == labelPosition.marginLeft && this.marginRight == labelPosition.marginRight && this.marginBottom == labelPosition.marginBottom && Intrinsics.areEqual(this.archPosition, labelPosition.archPosition);
    }

    public int hashCode() {
        int i = ((((((this.marginTop * 31) + this.marginLeft) * 31) + this.marginRight) * 31) + this.marginBottom) * 31;
        String str = this.archPosition;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelPosition(marginTop=");
        sb.append(this.marginTop);
        sb.append(", marginLeft=");
        sb.append(this.marginLeft);
        sb.append(", marginRight=");
        sb.append(this.marginRight);
        sb.append(", marginBottom=");
        sb.append(this.marginBottom);
        sb.append(", archPosition=");
        sb.append(this.archPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArchPosition() {
        return this.archPosition;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    public final int getMarginRight() {
        return this.marginRight;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public LabelPosition() {
        this(-1, -1, -1, -1, "");
    }

    public LabelPosition(int i, int i2, int i3, int i4, String str) {
        this.marginTop = i;
        this.marginLeft = i2;
        this.marginRight = i3;
        this.marginBottom = i4;
        this.archPosition = str;
    }
}
