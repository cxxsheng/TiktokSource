package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SearchAdVideoLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAdVideoLabel> CREATOR = new C445510HSg(SearchAdVideoLabel.class);

    @SerializedName("color")
    public String backgroundColor;

    @SerializedName("color_text")
    public String fontColor;

    @SerializedName("icon")
    public UrlModel iconUrl;

    @SerializedName("left_right_padding")
    public int padding;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.backgroundColor);
        parcel.writeString(this.text);
        parcel.writeString(this.fontColor);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.padding);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final String getText() {
        return this.text;
    }

    public SearchAdVideoLabel() {
        this.padding = 4;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setFontColor(String str) {
        this.fontColor = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public SearchAdVideoLabel(Parcel parcel) {
        this.padding = 4;
        this.backgroundColor = parcel.readString();
        this.text = parcel.readString();
        this.fontColor = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.padding = parcel.readInt();
    }
}
