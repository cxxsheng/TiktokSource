package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes12.dex */
public final class PetElfTaskData implements Parcelable {
    public static final Parcelable.Creator<PetElfTaskData> CREATOR = new C445510HSg(PetElfTaskData.class);

    @SerializedName("desc")
    public final String a;

    @SerializedName("key")
    public final String b;

    @SerializedName("upgrade_exp")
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

    public PetElfTaskData() {
    }

    public PetElfTaskData(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
    }
}
