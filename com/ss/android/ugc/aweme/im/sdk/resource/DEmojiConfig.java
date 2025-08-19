package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import X.InterfaceC1720860um1;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes29.dex */
public final class DEmojiConfig implements InterfaceC1720860um1, Parcelable {
    public static final Parcelable.Creator<DEmojiConfig> CREATOR = new C445510HSg(DEmojiConfig.class);

    @SerializedName("animate_name")
    public final String a;

    @SerializedName("animate_url")
    public final UrlModel b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeParcelable(this.b, i);
    }

    @Override // X.InterfaceC1720860um1
    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final UrlModel LIZJ() {
        return this.b;
    }

    public DEmojiConfig() {
        this.a = "";
    }

    public DEmojiConfig(Parcel parcel) {
        this.a = "";
        this.a = parcel.readString();
        this.b = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
