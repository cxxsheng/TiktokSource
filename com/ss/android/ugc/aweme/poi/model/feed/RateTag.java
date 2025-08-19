package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RateTag implements Serializable {

    @SerializedName("cell_mode")
    public final RateCommonTag cellMode;

    @SerializedName("cell_mode_item_spacing")
    public final Integer cellModeItemSpacing;

    @SerializedName("cell_mode_split_type")
    public final Integer cellModeSplitType;

    @SerializedName("pic_mode")
    public final RateCommonTag picMode;

    @SerializedName("pic_mode_item_spacing")
    public final Integer picModeItemSpacing;

    @SerializedName("pic_mode_split_type")
    public final Integer picModeSplitType;

    public final RateTag copy(RateCommonTag rateCommonTag, RateCommonTag rateCommonTag2, Integer num, Integer num2, Integer num3, Integer num4) {
        return new RateTag(rateCommonTag, rateCommonTag2, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateTag)) {
            return false;
        }
        RateTag rateTag = (RateTag) obj;
        return Intrinsics.areEqual(this.cellMode, rateTag.cellMode) && Intrinsics.areEqual(this.picMode, rateTag.picMode) && Intrinsics.areEqual(this.cellModeItemSpacing, rateTag.cellModeItemSpacing) && Intrinsics.areEqual(this.picModeItemSpacing, rateTag.picModeItemSpacing) && Intrinsics.areEqual(this.cellModeSplitType, rateTag.cellModeSplitType) && Intrinsics.areEqual(this.picModeSplitType, rateTag.picModeSplitType);
    }

    public int hashCode() {
        RateCommonTag rateCommonTag = this.cellMode;
        int iHashCode = (rateCommonTag == null ? 0 : rateCommonTag.hashCode()) * 31;
        RateCommonTag rateCommonTag2 = this.picMode;
        int iHashCode2 = (iHashCode + (rateCommonTag2 == null ? 0 : rateCommonTag2.hashCode())) * 31;
        Integer num = this.cellModeItemSpacing;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.picModeItemSpacing;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.cellModeSplitType;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.picModeSplitType;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateTag(cellMode=");
        sb.append(this.cellMode);
        sb.append(", picMode=");
        sb.append(this.picMode);
        sb.append(", cellModeItemSpacing=");
        sb.append(this.cellModeItemSpacing);
        sb.append(", picModeItemSpacing=");
        sb.append(this.picModeItemSpacing);
        sb.append(", cellModeSplitType=");
        sb.append(this.cellModeSplitType);
        sb.append(", picModeSplitType=");
        sb.append(this.picModeSplitType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RateCommonTag getCellMode() {
        return this.cellMode;
    }

    public final Integer getCellModeItemSpacing() {
        return this.cellModeItemSpacing;
    }

    public final Integer getCellModeSplitType() {
        return this.cellModeSplitType;
    }

    public final RateCommonTag getPicMode() {
        return this.picMode;
    }

    public final Integer getPicModeItemSpacing() {
        return this.picModeItemSpacing;
    }

    public final Integer getPicModeSplitType() {
        return this.picModeSplitType;
    }

    public RateTag() {
        this(null, null, null, null, null, null);
    }

    public RateTag(RateCommonTag rateCommonTag, RateCommonTag rateCommonTag2, Integer num, Integer num2, Integer num3, Integer num4) {
        this.cellMode = rateCommonTag;
        this.picMode = rateCommonTag2;
        this.cellModeItemSpacing = num;
        this.picModeItemSpacing = num2;
        this.cellModeSplitType = num3;
        this.picModeSplitType = num4;
    }
}
