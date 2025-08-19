package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class SortPlaceHolder implements Parcelable {
    public static final Parcelable.Creator<SortPlaceHolder> CREATOR = new C445510HSg(SortPlaceHolder.class);

    @SerializedName("sort_key")
    public String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }

    public SortPlaceHolder() {
    }

    public final String LIZ() {
        return this.a;
    }

    public SortPlaceHolder(Parcel parcel) {
        this.a = parcel.readString();
    }
}
