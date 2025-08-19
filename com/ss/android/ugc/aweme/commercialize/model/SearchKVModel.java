package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class SearchKVModel implements Parcelable {
    public static final Parcelable.Creator<SearchKVModel> CREATOR = new C445510HSg(SearchKVModel.class);

    @SerializedName("key")
    public String a;

    @SerializedName("value")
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

    public SearchKVModel() {
    }

    public final String LIZ() {
        return this.b;
    }

    public SearchKVModel(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
