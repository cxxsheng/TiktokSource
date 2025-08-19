package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MallShopPoiStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MallShopPoiStruct> CREATOR = new C445510HSg(MallShopPoiStruct.class);

    @SerializedName("corner_desc")
    public final String cornerDesc;

    @SerializedName("detail_entry")
    public final PoiEntryStruct detailEntry;

    @SerializedName("hot_icon_url")
    public final UrlModel hotTagIconUrl;

    @SerializedName("hot_type")
    public final int hotTagType;

    @SerializedName("hot_tags")
    public final HotTags hotTags;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("hot_desc")
    public final String poiTag;

    @SerializedName("spu_discount")
    public final String spuDiscount;

    public final MallShopPoiStruct copy(SimplePoiInfoStruct simplePoiInfoStruct, String str, int i, UrlModel urlModel, String str2, String str3, PoiEntryStruct poiEntryStruct, HotTags hotTags) {
        return new MallShopPoiStruct(simplePoiInfoStruct, str, i, urlModel, str2, str3, poiEntryStruct, hotTags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallShopPoiStruct)) {
            return false;
        }
        MallShopPoiStruct mallShopPoiStruct = (MallShopPoiStruct) obj;
        return Intrinsics.areEqual(this.poiInfo, mallShopPoiStruct.poiInfo) && Intrinsics.areEqual(this.poiTag, mallShopPoiStruct.poiTag) && this.hotTagType == mallShopPoiStruct.hotTagType && Intrinsics.areEqual(this.hotTagIconUrl, mallShopPoiStruct.hotTagIconUrl) && Intrinsics.areEqual(this.cornerDesc, mallShopPoiStruct.cornerDesc) && Intrinsics.areEqual(this.spuDiscount, mallShopPoiStruct.spuDiscount) && Intrinsics.areEqual(this.detailEntry, mallShopPoiStruct.detailEntry) && Intrinsics.areEqual(this.hotTags, mallShopPoiStruct.hotTags);
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        String str = this.poiTag;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.hotTagType) * 31;
        UrlModel urlModel = this.hotTagIconUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.cornerDesc;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.spuDiscount;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiEntryStruct poiEntryStruct = this.detailEntry;
        int iHashCode6 = (iHashCode5 + (poiEntryStruct == null ? 0 : poiEntryStruct.hashCode())) * 31;
        HotTags hotTags = this.hotTags;
        return iHashCode6 + (hotTags != null ? hotTags.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallShopPoiStruct(poiInfo=");
        sb.append(this.poiInfo);
        sb.append(", poiTag=");
        sb.append(this.poiTag);
        sb.append(", hotTagType=");
        sb.append(this.hotTagType);
        sb.append(", hotTagIconUrl=");
        sb.append(this.hotTagIconUrl);
        sb.append(", cornerDesc=");
        sb.append(this.cornerDesc);
        sb.append(", spuDiscount=");
        sb.append(this.spuDiscount);
        sb.append(", detailEntry=");
        sb.append(this.detailEntry);
        sb.append(", hotTags=");
        sb.append(this.hotTags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.poiInfo, i);
        parcel.writeString(this.poiTag);
        parcel.writeInt(this.hotTagType);
        parcel.writeParcelable(this.hotTagIconUrl, i);
        parcel.writeString(this.cornerDesc);
        parcel.writeString(this.spuDiscount);
        parcel.writeParcelable(this.detailEntry, i);
        parcel.writeParcelable(this.hotTags, i);
    }

    public final String getCornerDesc() {
        return this.cornerDesc;
    }

    public final PoiEntryStruct getDetailEntry() {
        return this.detailEntry;
    }

    public final UrlModel getHotTagIconUrl() {
        return this.hotTagIconUrl;
    }

    public final int getHotTagType() {
        return this.hotTagType;
    }

    public final HotTags getHotTags() {
        return this.hotTags;
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final String getPoiTag() {
        return this.poiTag;
    }

    public final String getSpuDiscount() {
        return this.spuDiscount;
    }

    public MallShopPoiStruct() {
        this(null, null, HotType.UNKNOWN.getType(), null, null, null, null, null);
    }

    public MallShopPoiStruct(Parcel parcel) {
        this(null, null, HotType.UNKNOWN.getType(), null, null, null, null, null);
        this.poiInfo = (SimplePoiInfoStruct) parcel.readParcelable(SimplePoiInfoStruct.class.getClassLoader());
        this.poiTag = parcel.readString();
        this.hotTagType = parcel.readInt();
        this.hotTagIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.cornerDesc = parcel.readString();
        this.spuDiscount = parcel.readString();
        this.detailEntry = (PoiEntryStruct) parcel.readParcelable(PoiEntryStruct.class.getClassLoader());
        this.hotTags = (HotTags) parcel.readParcelable(HotTags.class.getClassLoader());
    }

    public MallShopPoiStruct(SimplePoiInfoStruct simplePoiInfoStruct, String str, int i, UrlModel urlModel, String str2, String str3, PoiEntryStruct poiEntryStruct, HotTags hotTags) {
        this.poiInfo = simplePoiInfoStruct;
        this.poiTag = str;
        this.hotTagType = i;
        this.hotTagIconUrl = urlModel;
        this.cornerDesc = str2;
        this.spuDiscount = str3;
        this.detailEntry = poiEntryStruct;
        this.hotTags = hotTags;
    }
}
