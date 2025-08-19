package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class SortButtonConfig implements Parcelable {
    public static final Parcelable.Creator<SortButtonConfig> CREATOR = new C445510HSg(SortButtonConfig.class);

    @SerializedName("name")
    public String a;

    @SerializedName("overflow_policy")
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

    public SortButtonConfig() {
    }

    public final String LIZ() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public SortButtonConfig(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
