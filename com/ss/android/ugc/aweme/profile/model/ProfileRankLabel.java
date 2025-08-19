package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class ProfileRankLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileRankLabel> CREATOR = new C445510HSg(ProfileRankLabel.class);

    @SerializedName("bg_color_end")
    public String bgColorEnd;

    @SerializedName("bg_color_start")
    public String bgColorStart;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("rank_schema")
    public String schema;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color_end")
    public String textColorEnd;

    @SerializedName("text_color_start")
    public String textColorStart;

    @SerializedName("rank_type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.textColorStart);
        parcel.writeString(this.textColorEnd);
        parcel.writeString(this.bgColorStart);
        parcel.writeString(this.bgColorEnd);
        parcel.writeString(this.schema);
        parcel.writeInt(this.type);
    }

    public ProfileRankLabel() {
    }

    public final String getBgColorEnd() {
        return this.bgColorEnd;
    }

    public final String getBgColorStart() {
        return this.bgColorStart;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColorEnd() {
        return this.textColorEnd;
    }

    public final String getTextColorStart() {
        return this.textColorStart;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBgColorEnd(String str) {
        this.bgColorEnd = str;
    }

    public final void setBgColorStart(String str) {
        this.bgColorStart = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColorEnd(String str) {
        this.textColorEnd = str;
    }

    public final void setTextColorStart(String str) {
        this.textColorStart = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public ProfileRankLabel(Parcel parcel) {
        this.text = parcel.readString();
        this.iconUrl = parcel.readString();
        this.textColorStart = parcel.readString();
        this.textColorEnd = parcel.readString();
        this.bgColorStart = parcel.readString();
        this.bgColorEnd = parcel.readString();
        this.schema = parcel.readString();
        this.type = parcel.readInt();
    }
}
