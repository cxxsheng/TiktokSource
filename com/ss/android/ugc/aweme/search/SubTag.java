package com.ss.android.ugc.aweme.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SubTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<SubTag> CREATOR = new C445510HSg(SubTag.class);

    @SerializedName("name")
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
    }

    public SubTag() {
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public SubTag(Parcel parcel) {
        this.name = parcel.readString();
    }
}
