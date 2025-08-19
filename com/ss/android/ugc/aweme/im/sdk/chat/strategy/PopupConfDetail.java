package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class PopupConfDetail implements Parcelable {
    public static final Parcelable.Creator<PopupConfDetail> CREATOR = new C445510HSg(PopupConfDetail.class);

    @SerializedName("btn_icon_url")
    public final String a;

    @SerializedName("button_text")
    public final String b;

    @SerializedName("btn_icon_url_dark")
    public final String c;

    @SerializedName("schema")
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

    public PopupConfDetail() {
    }

    public PopupConfDetail(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
