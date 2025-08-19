package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RichArrowSettingsStruct {

    @SerializedName("bottom_margin")
    public Integer bottomMargin;

    @SerializedName("height")
    public Integer height;

    @SerializedName("top_margin")
    public Integer topMargin;

    @SerializedName("width")
    public Integer width;

    public final RichArrowSettingsStruct copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new RichArrowSettingsStruct(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RichArrowSettingsStruct)) {
            return false;
        }
        RichArrowSettingsStruct richArrowSettingsStruct = (RichArrowSettingsStruct) obj;
        return Intrinsics.areEqual(this.width, richArrowSettingsStruct.width) && Intrinsics.areEqual(this.height, richArrowSettingsStruct.height) && Intrinsics.areEqual(this.topMargin, richArrowSettingsStruct.topMargin) && Intrinsics.areEqual(this.bottomMargin, richArrowSettingsStruct.bottomMargin);
    }

    public int hashCode() {
        Integer num = this.width;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.topMargin;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottomMargin;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichArrowSettingsStruct(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", topMargin=");
        sb.append(this.topMargin);
        sb.append(", bottomMargin=");
        sb.append(this.bottomMargin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public RichArrowSettingsStruct() {
        this(null, null, null, null);
    }

    public final void setBottomMargin(Integer num) {
        this.bottomMargin = num;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setTopMargin(Integer num) {
        this.topMargin = num;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public RichArrowSettingsStruct(Integer num, Integer num2, Integer num3, Integer num4) {
        this.width = num;
        this.height = num2;
        this.topMargin = num3;
        this.bottomMargin = num4;
    }
}
