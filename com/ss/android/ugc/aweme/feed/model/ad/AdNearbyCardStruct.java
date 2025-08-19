package com.ss.android.ugc.aweme.feed.model.ad;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AdNearbyCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdNearbyCardStruct> CREATOR = new C445510HSg(AdNearbyCardStruct.class);

    @SerializedName("location_index")
    public long locationIndex;
    public NearbyRawAdData nearbyRawAdData;

    @SerializedName("raw_ad_data")
    public String stringRawAdData;

    public AdNearbyCardStruct(Parcel parcel) {
        this.locationIndex = parcel.readLong();
        this.stringRawAdData = parcel.readString();
        this.nearbyRawAdData = (NearbyRawAdData) parcel.readParcelable(NearbyRawAdData.class.getClassLoader());
    }

    public final AdNearbyCardStruct copy(long j, String str) {
        return new AdNearbyCardStruct(j, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdNearbyCardStruct)) {
            return false;
        }
        AdNearbyCardStruct adNearbyCardStruct = (AdNearbyCardStruct) obj;
        return this.locationIndex == adNearbyCardStruct.locationIndex && Intrinsics.areEqual(this.stringRawAdData, adNearbyCardStruct.stringRawAdData);
    }

    public int hashCode() {
        long j = this.locationIndex;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.stringRawAdData;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdNearbyCardStruct(locationIndex=");
        sb.append(this.locationIndex);
        sb.append(", stringRawAdData=");
        sb.append(this.stringRawAdData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.locationIndex);
        parcel.writeString(this.stringRawAdData);
        parcel.writeParcelable(this.nearbyRawAdData, i);
    }

    public final long getLocationIndex() {
        return this.locationIndex;
    }

    public final NearbyRawAdData getNearbyRawAdData() {
        return this.nearbyRawAdData;
    }

    public final String getStringRawAdData() {
        return this.stringRawAdData;
    }

    public final void setLocationIndex(long j) {
        this.locationIndex = j;
    }

    public final void setNearbyRawAdData(NearbyRawAdData nearbyRawAdData) {
        this.nearbyRawAdData = nearbyRawAdData;
    }

    public final void setStringRawAdData(String str) {
        this.stringRawAdData = str;
    }

    public AdNearbyCardStruct(long j, String str) {
        this.locationIndex = j;
        this.stringRawAdData = str;
    }
}
