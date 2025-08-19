package com.bytedance.android.livesdkapi.depend.model.live;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagUseInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;

/* loaded from: classes52.dex */
public class LiveHashTagUseInfo implements Parcelable {
    public static final Parcelable.Creator<LiveHashTagUseInfo> CREATOR = new Parcelable.Creator<LiveHashTagUseInfo>() { // from class: X.0Bjk
        @Override // android.os.Parcelable.Creator
        public final LiveHashTagUseInfo[] newArray(int i) {
            return new LiveHashTagUseInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveHashTagUseInfo createFromParcel(Parcel parcel) {
            return new LiveHashTagUseInfo(parcel);
        }
    };
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    public static String LIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public LiveHashTagUseInfo() {
    }

    public LiveHashTagUseInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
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
        this.f = parcel.readByte() != 0;
    }

    public final void LIZIZ(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (StringUtils.equal(str, "recommend")) {
            this.a = true;
            return;
        }
        if (StringUtils.equal(str, "operation")) {
            this.c = true;
            return;
        }
        if (StringUtils.equal(str, "db")) {
            this.e = true;
            return;
        }
        if (StringUtils.equal(str, "self_defined")) {
            this.d = true;
        } else if (StringUtils.equal(str, "search")) {
            this.b = true;
        } else {
            if (!StringUtils.equal(str, "challenge")) {
                return;
            }
            this.f = true;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
    }
}
