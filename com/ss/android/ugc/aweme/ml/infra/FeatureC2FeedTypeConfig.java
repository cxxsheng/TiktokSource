package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureC2FeedTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureC2FeedTypeConfig> CREATOR = new C445510HSg(FeatureC2FeedTypeConfig.class);

    @SerializedName("assign_aweme")
    public boolean assignAweme;

    @SerializedName("click_range")
    public int clickRange;

    @SerializedName("current_range")
    public int currentRange;

    @SerializedName("next_range")
    public int nextRange;

    @SerializedName("recent_range")
    public int recentRange;

    @SerializedName("scroll_range")
    public int scrollRange;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.recentRange);
        parcel.writeInt(this.nextRange);
        parcel.writeInt(this.currentRange);
        parcel.writeInt(this.scrollRange);
        parcel.writeInt(this.clickRange);
        parcel.writeByte(this.assignAweme ? (byte) 1 : (byte) 0);
    }

    public FeatureC2FeedTypeConfig() {
    }

    public final boolean getAssignAweme() {
        return this.assignAweme;
    }

    public final int getClickRange() {
        return this.clickRange;
    }

    public final int getCurrentRange() {
        return this.currentRange;
    }

    public final int getNextRange() {
        return this.nextRange;
    }

    public final int getRecentRange() {
        return this.recentRange;
    }

    public final int getScrollRange() {
        return this.scrollRange;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2Feed{super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAssignAweme(boolean z) {
        this.assignAweme = z;
    }

    public final void setClickRange(int i) {
        this.clickRange = i;
    }

    public final void setCurrentRange(int i) {
        this.currentRange = i;
    }

    public final void setNextRange(int i) {
        this.nextRange = i;
    }

    public final void setRecentRange(int i) {
        this.recentRange = i;
    }

    public final void setScrollRange(int i) {
        this.scrollRange = i;
    }

    public FeatureC2FeedTypeConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        this.recentRange = parcel.readInt();
        this.nextRange = parcel.readInt();
        this.currentRange = parcel.readInt();
        this.scrollRange = parcel.readInt();
        this.clickRange = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.assignAweme = z;
    }
}
