package com.ss.android.ugc.aweme.im.service.experiment;

import X.C724302lS;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.experiment.ColdLaunchOptForDuoShanConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ColdLaunchOptForDuoShanConfig implements Parcelable {
    public static final C724302lS CREATOR = new Parcelable.Creator<ColdLaunchOptForDuoShanConfig>() { // from class: X.02lS
        @Override // android.os.Parcelable.Creator
        public final ColdLaunchOptForDuoShanConfig[] newArray(int i) {
            return new ColdLaunchOptForDuoShanConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ColdLaunchOptForDuoShanConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ColdLaunchOptForDuoShanConfig(parcel);
        }
    };

    @SerializedName("livePluginCheck")
    public boolean a;

    @SerializedName("asyncInitWebView")
    public boolean b;

    @SerializedName("asyncInitUpdateHelper")
    public boolean c;

    @SerializedName("asyncInitLynxService")
    public boolean d;

    @SerializedName("taskArrangeEnable")
    public boolean e;

    @SerializedName("enableIMLandingComponentOpt")
    public boolean f;

    @SerializedName("banPreloadSplash")
    public boolean g;

    @SerializedName("disablePreloadFeed")
    public boolean h;

    @SerializedName("parcelOptOpen")
    public boolean i;

    @SerializedName("taskArrangeEnableDangerous")
    public boolean j;

    @SerializedName("ripsInflateUiThreadNum")
    public int k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ColdLaunchOptForDuoShanConfig() {
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = true;
        this.j = true;
        this.k = 1;
    }

    public final String toString() {
        return "ColdLaunchOptForDuoShanConfig(livePluginCheck=" + this.a + ", asyncInitWebView=" + this.b + ", asyncInitUpdateHelper=" + this.c + ", asyncInitLynxService=" + this.d + ", taskArrangeEnable=" + this.e + ", enableIMLandingComponentOpt=" + this.f + ", banPreloadSplash=" + this.g + ", disablePreloadFeed=" + this.h + ", parcelOptOpen=" + this.i + ", taskArrangeEnableDangerous=" + this.j + ", ripsInflateUiThreadNum=" + this.k + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColdLaunchOptForDuoShanConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.c = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.d = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.e = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.g = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.h = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.i = z9;
        this.j = parcel.readByte() != 0;
        this.k = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.a ? (byte) 1 : (byte) 0);
        dest.writeByte(this.b ? (byte) 1 : (byte) 0);
        dest.writeByte(this.c ? (byte) 1 : (byte) 0);
        dest.writeByte(this.d ? (byte) 1 : (byte) 0);
        dest.writeByte(this.e ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f ? (byte) 1 : (byte) 0);
        dest.writeByte(this.g ? (byte) 1 : (byte) 0);
        dest.writeByte(this.h ? (byte) 1 : (byte) 0);
        dest.writeByte(this.i ? (byte) 1 : (byte) 0);
        dest.writeByte(this.j ? (byte) 1 : (byte) 0);
        dest.writeInt(this.k);
    }
}
