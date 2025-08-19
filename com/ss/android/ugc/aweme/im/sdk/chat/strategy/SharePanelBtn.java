package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class SharePanelBtn implements Parcelable {
    public static final Parcelable.Creator<SharePanelBtn> CREATOR = new C445510HSg(SharePanelBtn.class);

    @SerializedName("key")
    public String a;

    @SerializedName("light_icon_url")
    public String b;

    @SerializedName("dark_icon_url")
    public String c;

    @SerializedName("text")
    public String d;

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

    public SharePanelBtn() {
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.d;
    }

    public final String getKey() {
        return this.a;
    }

    public final void LIZLLL(String str) {
        this.a = str;
    }

    public SharePanelBtn(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
