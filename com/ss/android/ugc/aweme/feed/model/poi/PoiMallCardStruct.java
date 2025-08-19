package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiMallCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiMallCardStruct> CREATOR = new C445510HSg(PoiMallCardStruct.class);
    public Integer cacheSource;

    @SerializedName("extra_info")
    public final ExtraInfo extraInfo;

    @SerializedName("mall_detail_entry")
    public final PoiEntryStruct mainPoiClickEntry;

    @SerializedName("distance_desc")
    public final String mainPoiDistance;

    @SerializedName("hot_desc")
    public final String mainPoiHotDesc;

    @SerializedName("poi_id")
    public final String mainPoiId;

    @SerializedName("mall_poi_info")
    public final SimplePoiInfoStruct mainPoiInfo;

    @SerializedName("poi_list")
    public final List<MallShopPoiStruct> mallShopPoiList;

    @SerializedName("mall_type")
    public final int mallType;

    @SerializedName("music")
    public final UrlModel music;

    @SerializedName("style")
    public final int style;
    public NearbySyncData syncData;

    public final PoiMallCardStruct copy(String str, SimplePoiInfoStruct simplePoiInfoStruct, List<MallShopPoiStruct> list, String str2, String str3, PoiEntryStruct poiEntryStruct, int i, UrlModel urlModel, int i2, ExtraInfo extraInfo) {
        return new PoiMallCardStruct(str, simplePoiInfoStruct, list, str2, str3, poiEntryStruct, i, urlModel, i2, extraInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiMallCardStruct)) {
            return false;
        }
        PoiMallCardStruct poiMallCardStruct = (PoiMallCardStruct) obj;
        return Intrinsics.areEqual(this.mainPoiId, poiMallCardStruct.mainPoiId) && Intrinsics.areEqual(this.mainPoiInfo, poiMallCardStruct.mainPoiInfo) && Intrinsics.areEqual(this.mallShopPoiList, poiMallCardStruct.mallShopPoiList) && Intrinsics.areEqual(this.mainPoiDistance, poiMallCardStruct.mainPoiDistance) && Intrinsics.areEqual(this.mainPoiHotDesc, poiMallCardStruct.mainPoiHotDesc) && Intrinsics.areEqual(this.mainPoiClickEntry, poiMallCardStruct.mainPoiClickEntry) && this.mallType == poiMallCardStruct.mallType && Intrinsics.areEqual(this.music, poiMallCardStruct.music) && this.style == poiMallCardStruct.style && Intrinsics.areEqual(this.extraInfo, poiMallCardStruct.extraInfo);
    }

    public int hashCode() {
        String str = this.mainPoiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.mainPoiInfo;
        int iHashCode2 = (iHashCode + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31;
        List<MallShopPoiStruct> list = this.mallShopPoiList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.mainPoiDistance;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mainPoiHotDesc;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiEntryStruct poiEntryStruct = this.mainPoiClickEntry;
        int iHashCode6 = (((iHashCode5 + (poiEntryStruct == null ? 0 : poiEntryStruct.hashCode())) * 31) + this.mallType) * 31;
        UrlModel urlModel = this.music;
        int iHashCode7 = (((iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.style) * 31;
        ExtraInfo extraInfo = this.extraInfo;
        return iHashCode7 + (extraInfo != null ? extraInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiMallCardStruct(mainPoiId=");
        sb.append(this.mainPoiId);
        sb.append(", mainPoiInfo=");
        sb.append(this.mainPoiInfo);
        sb.append(", mallShopPoiList=");
        sb.append(this.mallShopPoiList);
        sb.append(", mainPoiDistance=");
        sb.append(this.mainPoiDistance);
        sb.append(", mainPoiHotDesc=");
        sb.append(this.mainPoiHotDesc);
        sb.append(", mainPoiClickEntry=");
        sb.append(this.mainPoiClickEntry);
        sb.append(", mallType=");
        sb.append(this.mallType);
        sb.append(", music=");
        sb.append(this.music);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mainPoiId);
        parcel.writeParcelable(this.mainPoiInfo, i);
        parcel.writeTypedList(this.mallShopPoiList);
        parcel.writeString(this.mainPoiDistance);
        parcel.writeString(this.mainPoiHotDesc);
        parcel.writeParcelable(this.mainPoiClickEntry, i);
        parcel.writeInt(this.mallType);
        parcel.writeParcelable(this.music, i);
        parcel.writeInt(this.style);
        parcel.writeParcelable(this.extraInfo, i);
        parcel.writeParcelable(this.syncData, i);
        if (this.cacheSource == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cacheSource.intValue());
        }
    }

    public final Integer getCacheSource() {
        return this.cacheSource;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final PoiEntryStruct getMainPoiClickEntry() {
        return this.mainPoiClickEntry;
    }

    public final String getMainPoiDistance() {
        return this.mainPoiDistance;
    }

    public final String getMainPoiHotDesc() {
        return this.mainPoiHotDesc;
    }

    public final String getMainPoiId() {
        return this.mainPoiId;
    }

    public final SimplePoiInfoStruct getMainPoiInfo() {
        return this.mainPoiInfo;
    }

    public final List<MallShopPoiStruct> getMallShopPoiList() {
        return this.mallShopPoiList;
    }

    public final int getMallType() {
        return this.mallType;
    }

    public final UrlModel getMusic() {
        return this.music;
    }

    public final int getStyle() {
        return this.style;
    }

    public final NearbySyncData getSyncData() {
        return this.syncData;
    }

    public PoiMallCardStruct() {
        this("", null, null, "", "", null, 1, null, 0, null);
    }

    public final void setCacheSource(Integer num) {
        this.cacheSource = num;
    }

    public final void setSyncData(NearbySyncData nearbySyncData) {
        this.syncData = nearbySyncData;
    }

    public PoiMallCardStruct(Parcel parcel) {
        Integer numValueOf;
        this("", null, null, "", "", null, 1, null, 0, null);
        this.mainPoiId = parcel.readString();
        this.mainPoiInfo = (SimplePoiInfoStruct) parcel.readParcelable(SimplePoiInfoStruct.class.getClassLoader());
        this.mallShopPoiList = parcel.createTypedArrayList(MallShopPoiStruct.CREATOR);
        this.mainPoiDistance = parcel.readString();
        this.mainPoiHotDesc = parcel.readString();
        this.mainPoiClickEntry = (PoiEntryStruct) parcel.readParcelable(PoiEntryStruct.class.getClassLoader());
        this.mallType = parcel.readInt();
        this.music = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.style = parcel.readInt();
        this.extraInfo = (ExtraInfo) parcel.readParcelable(ExtraInfo.class.getClassLoader());
        this.syncData = (NearbySyncData) parcel.readParcelable(NearbySyncData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.cacheSource = numValueOf;
    }

    public PoiMallCardStruct(String str, SimplePoiInfoStruct simplePoiInfoStruct, List<MallShopPoiStruct> list, String str2, String str3, PoiEntryStruct poiEntryStruct, int i, UrlModel urlModel, int i2, ExtraInfo extraInfo) {
        this.mainPoiId = str;
        this.mainPoiInfo = simplePoiInfoStruct;
        this.mallShopPoiList = list;
        this.mainPoiDistance = str2;
        this.mainPoiHotDesc = str3;
        this.mainPoiClickEntry = poiEntryStruct;
        this.mallType = i;
        this.music = urlModel;
        this.style = i2;
        this.extraInfo = extraInfo;
        this.cacheSource = 0;
    }
}
