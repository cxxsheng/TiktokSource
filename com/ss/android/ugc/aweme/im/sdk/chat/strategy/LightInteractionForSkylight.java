package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class LightInteractionForSkylight implements Parcelable {
    public static final Parcelable.Creator<LightInteractionForSkylight> CREATOR = new C445510HSg(LightInteractionForSkylight.class);

    @SerializedName("button_text")
    public final String a;

    @SerializedName("schema")
    public final String b;

    @SerializedName("btn_icon_url")
    public final String c;

    @SerializedName("btn_icon_url_dark")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public LightInteractionForSkylight() {
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public LightInteractionForSkylight(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
