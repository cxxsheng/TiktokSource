package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PoiRankFeedStyle implements Serializable {

    @SerializedName("internal_flow_end_color")
    public final String internalFlowEndColor;

    @SerializedName("internal_flow_start_color")
    public final String internalFlowStartColor;

    @SerializedName("list_label_end_color")
    public final String listLabelEndColor;

    @SerializedName("list_label_start_color")
    public final String listLabelStartColor;

    public final PoiRankFeedStyle copy(String str, String str2, String str3, String str4) {
        return new PoiRankFeedStyle(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRankFeedStyle)) {
            return false;
        }
        PoiRankFeedStyle poiRankFeedStyle = (PoiRankFeedStyle) obj;
        return Intrinsics.areEqual(this.internalFlowStartColor, poiRankFeedStyle.internalFlowStartColor) && Intrinsics.areEqual(this.internalFlowEndColor, poiRankFeedStyle.internalFlowEndColor) && Intrinsics.areEqual(this.listLabelStartColor, poiRankFeedStyle.listLabelStartColor) && Intrinsics.areEqual(this.listLabelEndColor, poiRankFeedStyle.listLabelEndColor);
    }

    public int hashCode() {
        String str = this.internalFlowStartColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.internalFlowEndColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.listLabelStartColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.listLabelEndColor;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankFeedStyle(internalFlowStartColor=");
        sb.append(this.internalFlowStartColor);
        sb.append(", internalFlowEndColor=");
        sb.append(this.internalFlowEndColor);
        sb.append(", listLabelStartColor=");
        sb.append(this.listLabelStartColor);
        sb.append(", listLabelEndColor=");
        sb.append(this.listLabelEndColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getInternalFlowEndColor() {
        return this.internalFlowEndColor;
    }

    public final String getInternalFlowStartColor() {
        return this.internalFlowStartColor;
    }

    public final String getListLabelEndColor() {
        return this.listLabelEndColor;
    }

    public final String getListLabelStartColor() {
        return this.listLabelStartColor;
    }

    public PoiRankFeedStyle() {
        this(null, null, null, null);
    }

    public PoiRankFeedStyle(String str, String str2, String str3, String str4) {
        this.internalFlowStartColor = str;
        this.internalFlowEndColor = str2;
        this.listLabelStartColor = str3;
        this.listLabelEndColor = str4;
    }
}
