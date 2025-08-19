package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class VideoTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoTag> CREATOR = new C445510HSg(VideoTag.class);

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("url")
    public UrlModel iconUrl;

    @SerializedName("id")
    public int id;

    @SerializedName("left_right_padding")
    public int padding;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("tag_type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.fontColor);
        parcel.writeString(this.backgroundColor);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.padding);
        parcel.writeInt(this.type);
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public int getId() {
        return this.id;
    }

    public int getPadding() {
        return this.padding;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public VideoTag() {
        this.padding = 4;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setPadding(int i) {
        this.padding = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public VideoTag(Parcel parcel) {
        this.padding = 4;
        this.id = parcel.readInt();
        this.title = parcel.readString();
        this.fontColor = parcel.readString();
        this.backgroundColor = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.padding = parcel.readInt();
        this.type = parcel.readInt();
    }
}
