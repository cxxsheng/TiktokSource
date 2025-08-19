package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class MusicTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicTag> CREATOR = new C445510HSg(MusicTag.class);

    @SerializedName("tag_border_color")
    public String tagBorderColor;

    @SerializedName("tag_border_light_color")
    public String tagBorderColorLight;

    @SerializedName("tag_color")
    public String tagColor;

    @SerializedName("tag_light_color")
    public String tagColorLight;

    @SerializedName("tag_title")
    public String tagTitle;

    @SerializedName("tag_title_color")
    public String tagTitleColor;

    @SerializedName("tag_title_light_color")
    public String tagTitleColorLight;

    @SerializedName("tag_type")
    public String tagType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tagColor);
        parcel.writeString(this.tagTitleColor);
        parcel.writeString(this.tagTitle);
        parcel.writeString(this.tagBorderColor);
        parcel.writeString(this.tagType);
        parcel.writeString(this.tagColorLight);
        parcel.writeString(this.tagTitleColorLight);
        parcel.writeString(this.tagBorderColorLight);
    }

    public MusicTag() {
    }

    public final String getTagBorderColor() {
        return this.tagBorderColor;
    }

    public final String getTagBorderColorLight() {
        return this.tagBorderColorLight;
    }

    public final String getTagColor() {
        return this.tagColor;
    }

    public final String getTagColorLight() {
        return this.tagColorLight;
    }

    public final String getTagTitle() {
        return this.tagTitle;
    }

    public final String getTagTitleColor() {
        return this.tagTitleColor;
    }

    public final String getTagTitleColorLight() {
        return this.tagTitleColorLight;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final void setTagBorderColor(String str) {
        this.tagBorderColor = str;
    }

    public final void setTagBorderColorLight(String str) {
        this.tagBorderColorLight = str;
    }

    public final void setTagColor(String str) {
        this.tagColor = str;
    }

    public final void setTagColorLight(String str) {
        this.tagColorLight = str;
    }

    public final void setTagTitle(String str) {
        this.tagTitle = str;
    }

    public final void setTagTitleColor(String str) {
        this.tagTitleColor = str;
    }

    public final void setTagTitleColorLight(String str) {
        this.tagTitleColorLight = str;
    }

    public final void setTagType(String str) {
        this.tagType = str;
    }

    public MusicTag(Parcel parcel) {
        this.tagColor = parcel.readString();
        this.tagTitleColor = parcel.readString();
        this.tagTitle = parcel.readString();
        this.tagBorderColor = parcel.readString();
        this.tagType = parcel.readString();
        this.tagColorLight = parcel.readString();
        this.tagTitleColorLight = parcel.readString();
        this.tagBorderColorLight = parcel.readString();
    }
}
