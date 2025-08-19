package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyPoiMapStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyPoiMapStruct> CREATOR = new C445510HSg(NearbyPoiMapStruct.class);

    @SerializedName("nearby_recommend")
    public final String nearbyRecommend;

    @SerializedName("poi_info")
    public final PoiStruct poiInfo;

    public final NearbyPoiMapStruct copy(String str, PoiStruct poiStruct) {
        return new NearbyPoiMapStruct(str, poiStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiMapStruct)) {
            return false;
        }
        NearbyPoiMapStruct nearbyPoiMapStruct = (NearbyPoiMapStruct) obj;
        return Intrinsics.areEqual(this.nearbyRecommend, nearbyPoiMapStruct.nearbyRecommend) && Intrinsics.areEqual(this.poiInfo, nearbyPoiMapStruct.poiInfo);
    }

    public int hashCode() {
        String str = this.nearbyRecommend;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PoiStruct poiStruct = this.poiInfo;
        return iHashCode + (poiStruct != null ? poiStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiMapStruct(nearbyRecommend=");
        sb.append(this.nearbyRecommend);
        sb.append(", poiInfo=");
        sb.append(this.poiInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nearbyRecommend);
        parcel.writeParcelable(this.poiInfo, i);
    }

    public final String getNearbyRecommend() {
        return this.nearbyRecommend;
    }

    public final PoiStruct getPoiInfo() {
        return this.poiInfo;
    }

    public NearbyPoiMapStruct() {
        this(null, null);
    }

    public NearbyPoiMapStruct(Parcel parcel) {
        this(null, null);
        this.nearbyRecommend = parcel.readString();
        this.poiInfo = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
    }

    public NearbyPoiMapStruct(String str, PoiStruct poiStruct) {
        this.nearbyRecommend = str;
        this.poiInfo = poiStruct;
    }
}
