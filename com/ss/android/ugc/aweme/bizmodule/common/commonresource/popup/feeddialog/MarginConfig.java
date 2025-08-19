package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MarginConfig {

    @SerializedName("bottom")
    public final Integer bottom;

    @SerializedName("horizontal_ratio")
    public final Float horizontalRatio;

    @SerializedName("left")
    public final Integer left;

    @SerializedName("right")
    public final Integer right;

    @SerializedName("top")
    public final Integer top;

    @SerializedName("vertical_ratio")
    public final Float verticalRatio;

    public final MarginConfig copy(Float f, Float f2, Integer num, Integer num2, Integer num3, Integer num4) {
        return new MarginConfig(f, f2, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarginConfig)) {
            return false;
        }
        MarginConfig marginConfig = (MarginConfig) obj;
        return Intrinsics.areEqual((Object) this.verticalRatio, (Object) marginConfig.verticalRatio) && Intrinsics.areEqual((Object) this.horizontalRatio, (Object) marginConfig.horizontalRatio) && Intrinsics.areEqual(this.left, marginConfig.left) && Intrinsics.areEqual(this.top, marginConfig.top) && Intrinsics.areEqual(this.right, marginConfig.right) && Intrinsics.areEqual(this.bottom, marginConfig.bottom);
    }

    public int hashCode() {
        Float f = this.verticalRatio;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.horizontalRatio;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.left;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.top;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.right;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottom;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarginConfig(verticalRatio=");
        sb.append(this.verticalRatio);
        sb.append(", horizontalRatio=");
        sb.append(this.horizontalRatio);
        sb.append(", left=");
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

    public final Float getHorizontalRatio() {
        return this.horizontalRatio;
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

    public final Float getVerticalRatio() {
        return this.verticalRatio;
    }

    public MarginConfig() {
        this(null, null, null, null, null, null);
    }

    public MarginConfig(Float f, Float f2, Integer num, Integer num2, Integer num3, Integer num4) {
        this.verticalRatio = f;
        this.horizontalRatio = f2;
        this.left = num;
        this.top = num2;
        this.right = num3;
        this.bottom = num4;
    }
}
