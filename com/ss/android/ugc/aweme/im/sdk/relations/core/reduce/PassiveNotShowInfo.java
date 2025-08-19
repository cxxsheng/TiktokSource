package com.ss.android.ugc.aweme.im.sdk.relations.core.reduce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes12.dex */
public final class PassiveNotShowInfo implements Parcelable {
    public static final Parcelable.Creator<PassiveNotShowInfo> CREATOR = new C445510HSg(PassiveNotShowInfo.class);

    @SerializedName("id")
    public final String a;

    @SerializedName("source")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public PassiveNotShowInfo() {
    }

    public PassiveNotShowInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
