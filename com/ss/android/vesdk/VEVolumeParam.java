package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.VEVolumeParam;

/* loaded from: classes30.dex */
public class VEVolumeParam implements Parcelable {
    public static final Parcelable.Creator<VEVolumeParam> CREATOR = new Parcelable.Creator<VEVolumeParam>() { // from class: X.0vrO
        @Override // android.os.Parcelable.Creator
        public final VEVolumeParam[] newArray(int i) {
            return new VEVolumeParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVolumeParam createFromParcel(Parcel parcel) {
            return new VEVolumeParam(parcel);
        }
    };
    public int a;
    public float b;
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEVolumeParam() {
        this.a = -1;
        this.b = -1.0f;
    }

    public VEVolumeParam(Parcel parcel) {
        boolean z;
        this.a = -1;
        this.b = -1.0f;
        this.b = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
    }
}
