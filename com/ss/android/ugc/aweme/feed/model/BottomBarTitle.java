package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class BottomBarTitle implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarTitle> CREATOR = new C445510HSg(BottomBarTitle.class);

    @SerializedName("bold")
    public int bold;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("text")
    public String text;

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
    }

    public BottomBarTitle() {
    }

    public BottomBarTitle(Parcel parcel) {
        this.text = parcel.readString();
        this.fontSize = parcel.readInt();
        this.fontColor = parcel.readString();
        this.bold = parcel.readInt();
    }
}
