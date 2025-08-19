package com.bytedance.im.core.exp;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public final class PortraitStrategyConfig implements Parcelable {
    public static final Parcelable.Creator<PortraitStrategyConfig> CREATOR = new C445510HSg(PortraitStrategyConfig.class);

    @SerializedName("enable")
    public boolean a;

    @SerializedName("strategy_name")
    public String b;

    @SerializedName("strategy_key")
    public String c;

    @SerializedName("default_value")
    public int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
    }

    public final int LIZ() {
        return this.d;
    }

    public final boolean LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public PortraitStrategyConfig() {
        this.b = "clientai.social_portraits";
        this.c = "enter_homepage_message_label";
        this.d = 3;
    }

    public final void LJ(int i) {
        this.d = i;
    }

    public final void LJFF(boolean z) {
        this.a = z;
    }

    public final void LJI(String str) {
        this.c = str;
    }

    public final void LJII(String str) {
        this.b = str;
    }

    public PortraitStrategyConfig(Parcel parcel) {
        boolean z;
        this.b = "clientai.social_portraits";
        this.c = "enter_homepage_message_label";
        this.d = 3;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
    }
}
