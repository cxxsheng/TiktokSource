package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class StrategyTreeInfo implements Parcelable {
    public static final Parcelable.Creator<StrategyTreeInfo> CREATOR = new C445510HSg(StrategyTreeInfo.class);

    @SerializedName("root")
    public StrategyNode a;

    @SerializedName("default_config_name")
    public String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
    }

    public StrategyTreeInfo() {
    }

    public final String LIZ() {
        return this.b;
    }

    public final StrategyNode LIZIZ() {
        return this.a;
    }

    public StrategyTreeInfo(Parcel parcel) {
        this.a = (StrategyNode) parcel.readParcelable(StrategyNode.class.getClassLoader());
        this.b = parcel.readString();
    }
}
