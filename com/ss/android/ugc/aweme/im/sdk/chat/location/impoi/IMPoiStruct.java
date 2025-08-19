package com.ss.android.ugc.aweme.im.sdk.chat.location.impoi;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMPoiStruct implements Serializable {

    @SerializedName("address_info")
    public Address address;

    @SerializedName("distance")
    public String distance;

    @SerializedName("distance_meter")
    public int distanceMeter;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_latitude")
    public Double poiLatitude;

    @SerializedName("poi_latitude_gcj02")
    public Double poiLatitudeGcj02;

    @SerializedName("poi_longitude")
    public Double poiLongitude;

    @SerializedName("poi_longitude_gcj02")
    public Double poiLongitudeGcj02;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_type")
    public int poiType;

    @SerializedName("type_code")
    public String typeCode;

    public final IMPoiStruct copy(String str, String str2, String str3, String str4, Address address, Double d, Double d2, Double d3, Double d4, int i, int i2) {
        return new IMPoiStruct(str, str2, str3, str4, address, d, d2, d3, d4, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMPoiStruct)) {
            return false;
        }
        IMPoiStruct iMPoiStruct = (IMPoiStruct) obj;
        return Intrinsics.areEqual(this.poiId, iMPoiStruct.poiId) && Intrinsics.areEqual(this.poiName, iMPoiStruct.poiName) && Intrinsics.areEqual(this.typeCode, iMPoiStruct.typeCode) && Intrinsics.areEqual(this.distance, iMPoiStruct.distance) && Intrinsics.areEqual(this.address, iMPoiStruct.address) && Intrinsics.areEqual((Object) this.poiLongitude, (Object) iMPoiStruct.poiLongitude) && Intrinsics.areEqual((Object) this.poiLatitude, (Object) iMPoiStruct.poiLatitude) && Intrinsics.areEqual((Object) this.poiLongitudeGcj02, (Object) iMPoiStruct.poiLongitudeGcj02) && Intrinsics.areEqual((Object) this.poiLatitudeGcj02, (Object) iMPoiStruct.poiLatitudeGcj02) && this.distanceMeter == iMPoiStruct.distanceMeter && this.poiType == iMPoiStruct.poiType;
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.typeCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.distance;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Address address = this.address;
        int iHashCode5 = (iHashCode4 + (address == null ? 0 : address.hashCode())) * 31;
        Double d = this.poiLongitude;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.poiLatitude;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.poiLongitudeGcj02;
        int iHashCode8 = (iHashCode7 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.poiLatitudeGcj02;
        return ((((iHashCode8 + (d4 != null ? d4.hashCode() : 0)) * 31) + this.distanceMeter) * 31) + this.poiType;
    }

    public String toString() {
        return "IMPoiStruct(poiId=" + this.poiId + ", poiName=" + this.poiName + ", typeCode=" + this.typeCode + ", distance=" + this.distance + ", address=" + this.address + ", poiLongitude=" + this.poiLongitude + ", poiLatitude=" + this.poiLatitude + ", poiLongitudeGcj02=" + this.poiLongitudeGcj02 + ", poiLatitudeGcj02=" + this.poiLatitudeGcj02 + ", distanceMeter=" + this.distanceMeter + ", poiType=" + this.poiType + ')';
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final int getDistanceMeter() {
        return this.distanceMeter;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final Double getPoiLatitude() {
        return this.poiLatitude;
    }

    public final Double getPoiLatitudeGcj02() {
        return this.poiLatitudeGcj02;
    }

    public final Double getPoiLongitude() {
        return this.poiLongitude;
    }

    public final Double getPoiLongitudeGcj02() {
        return this.poiLongitudeGcj02;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final int getPoiType() {
        return this.poiType;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final String getAddressStr() {
        String simpleAddr;
        Address address = this.address;
        if (address != null) {
            simpleAddr = address.getSimpleAddr();
        } else {
            simpleAddr = null;
        }
        if (TextUtils.isEmpty(simpleAddr)) {
            return this.poiName;
        }
        Address address2 = this.address;
        if (address2 == null) {
            return null;
        }
        return address2.getSimpleAddr();
    }

    public IMPoiStruct() {
        this(null, null, null, null, null, null, null, null, null, UserPublishActiveness.INVALID_VALUE, 0);
    }

    public final void setAddress(Address address) {
        this.address = address;
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setDistanceMeter(int i) {
        this.distanceMeter = i;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiLatitude(Double d) {
        this.poiLatitude = d;
    }

    public final void setPoiLatitudeGcj02(Double d) {
        this.poiLatitudeGcj02 = d;
    }

    public final void setPoiLongitude(Double d) {
        this.poiLongitude = d;
    }

    public final void setPoiLongitudeGcj02(Double d) {
        this.poiLongitudeGcj02 = d;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiType(int i) {
        this.poiType = i;
    }

    public final void setTypeCode(String str) {
        this.typeCode = str;
    }

    public IMPoiStruct(String str, String str2, String str3, String str4, Address address, Double d, Double d2, Double d3, Double d4, int i, int i2) {
        this.poiId = str;
        this.poiName = str2;
        this.typeCode = str3;
        this.distance = str4;
        this.address = address;
        this.poiLongitude = d;
        this.poiLatitude = d2;
        this.poiLongitudeGcj02 = d3;
        this.poiLatitudeGcj02 = d4;
        this.distanceMeter = i;
        this.poiType = i2;
    }
}
