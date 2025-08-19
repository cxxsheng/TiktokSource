package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenAlbumInfo> CREATOR = new C445510HSg(TeenAlbumInfo.class);

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("cover_auto_gen")
    public final UrlModel autoGenCover;

    @SerializedName("clip_cover")
    public final UrlModel clipCover;

    @SerializedName("collect_status")
    public Integer collectStatus;

    @SerializedName("cover_url")
    public final UrlModel coverUrlModel;

    @SerializedName("cover_dynamic")
    public final UrlModel dynamicCover;

    @SerializedName("fake_album_type")
    public final int fakeAlbumType;

    @SerializedName("icon")
    public final IconStruct icon;

    @SerializedName("ip_extra")
    public final IPExtraInfo ipExtraInfo;

    @SerializedName("orientation")
    public final Integer orientation;

    @SerializedName("page_token")
    public String pageToken;

    @SerializedName("source")
    public final Integer source;

    @SerializedName("status")
    public TeenAlbumStatus status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenAlbumInfo copy(String str, String str2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, TeenAlbumStatus teenAlbumStatus, Integer num, IconStruct iconStruct, Integer num2, Integer num3, IPExtraInfo iPExtraInfo, int i, UrlModel urlModel4, String str3) {
        return new TeenAlbumInfo(str, str2, urlModel, urlModel2, urlModel3, teenAlbumStatus, num, iconStruct, num2, num3, iPExtraInfo, i, urlModel4, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAlbumInfo)) {
            return false;
        }
        TeenAlbumInfo teenAlbumInfo = (TeenAlbumInfo) obj;
        return Intrinsics.areEqual(this.albumId, teenAlbumInfo.albumId) && Intrinsics.areEqual(this.title, teenAlbumInfo.title) && Intrinsics.areEqual(this.coverUrlModel, teenAlbumInfo.coverUrlModel) && Intrinsics.areEqual(this.autoGenCover, teenAlbumInfo.autoGenCover) && Intrinsics.areEqual(this.dynamicCover, teenAlbumInfo.dynamicCover) && Intrinsics.areEqual(this.status, teenAlbumInfo.status) && Intrinsics.areEqual(this.orientation, teenAlbumInfo.orientation) && Intrinsics.areEqual(this.icon, teenAlbumInfo.icon) && Intrinsics.areEqual(this.source, teenAlbumInfo.source) && Intrinsics.areEqual(this.collectStatus, teenAlbumInfo.collectStatus) && Intrinsics.areEqual(this.ipExtraInfo, teenAlbumInfo.ipExtraInfo) && this.fakeAlbumType == teenAlbumInfo.fakeAlbumType && Intrinsics.areEqual(this.clipCover, teenAlbumInfo.clipCover) && Intrinsics.areEqual(this.pageToken, teenAlbumInfo.pageToken);
    }

    public int hashCode() {
        String str = this.albumId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.coverUrlModel;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.autoGenCover;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.dynamicCover;
        int iHashCode5 = (iHashCode4 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        TeenAlbumStatus teenAlbumStatus = this.status;
        int iHashCode6 = (iHashCode5 + (teenAlbumStatus == null ? 0 : teenAlbumStatus.hashCode())) * 31;
        Integer num = this.orientation;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        IconStruct iconStruct = this.icon;
        int iHashCode8 = (iHashCode7 + (iconStruct == null ? 0 : iconStruct.hashCode())) * 31;
        Integer num2 = this.source;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.collectStatus;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        IPExtraInfo iPExtraInfo = this.ipExtraInfo;
        int iHashCode11 = (((iHashCode10 + (iPExtraInfo == null ? 0 : iPExtraInfo.hashCode())) * 31) + this.fakeAlbumType) * 31;
        UrlModel urlModel4 = this.clipCover;
        int iHashCode12 = (iHashCode11 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
        String str3 = this.pageToken;
        return iHashCode12 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TeenAlbumInfo(albumId=" + this.albumId + ", title=" + this.title + ", coverUrlModel=" + this.coverUrlModel + ", autoGenCover=" + this.autoGenCover + ", dynamicCover=" + this.dynamicCover + ", status=" + this.status + ", orientation=" + this.orientation + ", icon=" + this.icon + ", source=" + this.source + ", collectStatus=" + this.collectStatus + ", ipExtraInfo=" + this.ipExtraInfo + ", fakeAlbumType=" + this.fakeAlbumType + ", clipCover=" + this.clipCover + ", pageToken=" + this.pageToken + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.albumId);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.coverUrlModel, i);
        parcel.writeParcelable(this.autoGenCover, i);
        parcel.writeParcelable(this.dynamicCover, i);
        parcel.writeParcelable(this.status, i);
        if (this.orientation == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.orientation.intValue());
        }
        parcel.writeParcelable(this.icon, i);
        if (this.source == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.source.intValue());
        }
        if (this.collectStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.collectStatus.intValue());
        }
        parcel.writeParcelable(this.ipExtraInfo, i);
        parcel.writeInt(this.fakeAlbumType);
        parcel.writeParcelable(this.clipCover, i);
        parcel.writeString(this.pageToken);
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final UrlModel getAutoGenCover() {
        return this.autoGenCover;
    }

    public final UrlModel getClipCover() {
        return this.clipCover;
    }

    public final Integer getCollectStatus() {
        return this.collectStatus;
    }

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public final int getFakeAlbumType() {
        return this.fakeAlbumType;
    }

    public final IconStruct getIcon() {
        return this.icon;
    }

    public final IPExtraInfo getIpExtraInfo() {
        return this.ipExtraInfo;
    }

    public final Integer getOrientation() {
        return this.orientation;
    }

    public final String getPageToken() {
        return this.pageToken;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final TeenAlbumStatus getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenAlbumInfo() {
        this("", "", null, null, null, null, 0, null, 0, 0, null, 0, null, null);
    }

    public final void setCollectStatus(Integer num) {
        this.collectStatus = num;
    }

    public final void setPageToken(String str) {
        this.pageToken = str;
    }

    public final void setStatus(TeenAlbumStatus teenAlbumStatus) {
        this.status = teenAlbumStatus;
    }

    public TeenAlbumInfo(Parcel parcel) {
        this("", "", null, null, null, null, 0, null, 0, 0, null, 0, null, null);
        this.albumId = parcel.readString();
        this.title = parcel.readString();
        this.coverUrlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.autoGenCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dynamicCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.status = (TeenAlbumStatus) parcel.readParcelable(TeenAlbumStatus.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.orientation = null;
        } else {
            this.orientation = Integer.valueOf(parcel.readInt());
        }
        this.icon = (IconStruct) parcel.readParcelable(IconStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.source = null;
        } else {
            this.source = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.collectStatus = null;
        } else {
            this.collectStatus = Integer.valueOf(parcel.readInt());
        }
        this.ipExtraInfo = (IPExtraInfo) parcel.readParcelable(IPExtraInfo.class.getClassLoader());
        this.fakeAlbumType = parcel.readInt();
        this.clipCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.pageToken = parcel.readString();
    }

    public TeenAlbumInfo(String str, String str2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, TeenAlbumStatus teenAlbumStatus, Integer num, IconStruct iconStruct, Integer num2, Integer num3, IPExtraInfo iPExtraInfo, int i, UrlModel urlModel4, String str3) {
        this.albumId = str;
        this.title = str2;
        this.coverUrlModel = urlModel;
        this.autoGenCover = urlModel2;
        this.dynamicCover = urlModel3;
        this.status = teenAlbumStatus;
        this.orientation = num;
        this.icon = iconStruct;
        this.source = num2;
        this.collectStatus = num3;
        this.ipExtraInfo = iPExtraInfo;
        this.fakeAlbumType = i;
        this.clipCover = urlModel4;
        this.pageToken = str3;
    }
}
