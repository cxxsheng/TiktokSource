package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class BottomBarContent implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarContent> CREATOR = new C445510HSg(BottomBarContent.class);

    @SerializedName("bold")
    public int bold;

    @SerializedName("ellipsis")
    public int ellipsis;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("font_family")
    public int fontFamily;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("text")
    public String text;

    @SerializedName("truncate")
    public int truncate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.fontSize);
        parcel.writeString(this.fontColor);
        parcel.writeInt(this.bold);
        parcel.writeInt(this.truncate);
        parcel.writeInt(this.ellipsis);
        parcel.writeInt(this.fontFamily);
    }

    public BottomBarContent() {
        this.truncate = -1;
    }

    public BottomBarContent(Parcel parcel) {
        this.truncate = -1;
        this.text = parcel.readString();
        this.fontSize = parcel.readInt();
        this.fontColor = parcel.readString();
        this.bold = parcel.readInt();
        this.truncate = parcel.readInt();
        this.ellipsis = parcel.readInt();
        this.fontFamily = parcel.readInt();
    }
}
