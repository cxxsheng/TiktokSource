package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class StrategyIndexNode implements Parcelable {
    public static final Parcelable.Creator<StrategyIndexNode> CREATOR = new C445510HSg(StrategyIndexNode.class);

    @SerializedName("node_attribute")
    public String a;

    @SerializedName("node_type")
    public String b;

    @SerializedName("node_operation")
    public String c;

    @SerializedName("node_value")
    public String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public StrategyIndexNode() {
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.d;
    }

    public final String getType() {
        return this.b;
    }

    public final void LIZLLL(String str) {
        this.a = str;
    }

    public final void LJ(String str) {
        this.c = str;
    }

    public final void LJFF(String str) {
        this.b = str;
    }

    public final void LJI(String str) {
        this.d = str;
    }

    public StrategyIndexNode(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
