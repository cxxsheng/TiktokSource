package com.ss.android.mannor_data.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdActivityInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdActivityInfo> CREATOR = new C445510HSg(AdActivityInfo.class);

    @SerializedName("bottom_bar")
    public final AdActivityBottomBar bottomBar;

    @SerializedName("aweme_promotion_type")
    public final Integer promotionType;

    public final AdActivityInfo copy(Integer num, AdActivityBottomBar adActivityBottomBar) {
        return new AdActivityInfo(num, adActivityBottomBar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdActivityInfo)) {
            return false;
        }
        AdActivityInfo adActivityInfo = (AdActivityInfo) obj;
        return Intrinsics.areEqual(this.promotionType, adActivityInfo.promotionType) && Intrinsics.areEqual(this.bottomBar, adActivityInfo.bottomBar);
    }

    public int hashCode() {
        Integer num = this.promotionType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AdActivityBottomBar adActivityBottomBar = this.bottomBar;
        return iHashCode + (adActivityBottomBar != null ? adActivityBottomBar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdActivityInfo(promotionType=");
        sb.append(this.promotionType);
        sb.append(", bottomBar=");
        sb.append(this.bottomBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.promotionType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.promotionType.intValue());
        }
        parcel.writeParcelable(this.bottomBar, i);
    }

    public final AdActivityBottomBar getBottomBar() {
        return this.bottomBar;
    }

    public final Integer getPromotionType() {
        return this.promotionType;
    }

    public AdActivityInfo() {
        this(null, null);
    }

    public AdActivityInfo(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.promotionType = null;
        } else {
            this.promotionType = Integer.valueOf(parcel.readInt());
        }
        this.bottomBar = (AdActivityBottomBar) parcel.readParcelable(AdActivityBottomBar.class.getClassLoader());
    }

    public AdActivityInfo(Integer num, AdActivityBottomBar adActivityBottomBar) {
        this.promotionType = num;
        this.bottomBar = adActivityBottomBar;
    }
}
