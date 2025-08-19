package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class FontSetting implements Serializable, Parcelable {
    public static final Parcelable.Creator<FontSetting> CREATOR = new C445510HSg(FontSetting.class);

    @SerializedName("font_color")
    public String fontColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.fontColor);
    }

    public FontSetting() {
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final void setFontColor(String str) {
        this.fontColor = str;
    }

    public FontSetting(Parcel parcel) {
        this.fontColor = parcel.readString();
    }
}
