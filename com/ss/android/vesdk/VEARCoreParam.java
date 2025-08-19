package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.VEARCoreParam;

/* loaded from: classes30.dex */
public class VEARCoreParam implements Parcelable {
    public static final Parcelable.Creator<VEARCoreParam> CREATOR = new Parcelable.Creator<VEARCoreParam>() { // from class: X.0vsk
        @Override // android.os.Parcelable.Creator
        public final VEARCoreParam[] newArray(int i) {
            return new VEARCoreParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEARCoreParam createFromParcel(Parcel parcel) {
            return new VEARCoreParam(parcel);
        }
    };
    public boolean enableARCore;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEARCoreParam() {
    }

    public boolean isEnableARCore() {
        return this.enableARCore;
    }

    public void setEnableARCore(boolean z) {
        this.enableARCore = z;
    }

    public VEARCoreParam(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableARCore = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enableARCore ? (byte) 1 : (byte) 0);
    }
}
