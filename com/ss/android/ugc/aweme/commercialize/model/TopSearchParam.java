package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class TopSearchParam implements Serializable, Parcelable {
    public static final Parcelable.Creator<TopSearchParam> CREATOR = new C445510HSg(TopSearchParam.class);

    @SerializedName("bg_alpha")
    public Float bgAlpha;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        if (this.bgAlpha == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.bgAlpha.floatValue());
        }
    }

    public TopSearchParam() {
    }

    public final Float getBgAlpha() {
        return this.bgAlpha;
    }

    public final String getText() {
        return this.text;
    }

    public final void setBgAlpha(Float f) {
        this.bgAlpha = f;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public TopSearchParam(Parcel parcel) {
        Float fValueOf;
        this.text = parcel.readString();
        if (parcel.readByte() == 0) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(parcel.readFloat());
        }
        this.bgAlpha = fValueOf;
    }
}
