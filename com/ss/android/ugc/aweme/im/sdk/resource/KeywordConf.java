package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class KeywordConf implements Parcelable {
    public static final Parcelable.Creator<KeywordConf> CREATOR = new C445510HSg(KeywordConf.class);

    @SerializedName("rule")
    public String a;

    @SerializedName("hit")
    public HitInfo b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeParcelable(this.b, i);
    }

    public KeywordConf() {
    }

    public final HitInfo LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public KeywordConf(Parcel parcel) {
        this.a = parcel.readString();
        this.b = (HitInfo) parcel.readParcelable(HitInfo.class.getClassLoader());
    }
}
