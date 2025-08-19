package com.ss.android.ugc.aweme.discover.commodity.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedsIconText implements Serializable {

    @SerializedName("gradient_colors")
    public final List<String> gradientColors;

    @SerializedName("segments")
    public final List<SegmentsData> segmentsDataList;

    @SerializedName("show_style")
    public final int showStyle;

    @SerializedName("bg_argb")
    public final String tagBgColor;

    public final FeedsIconText copy(List<SegmentsData> list, String str, List<String> list2, int i) {
        return new FeedsIconText(list, str, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedsIconText)) {
            return false;
        }
        FeedsIconText feedsIconText = (FeedsIconText) obj;
        return Intrinsics.areEqual(this.segmentsDataList, feedsIconText.segmentsDataList) && Intrinsics.areEqual(this.tagBgColor, feedsIconText.tagBgColor) && Intrinsics.areEqual(this.gradientColors, feedsIconText.gradientColors) && this.showStyle == feedsIconText.showStyle;
    }

    public int hashCode() {
        List<SegmentsData> list = this.segmentsDataList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.tagBgColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.gradientColors;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.showStyle;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedsIconText(segmentsDataList=");
        sb.append(this.segmentsDataList);
        sb.append(", tagBgColor=");
        sb.append(this.tagBgColor);
        sb.append(", gradientColors=");
        sb.append(this.gradientColors);
        sb.append(", showStyle=");
        sb.append(this.showStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGradientColors() {
        return this.gradientColors;
    }

    public final List<SegmentsData> getSegmentsDataList() {
        return this.segmentsDataList;
    }

    public final int getShowStyle() {
        return this.showStyle;
    }

    public final String getTagBgColor() {
        return this.tagBgColor;
    }

    public FeedsIconText() {
        this(null, null, null, 0);
    }

    public FeedsIconText(List<SegmentsData> list, String str, List<String> list2, int i) {
        this.segmentsDataList = list;
        this.tagBgColor = str;
        this.gradientColors = list2;
        this.showStyle = i;
    }
}
