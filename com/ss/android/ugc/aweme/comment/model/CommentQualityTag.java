package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class CommentQualityTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentQualityTag> CREATOR = new C445510HSg(CommentQualityTag.class);

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("type")
    public final Integer tagType;

    @SerializedName("dark_uri")
    public final String tagUriDark;

    @SerializedName("light_uri")
    public final String tagUriLight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.tagType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.tagType.intValue());
        }
        parcel.writeString(this.tagUriDark);
        parcel.writeString(this.tagUriLight);
        parcel.writeString(this.jumpUrl);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Integer getTagType() {
        return this.tagType;
    }

    public final String getTagUriDark() {
        return this.tagUriDark;
    }

    public final String getTagUriLight() {
        return this.tagUriLight;
    }

    public CommentQualityTag() {
        this(null, null, null, null);
    }

    public final CommentQualityTag deepClone() {
        return new CommentQualityTag(this.tagType, this.tagUriDark, this.tagUriLight, this.jumpUrl);
    }

    public CommentQualityTag(Integer num) {
        this(num, null, null, null);
    }

    public CommentQualityTag(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.tagType = numValueOf;
        this.tagUriDark = parcel.readString();
        this.tagUriLight = parcel.readString();
        this.jumpUrl = parcel.readString();
    }

    public CommentQualityTag(Integer num, String str) {
        this(num, str, null, null);
    }

    public CommentQualityTag(Integer num, String str, String str2) {
        this(num, str, str2, null);
    }

    public CommentQualityTag(Integer num, String str, String str2, String str3) {
        this.tagType = num;
        this.tagUriDark = str;
        this.tagUriLight = str2;
        this.jumpUrl = str3;
    }
}
