package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPoiInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyPoiInfoStruct> CREATOR = new C445510HSg(NearbyPoiInfoStruct.class);

    @SerializedName("address_info")
    public final PoiAddress addressInfo;

    @SerializedName("backend_type")
    public PoiBackendType backendType;

    @SerializedName("cost")
    public final String cost;

    @SerializedName("distance")
    public final String distance;

    @SerializedName("head_img")
    public UrlModel headImage;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("nearby_poi_id")
    public final String nearbyPoiId;

    @SerializedName("nearby_poi_name")
    public final String nearbyPoiName;

    @SerializedName("type_name")
    public final String typeName;

    public final NearbyPoiInfoStruct copy(String str, String str2, String str3, UrlModel urlModel, String str4, String str5, PoiAddress poiAddress, PoiBackendType poiBackendType, UrlModel urlModel2) {
        return new NearbyPoiInfoStruct(str, str2, str3, urlModel, str4, str5, poiAddress, poiBackendType, urlModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiInfoStruct)) {
            return false;
        }
        NearbyPoiInfoStruct nearbyPoiInfoStruct = (NearbyPoiInfoStruct) obj;
        return Intrinsics.areEqual(this.nearbyPoiId, nearbyPoiInfoStruct.nearbyPoiId) && Intrinsics.areEqual(this.nearbyPoiName, nearbyPoiInfoStruct.nearbyPoiName) && Intrinsics.areEqual(this.cost, nearbyPoiInfoStruct.cost) && Intrinsics.areEqual(this.icon, nearbyPoiInfoStruct.icon) && Intrinsics.areEqual(this.typeName, nearbyPoiInfoStruct.typeName) && Intrinsics.areEqual(this.distance, nearbyPoiInfoStruct.distance) && Intrinsics.areEqual(this.addressInfo, nearbyPoiInfoStruct.addressInfo) && Intrinsics.areEqual(this.backendType, nearbyPoiInfoStruct.backendType) && Intrinsics.areEqual(this.headImage, nearbyPoiInfoStruct.headImage);
    }

    public int hashCode() {
        String str = this.nearbyPoiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nearbyPoiName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cost;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.typeName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.distance;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PoiAddress poiAddress = this.addressInfo;
        int iHashCode7 = (iHashCode6 + (poiAddress == null ? 0 : poiAddress.hashCode())) * 31;
        PoiBackendType poiBackendType = this.backendType;
        int iHashCode8 = (iHashCode7 + (poiBackendType == null ? 0 : poiBackendType.hashCode())) * 31;
        UrlModel urlModel2 = this.headImage;
        return iHashCode8 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiInfoStruct(nearbyPoiId=");
        sb.append(this.nearbyPoiId);
        sb.append(", nearbyPoiName=");
        sb.append(this.nearbyPoiName);
        sb.append(", cost=");
        sb.append(this.cost);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", typeName=");
        sb.append(this.typeName);
        sb.append(", distance=");
        sb.append(this.distance);
        sb.append(", addressInfo=");
        sb.append(this.addressInfo);
        sb.append(", backendType=");
        sb.append(this.backendType);
        sb.append(", headImage=");
        sb.append(this.headImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nearbyPoiId);
        parcel.writeString(this.nearbyPoiName);
        parcel.writeString(this.cost);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.typeName);
        parcel.writeString(this.distance);
        parcel.writeParcelable(this.addressInfo, i);
        parcel.writeParcelable(this.backendType, i);
        parcel.writeParcelable(this.headImage, i);
    }

    public final PoiAddress getAddressInfo() {
        return this.addressInfo;
    }

    public final PoiBackendType getBackendType() {
        return this.backendType;
    }

    public final String getCost() {
        return this.cost;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final UrlModel getHeadImage() {
        return this.headImage;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getNearbyPoiId() {
        return this.nearbyPoiId;
    }

    public final String getNearbyPoiName() {
        return this.nearbyPoiName;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public NearbyPoiInfoStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setBackendType(PoiBackendType poiBackendType) {
        this.backendType = poiBackendType;
    }

    public final void setHeadImage(UrlModel urlModel) {
        this.headImage = urlModel;
    }

    public NearbyPoiInfoStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null);
        this.nearbyPoiId = parcel.readString();
        this.nearbyPoiName = parcel.readString();
        this.cost = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.typeName = parcel.readString();
        this.distance = parcel.readString();
        this.addressInfo = (PoiAddress) parcel.readParcelable(PoiAddress.class.getClassLoader());
        this.backendType = (PoiBackendType) parcel.readParcelable(PoiBackendType.class.getClassLoader());
        this.headImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public NearbyPoiInfoStruct(String str, String str2, String str3, UrlModel urlModel, String str4, String str5, PoiAddress poiAddress, PoiBackendType poiBackendType, UrlModel urlModel2) {
        this.nearbyPoiId = str;
        this.nearbyPoiName = str2;
        this.cost = str3;
        this.icon = urlModel;
        this.typeName = str4;
        this.distance = str5;
        this.addressInfo = poiAddress;
        this.backendType = poiBackendType;
        this.headImage = urlModel2;
    }
}
