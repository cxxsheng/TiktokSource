package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiExtJsonStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiExtJsonStruct> CREATOR = new C445510HSg(PoiExtJsonStruct.class);

    @SerializedName("distance_meters_bury")
    public final String distanceMeter;

    @SerializedName("indirect_poi_list")
    public final List<PoiGrouponIndirectPoiInfo> indirectPoiInfos;

    @SerializedName("indirect_poi_extra")
    public final PoiAnchorInfoExtra poiAnchorInfoExtra;

    @SerializedName("item_ext")
    public final PoiItemExtStruct poiItemExtStruct;

    @SerializedName("product_bizline_bury")
    public final String productBizline;

    @SerializedName("product_type_bury")
    public final String productType;

    @SerializedName("service_type_bury")
    public final String serviceType;

    public final PoiExtJsonStruct copy(PoiItemExtStruct poiItemExtStruct, List<PoiGrouponIndirectPoiInfo> list, PoiAnchorInfoExtra poiAnchorInfoExtra, String str, String str2, String str3, String str4) {
        return new PoiExtJsonStruct(poiItemExtStruct, list, poiAnchorInfoExtra, str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiExtJsonStruct)) {
            return false;
        }
        PoiExtJsonStruct poiExtJsonStruct = (PoiExtJsonStruct) obj;
        return Intrinsics.areEqual(this.poiItemExtStruct, poiExtJsonStruct.poiItemExtStruct) && Intrinsics.areEqual(this.indirectPoiInfos, poiExtJsonStruct.indirectPoiInfos) && Intrinsics.areEqual(this.poiAnchorInfoExtra, poiExtJsonStruct.poiAnchorInfoExtra) && Intrinsics.areEqual(this.serviceType, poiExtJsonStruct.serviceType) && Intrinsics.areEqual(this.productType, poiExtJsonStruct.productType) && Intrinsics.areEqual(this.productBizline, poiExtJsonStruct.productBizline) && Intrinsics.areEqual(this.distanceMeter, poiExtJsonStruct.distanceMeter);
    }

    public int hashCode() {
        PoiItemExtStruct poiItemExtStruct = this.poiItemExtStruct;
        int iHashCode = (poiItemExtStruct == null ? 0 : poiItemExtStruct.hashCode()) * 31;
        List<PoiGrouponIndirectPoiInfo> list = this.indirectPoiInfos;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PoiAnchorInfoExtra poiAnchorInfoExtra = this.poiAnchorInfoExtra;
        int iHashCode3 = (iHashCode2 + (poiAnchorInfoExtra == null ? 0 : poiAnchorInfoExtra.hashCode())) * 31;
        String str = this.serviceType;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productBizline;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.distanceMeter;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiExtJsonStruct(poiItemExtStruct=");
        sb.append(this.poiItemExtStruct);
        sb.append(", indirectPoiInfos=");
        sb.append(this.indirectPoiInfos);
        sb.append(", poiAnchorInfoExtra=");
        sb.append(this.poiAnchorInfoExtra);
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(", productType=");
        sb.append(this.productType);
        sb.append(", productBizline=");
        sb.append(this.productBizline);
        sb.append(", distanceMeter=");
        sb.append(this.distanceMeter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.poiItemExtStruct, i);
        parcel.writeTypedList(this.indirectPoiInfos);
        parcel.writeParcelable(this.poiAnchorInfoExtra, i);
        parcel.writeString(this.serviceType);
        parcel.writeString(this.productType);
        parcel.writeString(this.productBizline);
        parcel.writeString(this.distanceMeter);
    }

    public final String getDistanceMeter() {
        return this.distanceMeter;
    }

    public final List<PoiGrouponIndirectPoiInfo> getIndirectPoiInfos() {
        return this.indirectPoiInfos;
    }

    public final PoiAnchorInfoExtra getPoiAnchorInfoExtra() {
        return this.poiAnchorInfoExtra;
    }

    public final PoiItemExtStruct getPoiItemExtStruct() {
        return this.poiItemExtStruct;
    }

    public final String getProductBizline() {
        return this.productBizline;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public PoiExtJsonStruct() {
        this(null, null, null, null, null, null, null);
    }

    public PoiExtJsonStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        this.poiItemExtStruct = (PoiItemExtStruct) parcel.readParcelable(PoiItemExtStruct.class.getClassLoader());
        this.indirectPoiInfos = parcel.createTypedArrayList(PoiGrouponIndirectPoiInfo.CREATOR);
        this.poiAnchorInfoExtra = (PoiAnchorInfoExtra) parcel.readParcelable(PoiAnchorInfoExtra.class.getClassLoader());
        this.serviceType = parcel.readString();
        this.productType = parcel.readString();
        this.productBizline = parcel.readString();
        this.distanceMeter = parcel.readString();
    }

    public PoiExtJsonStruct(PoiItemExtStruct poiItemExtStruct, List<PoiGrouponIndirectPoiInfo> list, PoiAnchorInfoExtra poiAnchorInfoExtra, String str, String str2, String str3, String str4) {
        this.poiItemExtStruct = poiItemExtStruct;
        this.indirectPoiInfos = list;
        this.poiAnchorInfoExtra = poiAnchorInfoExtra;
        this.serviceType = str;
        this.productType = str2;
        this.productBizline = str3;
        this.distanceMeter = str4;
    }
}
