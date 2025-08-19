package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class LongVideoTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<LongVideoTag> CREATOR = new C445510HSg(LongVideoTag.class);

    @SerializedName("tag_bg_img")
    public String tagBgImg;

    @SerializedName("tag_word")
    public String tagWord;

    @SerializedName("tag_word_color")
    public String tagWordColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tagWord);
        parcel.writeString(this.tagBgImg);
        parcel.writeString(this.tagWordColor);
    }

    public final String getTagBgImg() {
        return this.tagBgImg;
    }

    public final String getTagWord() {
        return this.tagWord;
    }

    public final String getTagWordColor() {
        return this.tagWordColor;
    }

    public LongVideoTag() {
        this.tagWord = "";
        this.tagBgImg = "";
        this.tagWordColor = "";
    }

    public final void setTagBgImg(String str) {
        this.tagBgImg = str;
    }

    public final void setTagWord(String str) {
        this.tagWord = str;
    }

    public final void setTagWordColor(String str) {
        this.tagWordColor = str;
    }

    public LongVideoTag(Parcel parcel) {
        this.tagWord = "";
        this.tagBgImg = "";
        this.tagWordColor = "";
        this.tagWord = parcel.readString();
        this.tagBgImg = parcel.readString();
        this.tagWordColor = parcel.readString();
    }
}
