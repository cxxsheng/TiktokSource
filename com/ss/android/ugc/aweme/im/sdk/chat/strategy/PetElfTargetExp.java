package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class PetElfTargetExp implements Parcelable {
    public static final Parcelable.Creator<PetElfTargetExp> CREATOR = new C445510HSg(PetElfTargetExp.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("target_exp")
    public final String b;

    @SerializedName("exp_url")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    public PetElfTargetExp() {
    }

    public final String LIZ() {
        return this.b;
    }

    public PetElfTargetExp(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
    }
}
