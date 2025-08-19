package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class BackgroundInfo implements Parcelable {
    public static final Parcelable.Creator<BackgroundInfo> CREATOR = new C445510HSg(BackgroundInfo.class);

    @SerializedName("id")
    public String a;

    @SerializedName("url")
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

    public BackgroundInfo() {
    }

    public final String LIZ() {
        return this.b;
    }

    public final String getId() {
        return this.a;
    }

    public BackgroundInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
