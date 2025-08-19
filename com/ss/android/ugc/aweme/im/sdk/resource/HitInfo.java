package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class HitInfo implements Parcelable {
    public static final Parcelable.Creator<HitInfo> CREATOR = new C445510HSg(HitInfo.class);

    @SerializedName("resource")
    public String a;

    @SerializedName("fans_resource")
    public String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public HitInfo() {
    }

    public final String LIZ() {
        return this.a;
    }

    public HitInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
