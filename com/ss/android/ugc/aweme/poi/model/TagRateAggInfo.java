package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TagRateAggInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TagRateAggInfo> CREATOR = new C445510HSg(TagRateAggInfo.class);

    @SerializedName("rate_router_url")
    public final String rateRouterUrl;

    @SerializedName("show_rate_grade")
    public final Integer showRateGrade;

    @SerializedName("show_tag_rate_tab")
    public final Integer showTagRateTab;

    @SerializedName("tab_text")
    public final String tabText;

    @SerializedName("tag_rate_type_text")
    public final String tagRateTypeText;

    @SerializedName("total_count")
    public final Long totalCount;

    public final TagRateAggInfo copy(Integer num, Long l, String str, String str2, Integer num2, String str3) {
        return new TagRateAggInfo(num, l, str, str2, num2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagRateAggInfo)) {
            return false;
        }
        TagRateAggInfo tagRateAggInfo = (TagRateAggInfo) obj;
        return Intrinsics.areEqual(this.showTagRateTab, tagRateAggInfo.showTagRateTab) && Intrinsics.areEqual(this.totalCount, tagRateAggInfo.totalCount) && Intrinsics.areEqual(this.tagRateTypeText, tagRateAggInfo.tagRateTypeText) && Intrinsics.areEqual(this.tabText, tagRateAggInfo.tabText) && Intrinsics.areEqual(this.showRateGrade, tagRateAggInfo.showRateGrade) && Intrinsics.areEqual(this.rateRouterUrl, tagRateAggInfo.rateRouterUrl);
    }

    public int hashCode() {
        Integer num = this.showTagRateTab;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.totalCount;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.tagRateTypeText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tabText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.showRateGrade;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.rateRouterUrl;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagRateAggInfo(showTagRateTab=");
        sb.append(this.showTagRateTab);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", tagRateTypeText=");
        sb.append(this.tagRateTypeText);
        sb.append(", tabText=");
        sb.append(this.tabText);
        sb.append(", showRateGrade=");
        sb.append(this.showRateGrade);
        sb.append(", rateRouterUrl=");
        sb.append(this.rateRouterUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.showTagRateTab == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showTagRateTab.intValue());
        }
        if (this.totalCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.totalCount.longValue());
        }
        parcel.writeString(this.tagRateTypeText);
        parcel.writeString(this.tabText);
        if (this.showRateGrade == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showRateGrade.intValue());
        }
        parcel.writeString(this.rateRouterUrl);
    }

    public final String getRateRouterUrl() {
        return this.rateRouterUrl;
    }

    public final Integer getShowRateGrade() {
        return this.showRateGrade;
    }

    public final Integer getShowTagRateTab() {
        return this.showTagRateTab;
    }

    public final String getTabText() {
        return this.tabText;
    }

    public final String getTagRateTypeText() {
        return this.tagRateTypeText;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public TagRateAggInfo() {
        this(0, 0L, "", "", 0, "");
    }

    public TagRateAggInfo(Parcel parcel) {
        this(0, 0L, "", "", 0, "");
        if (parcel.readByte() == 0) {
            this.showTagRateTab = null;
        } else {
            this.showTagRateTab = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalCount = null;
        } else {
            this.totalCount = Long.valueOf(parcel.readLong());
        }
        this.tagRateTypeText = parcel.readString();
        this.tabText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.showRateGrade = null;
        } else {
            this.showRateGrade = Integer.valueOf(parcel.readInt());
        }
        this.rateRouterUrl = parcel.readString();
    }

    public TagRateAggInfo(Integer num, Long l, String str, String str2, Integer num2, String str3) {
        this.showTagRateTab = num;
        this.totalCount = l;
        this.tagRateTypeText = str;
        this.tabText = str2;
        this.showRateGrade = num2;
        this.rateRouterUrl = str3;
    }
}
