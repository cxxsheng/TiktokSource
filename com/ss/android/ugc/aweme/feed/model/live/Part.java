package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class Part implements Serializable, Parcelable {
    public static final Parcelable.Creator<Part> CREATOR = new C445510HSg(Part.class);

    @SerializedName("fontSize")
    public Integer fontSize;

    @SerializedName("interval")
    public Integer interval;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.fontSize == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.fontSize.intValue());
        }
        if (this.interval == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.interval.intValue());
        }
        parcel.writeString(this.text);
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final Integer getInterval() {
        return this.interval;
    }

    public final String getText() {
        return this.text;
    }

    public Part() {
        this.fontSize = 0;
        this.interval = 0;
    }

    public final void setFontSize(Integer num) {
        this.fontSize = num;
    }

    public final void setInterval(Integer num) {
        this.interval = num;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public Part(Parcel parcel) {
        this.fontSize = 0;
        this.interval = 0;
        if (parcel.readByte() == 0) {
            this.fontSize = null;
        } else {
            this.fontSize = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.interval = null;
        } else {
            this.interval = Integer.valueOf(parcel.readInt());
        }
        this.text = parcel.readString();
    }
}
