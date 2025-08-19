package com.ss.android.ugc.aweme.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class CreateTimeConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<CreateTimeConfig> CREATOR = new C445510HSg(CreateTimeConfig.class);

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("position")
    public Integer position;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.fontColor);
        if (this.position == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.position.intValue());
        }
    }

    public CreateTimeConfig() {
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final void setFontColor(String str) {
        this.fontColor = str;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public CreateTimeConfig(Parcel parcel) {
        Integer numValueOf;
        this.fontColor = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.position = numValueOf;
    }
}
