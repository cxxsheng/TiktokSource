package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NearbyHotRankPoiStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyHotRankPoiStruct> CREATOR = new C445510HSg(NearbyHotRankPoiStruct.class);

    @SerializedName("aweme_extension")
    public NearbyHotRankAwemeExtension awemeExtension;

    @SerializedName("current_page")
    public Integer currentIndex;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("hot_name")
    public final String hotName;

    @SerializedName("next_cursor")
    public final Integer nextCursor;

    @SerializedName("poi_icon")
    public final UrlModel poiIcon;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("poi_name")
    public final String poiName;

    @SerializedName("poi_scheme")
    public final String poiScheme;

    @SerializedName("poi_url")
    public final UrlModel poiUrl;

    @SerializedName("rank_info")
    public final RankInfoStruct rankInfo;

    @SerializedName("total_page_num")
    public Integer totalIndex;

    public final NearbyHotRankPoiStruct copy(UrlModel urlModel, String str, String str2, String str3, String str4, String str5, RankInfoStruct rankInfoStruct, Integer num, Integer num2, Integer num3, UrlModel urlModel2, NearbyHotRankAwemeExtension nearbyHotRankAwemeExtension) {
        return new NearbyHotRankPoiStruct(urlModel, str, str2, str3, str4, str5, rankInfoStruct, num, num2, num3, urlModel2, nearbyHotRankAwemeExtension);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "NearbyHotRankPoiStruct(poiUrl=" + this.poiUrl + ", poiName=" + this.poiName + ", hotName=" + this.hotName + ", poiScheme=" + this.poiScheme + ", poiId=" + this.poiId + ", extra=" + this.extra + ", rankInfo=" + this.rankInfo + ", currentIndex=" + this.currentIndex + ", totalIndex=" + this.totalIndex + ", nextCursor=" + this.nextCursor + ", poiIcon=" + this.poiIcon + ", awemeExtension=" + this.awemeExtension + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.poiUrl, i);
        parcel.writeString(this.poiName);
        parcel.writeString(this.hotName);
        parcel.writeString(this.poiScheme);
        parcel.writeString(this.poiId);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.rankInfo, i);
        if (this.currentIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.currentIndex.intValue());
        }
        if (this.totalIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.totalIndex.intValue());
        }
        if (this.nextCursor == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.nextCursor.intValue());
        }
        parcel.writeParcelable(this.poiIcon, i);
        parcel.writeParcelable(this.awemeExtension, i);
    }

    public final NearbyHotRankAwemeExtension getAwemeExtension() {
        return this.awemeExtension;
    }

    public final Integer getCurrentIndex() {
        return this.currentIndex;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getHotName() {
        return this.hotName;
    }

    public final Integer getNextCursor() {
        return this.nextCursor;
    }

    public final UrlModel getPoiIcon() {
        return this.poiIcon;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiScheme() {
        return this.poiScheme;
    }

    public final UrlModel getPoiUrl() {
        return this.poiUrl;
    }

    public final RankInfoStruct getRankInfo() {
        return this.rankInfo;
    }

    public final Integer getTotalIndex() {
        return this.totalIndex;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.poiName;
        if (str2 != null && str2.length() > 0 && (str = this.hotName) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public NearbyHotRankPoiStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        UrlModel urlModel = this.poiUrl;
        int iHashCode12 = 0;
        if (urlModel != null) {
            iHashCode = urlModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.poiName;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.hotName;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.poiScheme;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str4 = this.poiId;
        if (str4 != null) {
            iHashCode5 = str4.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str5 = this.extra;
        if (str5 != null) {
            iHashCode6 = str5.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        RankInfoStruct rankInfoStruct = this.rankInfo;
        if (rankInfoStruct != null) {
            iHashCode7 = rankInfoStruct.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        NearbyHotRankAwemeExtension nearbyHotRankAwemeExtension = this.awemeExtension;
        if (nearbyHotRankAwemeExtension != null) {
            iHashCode8 = nearbyHotRankAwemeExtension.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        Integer num = this.currentIndex;
        if (num != null) {
            iHashCode9 = num.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        Integer num2 = this.totalIndex;
        if (num2 != null) {
            iHashCode10 = num2.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        Integer num3 = this.nextCursor;
        if (num3 != null) {
            iHashCode11 = num3.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (i10 + iHashCode11) * 31;
        UrlModel urlModel2 = this.poiIcon;
        if (urlModel2 != null) {
            iHashCode12 = urlModel2.hashCode();
        }
        return i11 + iHashCode12;
    }

    public final void setAwemeExtension(NearbyHotRankAwemeExtension nearbyHotRankAwemeExtension) {
        this.awemeExtension = nearbyHotRankAwemeExtension;
    }

    public final void setCurrentIndex(Integer num) {
        this.currentIndex = num;
    }

    public final void setTotalIndex(Integer num) {
        this.totalIndex = num;
    }

    public final boolean lightEquals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(NearbyHotRankPoiStruct.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct");
        NearbyHotRankPoiStruct nearbyHotRankPoiStruct = (NearbyHotRankPoiStruct) obj;
        if (Intrinsics.areEqual(this.poiUrl, nearbyHotRankPoiStruct.poiUrl) && Intrinsics.areEqual(this.poiName, nearbyHotRankPoiStruct.poiName) && Intrinsics.areEqual(this.hotName, nearbyHotRankPoiStruct.hotName) && Intrinsics.areEqual(this.rankInfo, nearbyHotRankPoiStruct.rankInfo)) {
            return true;
        }
        return false;
    }

    public NearbyHotRankPoiStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
        this.poiUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.poiName = parcel.readString();
        this.hotName = parcel.readString();
        this.poiScheme = parcel.readString();
        this.poiId = parcel.readString();
        this.extra = parcel.readString();
        this.rankInfo = (RankInfoStruct) parcel.readParcelable(RankInfoStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.currentIndex = null;
        } else {
            this.currentIndex = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalIndex = null;
        } else {
            this.totalIndex = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.nextCursor = null;
        } else {
            this.nextCursor = Integer.valueOf(parcel.readInt());
        }
        this.poiIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.awemeExtension = (NearbyHotRankAwemeExtension) parcel.readParcelable(NearbyHotRankAwemeExtension.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(NearbyHotRankPoiStruct.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct");
        NearbyHotRankPoiStruct nearbyHotRankPoiStruct = (NearbyHotRankPoiStruct) obj;
        if (Intrinsics.areEqual(this.poiUrl, nearbyHotRankPoiStruct.poiUrl) && Intrinsics.areEqual(this.poiName, nearbyHotRankPoiStruct.poiName) && Intrinsics.areEqual(this.hotName, nearbyHotRankPoiStruct.hotName) && Intrinsics.areEqual(this.poiScheme, nearbyHotRankPoiStruct.poiScheme) && Intrinsics.areEqual(this.poiId, nearbyHotRankPoiStruct.poiId) && Intrinsics.areEqual(this.extra, nearbyHotRankPoiStruct.extra) && Intrinsics.areEqual(this.rankInfo, nearbyHotRankPoiStruct.rankInfo) && Intrinsics.areEqual(this.currentIndex, nearbyHotRankPoiStruct.currentIndex) && Intrinsics.areEqual(this.totalIndex, nearbyHotRankPoiStruct.totalIndex) && Intrinsics.areEqual(this.nextCursor, nearbyHotRankPoiStruct.nextCursor) && Intrinsics.areEqual(this.poiIcon, nearbyHotRankPoiStruct.poiIcon) && Intrinsics.areEqual(this.awemeExtension, nearbyHotRankPoiStruct.awemeExtension)) {
            return true;
        }
        return false;
    }

    public NearbyHotRankPoiStruct(UrlModel urlModel, String str, String str2, String str3, String str4, String str5, RankInfoStruct rankInfoStruct, Integer num, Integer num2, Integer num3, UrlModel urlModel2, NearbyHotRankAwemeExtension nearbyHotRankAwemeExtension) {
        this.poiUrl = urlModel;
        this.poiName = str;
        this.hotName = str2;
        this.poiScheme = str3;
        this.poiId = str4;
        this.extra = str5;
        this.rankInfo = rankInfoStruct;
        this.currentIndex = num;
        this.totalIndex = num2;
        this.nextCursor = num3;
        this.poiIcon = urlModel2;
        this.awemeExtension = nearbyHotRankAwemeExtension;
    }
}
