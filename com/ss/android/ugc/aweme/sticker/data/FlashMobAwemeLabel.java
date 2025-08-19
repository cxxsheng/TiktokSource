package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class FlashMobAwemeLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<FlashMobAwemeLabel> CREATOR = new C445510HSg(FlashMobAwemeLabel.class);

    @SerializedName("background")
    public String backgroundColor;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("label_color")
    public String labelTextColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.labelText);
        parcel.writeString(this.labelTextColor);
        parcel.writeString(this.backgroundColor);
    }

    public FlashMobAwemeLabel() {
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final String getLabelTextColor() {
        return this.labelTextColor;
    }

    public final boolean isCorrect() {
        String str = this.labelText;
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setLabelTextColor(String str) {
        this.labelTextColor = str;
    }

    public FlashMobAwemeLabel(Parcel parcel) {
        this.labelText = parcel.readString();
        this.labelTextColor = parcel.readString();
        this.backgroundColor = parcel.readString();
    }
}
