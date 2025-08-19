package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiAnchorInfoExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorInfoExtra> CREATOR = new C445510HSg(PoiAnchorInfoExtra.class);

    @SerializedName("auto_open_micro_app")
    public final int autoOpenMicroApp;

    @SerializedName("biz_id")
    public final String bizId;

    @SerializedName("biz_type")
    public final int bizType;

    @SerializedName("is_pre_load_micro_app")
    public final int needPreloadMiniApp;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("spu_entry")
    public final PoiSpuEntryStruct poiSpuEntryStruct;

    @SerializedName("micro_app_url")
    public final String preloadUrl;

    @SerializedName("product_ext_id")
    public final String productExtId;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("product_type")
    public final int productType;

    @SerializedName("indirect_poi_service_desc")
    public final String serviceDesc;

    @SerializedName("indirect_poi_service_radius")
    public final String serviceRadius;

    @SerializedName("indirect_poi_service_suffix_tag")
    public final String serviceSuffixTag;

    @SerializedName("spu_platform_source")
    public final int spuPlatformSource;

    public final PoiAnchorInfoExtra copy(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i4, int i5, String str8, PoiSpuEntryStruct poiSpuEntryStruct) {
        return new PoiAnchorInfoExtra(i, str, i2, str2, str3, str4, str5, str6, str7, i3, i4, i5, str8, poiSpuEntryStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorInfoExtra)) {
            return false;
        }
        PoiAnchorInfoExtra poiAnchorInfoExtra = (PoiAnchorInfoExtra) obj;
        return this.bizType == poiAnchorInfoExtra.bizType && Intrinsics.areEqual(this.bizId, poiAnchorInfoExtra.bizId) && this.spuPlatformSource == poiAnchorInfoExtra.spuPlatformSource && Intrinsics.areEqual(this.serviceRadius, poiAnchorInfoExtra.serviceRadius) && Intrinsics.areEqual(this.serviceDesc, poiAnchorInfoExtra.serviceDesc) && Intrinsics.areEqual(this.serviceSuffixTag, poiAnchorInfoExtra.serviceSuffixTag) && Intrinsics.areEqual(this.poiId, poiAnchorInfoExtra.poiId) && Intrinsics.areEqual(this.productId, poiAnchorInfoExtra.productId) && Intrinsics.areEqual(this.productExtId, poiAnchorInfoExtra.productExtId) && this.productType == poiAnchorInfoExtra.productType && this.autoOpenMicroApp == poiAnchorInfoExtra.autoOpenMicroApp && this.needPreloadMiniApp == poiAnchorInfoExtra.needPreloadMiniApp && Intrinsics.areEqual(this.preloadUrl, poiAnchorInfoExtra.preloadUrl) && Intrinsics.areEqual(this.poiSpuEntryStruct, poiAnchorInfoExtra.poiSpuEntryStruct);
    }

    public int hashCode() {
        int i = this.bizType * 31;
        String str = this.bizId;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.spuPlatformSource) * 31;
        String str2 = this.serviceRadius;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceDesc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serviceSuffixTag;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.poiId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.productId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productExtId;
        int iHashCode7 = (((((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.productType) * 31) + this.autoOpenMicroApp) * 31) + this.needPreloadMiniApp) * 31;
        String str8 = this.preloadUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PoiSpuEntryStruct poiSpuEntryStruct = this.poiSpuEntryStruct;
        return iHashCode8 + (poiSpuEntryStruct != null ? poiSpuEntryStruct.hashCode() : 0);
    }

    public String toString() {
        return "PoiAnchorInfoExtra(bizType=" + this.bizType + ", bizId=" + this.bizId + ", spuPlatformSource=" + this.spuPlatformSource + ", serviceRadius=" + this.serviceRadius + ", serviceDesc=" + this.serviceDesc + ", serviceSuffixTag=" + this.serviceSuffixTag + ", poiId=" + this.poiId + ", productId=" + this.productId + ", productExtId=" + this.productExtId + ", productType=" + this.productType + ", autoOpenMicroApp=" + this.autoOpenMicroApp + ", needPreloadMiniApp=" + this.needPreloadMiniApp + ", preloadUrl=" + this.preloadUrl + ", poiSpuEntryStruct=" + this.poiSpuEntryStruct + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bizType);
        parcel.writeString(this.bizId);
        parcel.writeInt(this.spuPlatformSource);
        parcel.writeString(this.serviceRadius);
        parcel.writeString(this.serviceDesc);
        parcel.writeString(this.serviceSuffixTag);
        parcel.writeString(this.poiId);
        parcel.writeString(this.productId);
        parcel.writeString(this.productExtId);
        parcel.writeInt(this.productType);
        parcel.writeInt(this.autoOpenMicroApp);
        parcel.writeInt(this.needPreloadMiniApp);
        parcel.writeString(this.preloadUrl);
        parcel.writeParcelable(this.poiSpuEntryStruct, i);
    }

    public final int getAutoOpenMicroApp() {
        return this.autoOpenMicroApp;
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final int getBizType() {
        return this.bizType;
    }

    public final int getNeedPreloadMiniApp() {
        return this.needPreloadMiniApp;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final PoiSpuEntryStruct getPoiSpuEntryStruct() {
        return this.poiSpuEntryStruct;
    }

    public final String getPreloadUrl() {
        return this.preloadUrl;
    }

    public final String getProductExtId() {
        return this.productExtId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductType() {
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

    public final int getSpuPlatformSource() {
        return this.spuPlatformSource;
    }

    public PoiAnchorInfoExtra() {
        this(0, "", 0, "", "", "", "", "", "", 0, 0, 0, "", null);
    }

    public PoiAnchorInfoExtra(Parcel parcel) {
        this(0, "", 0, "", "", "", "", "", "", 0, 0, 0, "", null);
        this.bizType = parcel.readInt();
        this.bizId = parcel.readString();
        this.spuPlatformSource = parcel.readInt();
        this.serviceRadius = parcel.readString();
        this.serviceDesc = parcel.readString();
        this.serviceSuffixTag = parcel.readString();
        this.poiId = parcel.readString();
        this.productId = parcel.readString();
        this.productExtId = parcel.readString();
        this.productType = parcel.readInt();
        this.autoOpenMicroApp = parcel.readInt();
        this.needPreloadMiniApp = parcel.readInt();
        this.preloadUrl = parcel.readString();
        this.poiSpuEntryStruct = (PoiSpuEntryStruct) parcel.readParcelable(PoiSpuEntryStruct.class.getClassLoader());
    }

    public PoiAnchorInfoExtra(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i4, int i5, String str8, PoiSpuEntryStruct poiSpuEntryStruct) {
        this.bizType = i;
        this.bizId = str;
        this.spuPlatformSource = i2;
        this.serviceRadius = str2;
        this.serviceDesc = str3;
        this.serviceSuffixTag = str4;
        this.poiId = str5;
        this.productId = str6;
        this.productExtId = str7;
        this.productType = i3;
        this.autoOpenMicroApp = i4;
        this.needPreloadMiniApp = i5;
        this.preloadUrl = str8;
        this.poiSpuEntryStruct = poiSpuEntryStruct;
    }
}
