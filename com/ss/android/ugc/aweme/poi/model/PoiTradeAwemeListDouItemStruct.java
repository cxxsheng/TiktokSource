package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTradeAwemeListDouItemStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiTradeAwemeListDouItemStruct> CREATOR = new C445510HSg(PoiTradeAwemeListDouItemStruct.class);

    @SerializedName("avg_price")
    public final Integer avgPrice;

    @SerializedName("backend_type_name")
    public final String backendTypeName;

    @SerializedName("biz_zone")
    public final String bizZone;

    @SerializedName("buy_button_text")
    public final String buyButtonText;

    @SerializedName("distance_text")
    public final String distance;

    @SerializedName("distance")
    public final Integer distance_m;

    @SerializedName("poi_head_img")
    public final UrlModel poiHeadImagedefault;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("poi_name")
    public final String poiName;

    @SerializedName("rank_text")
    public final String rankText;

    @SerializedName("recommend_score")
    public final String recommendScore;

    @SerializedName("quality_score_big_pic")
    public final UrlModel scoreBigIcon;

    @SerializedName("quality_score_small_pic")
    public final UrlModel scoreSmallIcon;

    public final PoiTradeAwemeListDouItemStruct copy(String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4, Integer num, String str5, Integer num2, UrlModel urlModel3, String str6, String str7, String str8) {
        return new PoiTradeAwemeListDouItemStruct(str, str2, urlModel, urlModel2, str3, str4, num, str5, num2, urlModel3, str6, str7, str8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTradeAwemeListDouItemStruct)) {
            return false;
        }
        PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct = (PoiTradeAwemeListDouItemStruct) obj;
        return Intrinsics.areEqual(this.poiId, poiTradeAwemeListDouItemStruct.poiId) && Intrinsics.areEqual(this.poiName, poiTradeAwemeListDouItemStruct.poiName) && Intrinsics.areEqual(this.scoreSmallIcon, poiTradeAwemeListDouItemStruct.scoreSmallIcon) && Intrinsics.areEqual(this.scoreBigIcon, poiTradeAwemeListDouItemStruct.scoreBigIcon) && Intrinsics.areEqual(this.backendTypeName, poiTradeAwemeListDouItemStruct.backendTypeName) && Intrinsics.areEqual(this.bizZone, poiTradeAwemeListDouItemStruct.bizZone) && Intrinsics.areEqual(this.avgPrice, poiTradeAwemeListDouItemStruct.avgPrice) && Intrinsics.areEqual(this.distance, poiTradeAwemeListDouItemStruct.distance) && Intrinsics.areEqual(this.distance_m, poiTradeAwemeListDouItemStruct.distance_m) && Intrinsics.areEqual(this.poiHeadImagedefault, poiTradeAwemeListDouItemStruct.poiHeadImagedefault) && Intrinsics.areEqual(this.rankText, poiTradeAwemeListDouItemStruct.rankText) && Intrinsics.areEqual(this.buyButtonText, poiTradeAwemeListDouItemStruct.buyButtonText) && Intrinsics.areEqual(this.recommendScore, poiTradeAwemeListDouItemStruct.recommendScore);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.scoreSmallIcon;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.scoreBigIcon;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str3 = this.backendTypeName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bizZone;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.avgPrice;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.distance;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.distance_m;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UrlModel urlModel3 = this.poiHeadImagedefault;
        int iHashCode10 = (iHashCode9 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        String str6 = this.rankText;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.buyButtonText;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.recommendScore;
        return iHashCode12 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "PoiTradeAwemeListDouItemStruct(poiId=" + this.poiId + ", poiName=" + this.poiName + ", scoreSmallIcon=" + this.scoreSmallIcon + ", scoreBigIcon=" + this.scoreBigIcon + ", backendTypeName=" + this.backendTypeName + ", bizZone=" + this.bizZone + ", avgPrice=" + this.avgPrice + ", distance=" + this.distance + ", distance_m=" + this.distance_m + ", poiHeadImagedefault=" + this.poiHeadImagedefault + ", rankText=" + this.rankText + ", buyButtonText=" + this.buyButtonText + ", recommendScore=" + this.recommendScore + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.poiId);
        parcel.writeString(this.poiName);
        parcel.writeParcelable(this.scoreSmallIcon, i);
        parcel.writeParcelable(this.scoreBigIcon, i);
        parcel.writeString(this.backendTypeName);
        parcel.writeString(this.bizZone);
        if (this.avgPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.avgPrice.intValue());
        }
        parcel.writeString(this.distance);
        if (this.distance_m == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.distance_m.intValue());
        }
        parcel.writeParcelable(this.poiHeadImagedefault, i);
        parcel.writeString(this.rankText);
        parcel.writeString(this.buyButtonText);
        parcel.writeString(this.recommendScore);
    }

    public final Integer getAvgPrice() {
        return this.avgPrice;
    }

    public final String getBackendTypeName() {
        return this.backendTypeName;
    }

    public final String getBizZone() {
        return this.bizZone;
    }

    public final String getBuyButtonText() {
        return this.buyButtonText;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final Integer getDistance_m() {
        return this.distance_m;
    }

    public final UrlModel getPoiHeadImagedefault() {
        return this.poiHeadImagedefault;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getRankText() {
        return this.rankText;
    }

    public final String getRecommendScore() {
        return this.recommendScore;
    }

    public final UrlModel getScoreBigIcon() {
        return this.scoreBigIcon;
    }

    public final UrlModel getScoreSmallIcon() {
        return this.scoreSmallIcon;
    }

    public PoiTradeAwemeListDouItemStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public PoiTradeAwemeListDouItemStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.poiId = parcel.readString();
        this.poiName = parcel.readString();
        this.scoreSmallIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.scoreBigIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backendTypeName = parcel.readString();
        this.bizZone = parcel.readString();
        if (parcel.readByte() == 0) {
            this.avgPrice = null;
        } else {
            this.avgPrice = Integer.valueOf(parcel.readInt());
        }
        this.distance = parcel.readString();
        if (parcel.readByte() == 0) {
            this.distance_m = null;
        } else {
            this.distance_m = Integer.valueOf(parcel.readInt());
        }
        this.poiHeadImagedefault = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.rankText = parcel.readString();
        this.buyButtonText = parcel.readString();
        this.recommendScore = parcel.readString();
    }

    public PoiTradeAwemeListDouItemStruct(String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4, Integer num, String str5, Integer num2, UrlModel urlModel3, String str6, String str7, String str8) {
        this.poiId = str;
        this.poiName = str2;
        this.scoreSmallIcon = urlModel;
        this.scoreBigIcon = urlModel2;
        this.backendTypeName = str3;
        this.bizZone = str4;
        this.avgPrice = num;
        this.distance = str5;
        this.distance_m = num2;
        this.poiHeadImagedefault = urlModel3;
        this.rankText = str6;
        this.buyButtonText = str7;
        this.recommendScore = str8;
    }
}
