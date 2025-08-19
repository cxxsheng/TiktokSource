package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LifeRateInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeRateInfo> CREATOR = new C445510HSg(LifeRateInfo.class);

    @SerializedName("rate_desc")
    public final String rateDesc;

    @SerializedName("rate_level_icon")
    public final RateLevelIcon rateLevelIcon;

    @SerializedName("reduce_one_line_text_region")
    public final int reduceOneLineTextRegion;

    public final LifeRateInfo copy(String str, RateLevelIcon rateLevelIcon, int i) {
        return new LifeRateInfo(str, rateLevelIcon, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeRateInfo)) {
            return false;
        }
        LifeRateInfo lifeRateInfo = (LifeRateInfo) obj;
        return Intrinsics.areEqual(this.rateDesc, lifeRateInfo.rateDesc) && Intrinsics.areEqual(this.rateLevelIcon, lifeRateInfo.rateLevelIcon) && this.reduceOneLineTextRegion == lifeRateInfo.reduceOneLineTextRegion;
    }

    public int hashCode() {
        String str = this.rateDesc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RateLevelIcon rateLevelIcon = this.rateLevelIcon;
        return ((iHashCode + (rateLevelIcon != null ? rateLevelIcon.hashCode() : 0)) * 31) + this.reduceOneLineTextRegion;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeRateInfo(rateDesc=");
        sb.append(this.rateDesc);
        sb.append(", rateLevelIcon=");
        sb.append(this.rateLevelIcon);
        sb.append(", reduceOneLineTextRegion=");
        sb.append(this.reduceOneLineTextRegion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rateDesc);
        parcel.writeParcelable(this.rateLevelIcon, i);
        parcel.writeInt(this.reduceOneLineTextRegion);
    }

    public final String getRateDesc() {
        return this.rateDesc;
    }

    public final RateLevelIcon getRateLevelIcon() {
        return this.rateLevelIcon;
    }

    public final int getReduceOneLineTextRegion() {
        return this.reduceOneLineTextRegion;
    }

    public LifeRateInfo() {
        this(null, null, 0);
    }

    public final boolean reduceOneLine() {
        if (this.reduceOneLineTextRegion == 1) {
            return true;
        }
        return false;
    }

    public LifeRateInfo(Parcel parcel) {
        this(null, null, 0);
        this.rateDesc = parcel.readString();
        this.rateLevelIcon = (RateLevelIcon) parcel.readParcelable(RateLevelIcon.class.getClassLoader());
        this.reduceOneLineTextRegion = parcel.readInt();
    }

    public LifeRateInfo(String str, RateLevelIcon rateLevelIcon, int i) {
        this.rateDesc = str;
        this.rateLevelIcon = rateLevelIcon;
        this.reduceOneLineTextRegion = i;
    }
}
