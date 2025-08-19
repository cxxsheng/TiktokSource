package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes12.dex */
public final class ExitCondition implements Parcelable {
    public static final Parcelable.Creator<ExitCondition> CREATOR = new C445510HSg(ExitCondition.class);

    @SerializedName("click_times")
    public final int a;

    @SerializedName("show_days")
    public final int b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }

    public ExitCondition() {
    }

    public ExitCondition(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
    }
}
