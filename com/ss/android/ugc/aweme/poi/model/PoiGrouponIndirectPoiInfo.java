package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiGrouponIndirectPoiInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiGrouponIndirectPoiInfo> CREATOR = new C445510HSg(PoiGrouponIndirectPoiInfo.class);

    @SerializedName("biz_type")
    public final Integer bizType;

    @SerializedName("distance")
    public final double distance;

    @SerializedName("is_in_service_radius")
    public final boolean isInServiceRadius;

    @SerializedName("is_pre_load_micro_app")
    public final Integer needPreloadMiniApp;

    @SerializedName("auto_open_micro_app")
    public final Integer poiDetailShowTag;

    @SerializedName("poi_info")
    public final PoiStruct poiStruct;

    @SerializedName("micro_app_url")
    public final String preloadUrl;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("product_type")
    public final Integer productType;

    @SerializedName("indirect_poi_service_desc")
    public final String serviceDesc;

    @SerializedName("indirect_poi_service_radius")
    public final String serviceRadius;

    @SerializedName("indirect_poi_service_suffix_tag")
    public final String serviceSuffixTag;

    @SerializedName("spu_platform_source")
    public final Integer spuPlatformSources;

    public final PoiGrouponIndirectPoiInfo copy(PoiStruct poiStruct, Integer num, String str, Integer num2, String str2, String str3, String str4, double d, boolean z, Integer num3, Integer num4, Integer num5, String str5) {
        return new PoiGrouponIndirectPoiInfo(poiStruct, num, str, num2, str2, str3, str4, d, z, num3, num4, num5, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiGrouponIndirectPoiInfo)) {
            return false;
        }
        PoiGrouponIndirectPoiInfo poiGrouponIndirectPoiInfo = (PoiGrouponIndirectPoiInfo) obj;
        return Intrinsics.areEqual(this.poiStruct, poiGrouponIndirectPoiInfo.poiStruct) && Intrinsics.areEqual(this.bizType, poiGrouponIndirectPoiInfo.bizType) && Intrinsics.areEqual(this.productId, poiGrouponIndirectPoiInfo.productId) && Intrinsics.areEqual(this.spuPlatformSources, poiGrouponIndirectPoiInfo.spuPlatformSources) && Intrinsics.areEqual(this.serviceRadius, poiGrouponIndirectPoiInfo.serviceRadius) && Intrinsics.areEqual(this.serviceDesc, poiGrouponIndirectPoiInfo.serviceDesc) && Intrinsics.areEqual(this.serviceSuffixTag, poiGrouponIndirectPoiInfo.serviceSuffixTag) && Double.compare(this.distance, poiGrouponIndirectPoiInfo.distance) == 0 && this.isInServiceRadius == poiGrouponIndirectPoiInfo.isInServiceRadius && Intrinsics.areEqual(this.productType, poiGrouponIndirectPoiInfo.productType) && Intrinsics.areEqual(this.poiDetailShowTag, poiGrouponIndirectPoiInfo.poiDetailShowTag) && Intrinsics.areEqual(this.needPreloadMiniApp, poiGrouponIndirectPoiInfo.needPreloadMiniApp) && Intrinsics.areEqual(this.preloadUrl, poiGrouponIndirectPoiInfo.preloadUrl);
    }

    public int hashCode() {
        PoiStruct poiStruct = this.poiStruct;
        int iHashCode = (poiStruct == null ? 0 : poiStruct.hashCode()) * 31;
        Integer num = this.bizType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.productId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.spuPlatformSources;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.serviceRadius;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceDesc;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serviceSuffixTag;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.distance);
        int i = (((iHashCode7 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.isInServiceRadius ? 1231 : 1237)) * 31;
        Integer num3 = this.productType;
        int iHashCode8 = (i + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.poiDetailShowTag;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.needPreloadMiniApp;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.preloadUrl;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PoiGrouponIndirectPoiInfo(poiStruct=" + this.poiStruct + ", bizType=" + this.bizType + ", productId=" + this.productId + ", spuPlatformSources=" + this.spuPlatformSources + ", serviceRadius=" + this.serviceRadius + ", serviceDesc=" + this.serviceDesc + ", serviceSuffixTag=" + this.serviceSuffixTag + ", distance=" + this.distance + ", isInServiceRadius=" + this.isInServiceRadius + ", productType=" + this.productType + ", poiDetailShowTag=" + this.poiDetailShowTag + ", needPreloadMiniApp=" + this.needPreloadMiniApp + ", preloadUrl=" + this.preloadUrl + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.poiStruct, i);
        if (this.bizType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bizType.intValue());
        }
        parcel.writeString(this.productId);
        if (this.spuPlatformSources == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.spuPlatformSources.intValue());
        }
        parcel.writeString(this.serviceRadius);
        parcel.writeString(this.serviceDesc);
        parcel.writeString(this.serviceSuffixTag);
        parcel.writeDouble(this.distance);
        parcel.writeByte(this.isInServiceRadius ? (byte) 1 : (byte) 0);
        if (this.productType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.productType.intValue());
        }
        if (this.poiDetailShowTag == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.poiDetailShowTag.intValue());
        }
        if (this.needPreloadMiniApp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.needPreloadMiniApp.intValue());
        }
        parcel.writeString(this.preloadUrl);
    }

    public final Integer getBizType() {
        return this.bizType;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final Integer getNeedPreloadMiniApp() {
        return this.needPreloadMiniApp;
    }

    public final Integer getPoiDetailShowTag() {
        return this.poiDetailShowTag;
    }

    public final PoiStruct getPoiStruct() {
        return this.poiStruct;
    }

    public final String getPreloadUrl() {
        return this.preloadUrl;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public final String getServiceDesc() {
        return this.serviceDesc;
    }

    public final String getServiceRadius() {
        return this.serviceRadius;
    }

    public final String getServiceSuffixTag() {
        return this.serviceSuffixTag;
    }

    public final Integer getSpuPlatformSources() {
        return this.spuPlatformSources;
    }

    public final boolean isInServiceRadius() {
        return this.isInServiceRadius;
    }

    public PoiGrouponIndirectPoiInfo() {
        this(null, 0, null, 0, null, null, null, 0.0d, false, 0, 0, 0, "");
    }

    public PoiGrouponIndirectPoiInfo(Parcel parcel) {
        boolean z;
        this(null, 0, null, 0, null, null, null, 0.0d, false, 0, 0, 0, "");
        this.poiStruct = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.bizType = null;
        } else {
            this.bizType = Integer.valueOf(parcel.readInt());
        }
        this.productId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.spuPlatformSources = null;
        } else {
            this.spuPlatformSources = Integer.valueOf(parcel.readInt());
        }
        this.serviceRadius = parcel.readString();
        this.serviceDesc = parcel.readString();
        this.serviceSuffixTag = parcel.readString();
        this.distance = parcel.readDouble();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isInServiceRadius = z;
        if (parcel.readByte() == 0) {
            this.productType = null;
        } else {
            this.productType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.poiDetailShowTag = null;
        } else {
            this.poiDetailShowTag = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.needPreloadMiniApp = null;
        } else {
            this.needPreloadMiniApp = Integer.valueOf(parcel.readInt());
        }
        this.preloadUrl = parcel.readString();
    }

    public PoiGrouponIndirectPoiInfo(PoiStruct poiStruct, Integer num, String str, Integer num2, String str2, String str3, String str4, double d, boolean z, Integer num3, Integer num4, Integer num5, String str5) {
        this.poiStruct = poiStruct;
        this.bizType = num;
        this.productId = str;
        this.spuPlatformSources = num2;
        this.serviceRadius = str2;
        this.serviceDesc = str3;
        this.serviceSuffixTag = str4;
        this.distance = d;
        this.isInServiceRadius = z;
        this.productType = num3;
        this.poiDetailShowTag = num4;
        this.needPreloadMiniApp = num5;
        this.preloadUrl = str5;
    }
}
