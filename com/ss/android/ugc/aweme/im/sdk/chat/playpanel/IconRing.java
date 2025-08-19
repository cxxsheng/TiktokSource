package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class IconRing implements Serializable, Parcelable {
    public static final Parcelable.Creator<IconRing> CREATOR = new C445510HSg(IconRing.class);

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("color")
    public String color;

    @SerializedName("progress")
    public Integer progress;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.color);
        parcel.writeString(this.backgroundColor);
        if (this.progress == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.progress.intValue());
        }
    }

    public IconRing() {
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getColor() {
        return this.color;
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setProgress(Integer num) {
        this.progress = num;
    }

    public IconRing(Parcel parcel) {
        Integer numValueOf;
        this.color = parcel.readString();
        this.backgroundColor = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.progress = numValueOf;
    }
}
