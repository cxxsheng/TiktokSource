package com.ss.android.ugc.aweme.emoji.smallemoji.online.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OnlineSmallEmojiResInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<OnlineSmallEmojiResInfo> CREATOR = new C445510HSg(OnlineSmallEmojiResInfo.class);

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("id")
    public long id;
    public String md5;

    @SerializedName("mini_cover")
    public String miniCover;
    public String picFileDirPath;
    public String resDirPath;

    @SerializedName("stickers")
    public List<OnlineSmallEmoji> stickers;

    @SerializedName("version")
    public long version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.version);
        parcel.writeString(this.miniCover);
        parcel.writeTypedList(this.stickers);
        parcel.writeString(this.md5);
        parcel.writeString(this.resDirPath);
        parcel.writeString(this.picFileDirPath);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final long getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getMiniCover() {
        return this.miniCover;
    }

    public final String getPicFileDirPath() {
        return this.picFileDirPath;
    }

    public final String getResDirPath() {
        return this.resDirPath;
    }

    public final List<OnlineSmallEmoji> getStickers() {
        return this.stickers;
    }

    public final long getVersion() {
        return this.version;
    }

    public OnlineSmallEmojiResInfo() {
        this.displayName = "";
        this.miniCover = "";
        this.md5 = "";
        this.resDirPath = "";
        this.picFileDirPath = "";
    }

    public final boolean isValid() {
        List<OnlineSmallEmoji> list = this.stickers;
        if (list == null || list.isEmpty() || this.md5.length() <= 0 || this.resDirPath.length() <= 0 || this.picFileDirPath.length() <= 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineSmallEmojiResInfo{md5=");
        sb.append(this.md5);
        sb.append(", resDirPath=");
        sb.append(this.resDirPath);
        sb.append(", picFilePath=");
        sb.append(this.picFileDirPath);
        sb.append(", stickers=");
        List<OnlineSmallEmoji> list = this.stickers;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setMiniCover(String str) {
        this.miniCover = str;
    }

    public final void setStickers(List<OnlineSmallEmoji> list) {
        this.stickers = list;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }

    public final void setPicFileDirPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.picFileDirPath = str;
    }

    public final void setResDirPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resDirPath = str;
    }

    public OnlineSmallEmojiResInfo(Parcel parcel) {
        this.displayName = "";
        this.miniCover = "";
        this.md5 = "";
        this.resDirPath = "";
        this.picFileDirPath = "";
        this.id = parcel.readLong();
        this.displayName = parcel.readString();
        this.version = parcel.readLong();
        this.miniCover = parcel.readString();
        this.stickers = parcel.createTypedArrayList(OnlineSmallEmoji.CREATOR);
        this.md5 = parcel.readString();
        this.resDirPath = parcel.readString();
        this.picFileDirPath = parcel.readString();
    }
}
