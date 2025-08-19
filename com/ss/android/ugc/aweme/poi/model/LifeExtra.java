package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LifeExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeExtra> CREATOR = new C445510HSg(LifeExtra.class);

    @SerializedName("bubble")
    public final BubbleStruct bubble;

    @SerializedName("tag_rate_agg_info")
    public final TagRateAggInfo tagRateAggInfo;

    @SerializedName("visit_history")
    public final VisitHistoryInfo visitHistory;

    public final LifeExtra copy(TagRateAggInfo tagRateAggInfo, BubbleStruct bubbleStruct, VisitHistoryInfo visitHistoryInfo) {
        return new LifeExtra(tagRateAggInfo, bubbleStruct, visitHistoryInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeExtra)) {
            return false;
        }
        LifeExtra lifeExtra = (LifeExtra) obj;
        return Intrinsics.areEqual(this.tagRateAggInfo, lifeExtra.tagRateAggInfo) && Intrinsics.areEqual(this.bubble, lifeExtra.bubble) && Intrinsics.areEqual(this.visitHistory, lifeExtra.visitHistory);
    }

    public int hashCode() {
        TagRateAggInfo tagRateAggInfo = this.tagRateAggInfo;
        int iHashCode = (tagRateAggInfo == null ? 0 : tagRateAggInfo.hashCode()) * 31;
        BubbleStruct bubbleStruct = this.bubble;
        int iHashCode2 = (iHashCode + (bubbleStruct == null ? 0 : bubbleStruct.hashCode())) * 31;
        VisitHistoryInfo visitHistoryInfo = this.visitHistory;
        return iHashCode2 + (visitHistoryInfo != null ? visitHistoryInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeExtra(tagRateAggInfo=");
        sb.append(this.tagRateAggInfo);
        sb.append(", bubble=");
        sb.append(this.bubble);
        sb.append(", visitHistory=");
        sb.append(this.visitHistory);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.tagRateAggInfo, i);
        parcel.writeParcelable(this.bubble, i);
        parcel.writeParcelable(this.visitHistory, i);
    }

    public final BubbleStruct getBubble() {
        return this.bubble;
    }

    public final TagRateAggInfo getTagRateAggInfo() {
        return this.tagRateAggInfo;
    }

    public final VisitHistoryInfo getVisitHistory() {
        return this.visitHistory;
    }

    public LifeExtra() {
        this(null, null, null);
    }

    public LifeExtra(Parcel parcel) {
        this(null, null, null);
        this.tagRateAggInfo = (TagRateAggInfo) parcel.readParcelable(TagRateAggInfo.class.getClassLoader());
        this.bubble = (BubbleStruct) parcel.readParcelable(BubbleStruct.class.getClassLoader());
        this.visitHistory = (VisitHistoryInfo) parcel.readParcelable(VisitHistoryInfo.class.getClassLoader());
    }

    public LifeExtra(TagRateAggInfo tagRateAggInfo, BubbleStruct bubbleStruct, VisitHistoryInfo visitHistoryInfo) {
        this.tagRateAggInfo = tagRateAggInfo;
        this.bubble = bubbleStruct;
        this.visitHistory = visitHistoryInfo;
    }
}
