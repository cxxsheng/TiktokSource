package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SpuPoiInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpuPoiInfo> CREATOR = new C445510HSg(SpuPoiInfo.class);

    @SerializedName("distance")
    public String distance;

    @SerializedName("poi_id")
    public String id;

    @SerializedName("poi_name")
    public String name;

    @SerializedName("poi_name_v2_prefix")
    public String namePrefixV2;

    @SerializedName("poi_name_v2")
    public String nameV2;

    public final SpuPoiInfo copy(String str, String str2, String str3, String str4, String str5) {
        return new SpuPoiInfo(str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuPoiInfo)) {
            return false;
        }
        SpuPoiInfo spuPoiInfo = (SpuPoiInfo) obj;
        return Intrinsics.areEqual(this.id, spuPoiInfo.id) && Intrinsics.areEqual(this.name, spuPoiInfo.name) && Intrinsics.areEqual(this.distance, spuPoiInfo.distance) && Intrinsics.areEqual(this.nameV2, spuPoiInfo.nameV2) && Intrinsics.areEqual(this.namePrefixV2, spuPoiInfo.namePrefixV2);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.distance;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameV2;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.namePrefixV2;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuPoiInfo(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", distance=");
        sb.append(this.distance);
        sb.append(", nameV2=");
        sb.append(this.nameV2);
        sb.append(", namePrefixV2=");
        sb.append(this.namePrefixV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.distance);
        parcel.writeString(this.nameV2);
        parcel.writeString(this.namePrefixV2);
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNamePrefixV2() {
        return this.namePrefixV2;
    }

    public final String getNameV2() {
        return this.nameV2;
    }

    public SpuPoiInfo() {
        this(null, null, null, null, null);
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNamePrefixV2(String str) {
        this.namePrefixV2 = str;
    }

    public final void setNameV2(String str) {
        this.nameV2 = str;
    }

    public SpuPoiInfo(Parcel parcel) {
        this(null, null, null, null, null);
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.distance = parcel.readString();
        this.nameV2 = parcel.readString();
        this.namePrefixV2 = parcel.readString();
    }

    public SpuPoiInfo(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.name = str2;
        this.distance = str3;
        this.nameV2 = str4;
        this.namePrefixV2 = str5;
    }
}
