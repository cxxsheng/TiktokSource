package com.ss.android.ugc.aweme.collect_aweme;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.collect_aweme.AVCollectAwemeModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AVCollectAwemeModel implements Parcelable {
    public static final Parcelable.Creator<AVCollectAwemeModel> CREATOR = new Parcelable.Creator<AVCollectAwemeModel>() { // from class: X.0Bjl
        @Override // android.os.Parcelable.Creator
        public final AVCollectAwemeModel[] newArray(int i) {
            return new AVCollectAwemeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVCollectAwemeModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            UrlModel urlModel2 = (UrlModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AVCollectAwemeModel(string, string2, string3, urlModel, urlModel2, lValueOf, string4, z, parcel.readString(), (Bitmap) parcel.readParcelable(AVCollectAwemeModel.class.getClassLoader()), parcel.readString());
        }
    };
    public String aid;
    public String cover;
    public Bitmap coverBitmap;
    public boolean hasShow;
    public String hintText;
    public String musicId;
    public Long saveMillisecond;
    public UrlModel stickerIcon;
    public String stickerId;
    public String stickerName;
    public UrlModel videoCover;

    public final AVCollectAwemeModel copy(String str, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, Long l, String str4, boolean z, String str5, Bitmap bitmap, String str6) {
        return new AVCollectAwemeModel(str, str2, str3, urlModel, urlModel2, l, str4, z, str5, bitmap, str6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVCollectAwemeModel)) {
            return false;
        }
        AVCollectAwemeModel aVCollectAwemeModel = (AVCollectAwemeModel) obj;
        return Intrinsics.areEqual(this.aid, aVCollectAwemeModel.aid) && Intrinsics.areEqual(this.stickerId, aVCollectAwemeModel.stickerId) && Intrinsics.areEqual(this.musicId, aVCollectAwemeModel.musicId) && Intrinsics.areEqual(this.stickerIcon, aVCollectAwemeModel.stickerIcon) && Intrinsics.areEqual(this.videoCover, aVCollectAwemeModel.videoCover) && Intrinsics.areEqual(this.saveMillisecond, aVCollectAwemeModel.saveMillisecond) && Intrinsics.areEqual(this.stickerName, aVCollectAwemeModel.stickerName) && this.hasShow == aVCollectAwemeModel.hasShow && Intrinsics.areEqual(this.cover, aVCollectAwemeModel.cover) && Intrinsics.areEqual(this.coverBitmap, aVCollectAwemeModel.coverBitmap) && Intrinsics.areEqual(this.hintText, aVCollectAwemeModel.hintText);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stickerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.musicId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.stickerIcon;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.videoCover;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Long l = this.saveMillisecond;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.stickerName;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.hasShow ? 1231 : 1237)) * 31;
        String str5 = this.cover;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bitmap bitmap = this.coverBitmap;
        int iHashCode9 = (iHashCode8 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str6 = this.hintText;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "AVCollectAwemeModel(aid=" + this.aid + ", stickerId=" + this.stickerId + ", musicId=" + this.musicId + ", stickerIcon=" + this.stickerIcon + ", videoCover=" + this.videoCover + ", saveMillisecond=" + this.saveMillisecond + ", stickerName=" + this.stickerName + ", hasShow=" + this.hasShow + ", cover=" + this.cover + ", coverBitmap=" + this.coverBitmap + ", hintText=" + this.hintText + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aid);
        dest.writeString(this.stickerId);
        dest.writeString(this.musicId);
        dest.writeSerializable(this.stickerIcon);
        dest.writeSerializable(this.videoCover);
        Long l = this.saveMillisecond;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.stickerName);
        dest.writeInt(this.hasShow ? 1 : 0);
        dest.writeString(this.cover);
        dest.writeParcelable(this.coverBitmap, i);
        dest.writeString(this.hintText);
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getCover() {
        return this.cover;
    }

    public final Bitmap getCoverBitmap() {
        return this.coverBitmap;
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final Long getSaveMillisecond() {
        return this.saveMillisecond;
    }

    public final UrlModel getStickerIcon() {
        return this.stickerIcon;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public final UrlModel getVideoCover() {
        return this.videoCover;
    }

    public AVCollectAwemeModel() {
        this(null, null, null, null, null, null, null, false, null, null, null);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setCoverBitmap(Bitmap bitmap) {
        this.coverBitmap = bitmap;
    }

    public final void setHasShow(boolean z) {
        this.hasShow = z;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setSaveMillisecond(Long l) {
        this.saveMillisecond = l;
    }

    public final void setStickerIcon(UrlModel urlModel) {
        this.stickerIcon = urlModel;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setStickerName(String str) {
        this.stickerName = str;
    }

    public final void setVideoCover(UrlModel urlModel) {
        this.videoCover = urlModel;
    }

    public AVCollectAwemeModel(String str, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, Long l, String str4, boolean z, String str5, Bitmap bitmap, String str6) {
        this.aid = str;
        this.stickerId = str2;
        this.musicId = str3;
        this.stickerIcon = urlModel;
        this.videoCover = urlModel2;
        this.saveMillisecond = l;
        this.stickerName = str4;
        this.hasShow = z;
        this.cover = str5;
        this.coverBitmap = bitmap;
        this.hintText = str6;
    }
}
