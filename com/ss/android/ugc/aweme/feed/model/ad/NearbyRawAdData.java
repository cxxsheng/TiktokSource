package com.ss.android.ugc.aweme.feed.model.ad;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NearbyRawAdData implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyRawAdData> CREATOR = new C445510HSg(NearbyRawAdData.class);

    @SerializedName("label")
    public AwemeTextLabelModel adLabel;

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("click_track_url_list")
    public List<String> clickTrackUrlList;

    @SerializedName("id")
    public long creativeId;

    @SerializedName("source")
    public String gameName;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("player_num")
    public String playNum;

    @SerializedName("show_label")
    public Boolean showLabel;

    @SerializedName("track_url_list")
    public List<String> trackUrlList;

    @SerializedName("image_info")
    public UrlModel urlModel;

    public NearbyRawAdData(Parcel parcel) {
        Boolean boolValueOf;
        this.creativeId = parcel.readLong();
        this.gameName = parcel.readString();
        this.mpUrl = parcel.readString();
        this.adLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.logExtra = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.showLabel = boolValueOf;
        this.playNum = parcel.readString();
        this.urlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarUrl = parcel.readString();
        this.trackUrlList = parcel.createStringArrayList();
        this.clickTrackUrlList = parcel.createStringArrayList();
    }

    public final NearbyRawAdData copy(long j, String str, String str2, AwemeTextLabelModel awemeTextLabelModel, String str3, Boolean bool, String str4, UrlModel urlModel, String str5, List<String> list, List<String> list2) {
        return new NearbyRawAdData(j, str, str2, awemeTextLabelModel, str3, bool, str4, urlModel, str5, list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyRawAdData)) {
            return false;
        }
        NearbyRawAdData nearbyRawAdData = (NearbyRawAdData) obj;
        return this.creativeId == nearbyRawAdData.creativeId && Intrinsics.areEqual(this.gameName, nearbyRawAdData.gameName) && Intrinsics.areEqual(this.mpUrl, nearbyRawAdData.mpUrl) && Intrinsics.areEqual(this.adLabel, nearbyRawAdData.adLabel) && Intrinsics.areEqual(this.logExtra, nearbyRawAdData.logExtra) && Intrinsics.areEqual(this.showLabel, nearbyRawAdData.showLabel) && Intrinsics.areEqual(this.playNum, nearbyRawAdData.playNum) && Intrinsics.areEqual(this.urlModel, nearbyRawAdData.urlModel) && Intrinsics.areEqual(this.avatarUrl, nearbyRawAdData.avatarUrl) && Intrinsics.areEqual(this.trackUrlList, nearbyRawAdData.trackUrlList) && Intrinsics.areEqual(this.clickTrackUrlList, nearbyRawAdData.clickTrackUrlList);
    }

    public int hashCode() {
        long j = this.creativeId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.gameName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AwemeTextLabelModel awemeTextLabelModel = this.adLabel;
        int iHashCode3 = (iHashCode2 + (awemeTextLabelModel == null ? 0 : awemeTextLabelModel.hashCode())) * 31;
        String str3 = this.logExtra;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.showLabel;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.playNum;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlModel urlModel = this.urlModel;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.avatarUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.trackUrlList;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.clickTrackUrlList;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "NearbyRawAdData(creativeId=" + this.creativeId + ", gameName=" + this.gameName + ", mpUrl=" + this.mpUrl + ", adLabel=" + this.adLabel + ", logExtra=" + this.logExtra + ", showLabel=" + this.showLabel + ", playNum=" + this.playNum + ", urlModel=" + this.urlModel + ", avatarUrl=" + this.avatarUrl + ", trackUrlList=" + this.trackUrlList + ", clickTrackUrlList=" + this.clickTrackUrlList + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeLong(this.creativeId);
        parcel.writeString(this.gameName);
        parcel.writeString(this.mpUrl);
        parcel.writeParcelable(this.adLabel, i);
        parcel.writeString(this.logExtra);
        if (this.showLabel == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.showLabel.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.playNum);
        parcel.writeParcelable(this.urlModel, i);
        parcel.writeString(this.avatarUrl);
        parcel.writeStringList(this.trackUrlList);
        parcel.writeStringList(this.clickTrackUrlList);
    }

    public final AwemeTextLabelModel getAdLabel() {
        return this.adLabel;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final List<String> getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final long getCreativeId() {
        return this.creativeId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final String getPlayNum() {
        return this.playNum;
    }

    public final Boolean getShowLabel() {
        return this.showLabel;
    }

    public final List<String> getTrackUrlList() {
        return this.trackUrlList;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public final void setAdLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.adLabel = awemeTextLabelModel;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setClickTrackUrlList(List<String> list) {
        this.clickTrackUrlList = list;
    }

    public final void setCreativeId(long j) {
        this.creativeId = j;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public final void setPlayNum(String str) {
        this.playNum = str;
    }

    public final void setShowLabel(Boolean bool) {
        this.showLabel = bool;
    }

    public final void setTrackUrlList(List<String> list) {
        this.trackUrlList = list;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.urlModel = urlModel;
    }

    public NearbyRawAdData(long j, String str, String str2, AwemeTextLabelModel awemeTextLabelModel, String str3, Boolean bool, String str4, UrlModel urlModel, String str5, List<String> list, List<String> list2) {
        this.creativeId = j;
        this.gameName = str;
        this.mpUrl = str2;
        this.adLabel = awemeTextLabelModel;
        this.logExtra = str3;
        this.showLabel = bool;
        this.playNum = str4;
        this.urlModel = urlModel;
        this.avatarUrl = str5;
        this.trackUrlList = list;
        this.clickTrackUrlList = list2;
    }
}
