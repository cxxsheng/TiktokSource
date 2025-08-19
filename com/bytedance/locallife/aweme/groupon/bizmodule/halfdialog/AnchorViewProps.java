package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AnchorViewProps {

    @SerializedName("bottom")
    public final Integer bottom;

    @SerializedName("left")
    public final Integer left;

    @SerializedName("right")
    public final Integer right;

    @SerializedName("top")
    public final Integer top;

    public final AnchorViewProps copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new AnchorViewProps(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorViewProps)) {
            return false;
        }
        AnchorViewProps anchorViewProps = (AnchorViewProps) obj;
        return Intrinsics.areEqual(this.left, anchorViewProps.left) && Intrinsics.areEqual(this.top, anchorViewProps.top) && Intrinsics.areEqual(this.right, anchorViewProps.right) && Intrinsics.areEqual(this.bottom, anchorViewProps.bottom);
    }

    public int hashCode() {
        Integer num = this.left;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.top;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.right;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottom;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorViewProps(left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottom() {
        return this.bottom;
    }

    public final Integer getLeft() {
        return this.left;
    }

    public final Integer getRight() {
        return this.right;
    }

    public final Integer getTop() {
        return this.top;
    }

    public AnchorViewProps() {
        this(null, null, null, null);
    }

    public AnchorViewProps(Integer num, Integer num2, Integer num3, Integer num4) {
        this.left = num;
        this.top = num2;
        this.right = num3;
        this.bottom = num4;
    }
}
