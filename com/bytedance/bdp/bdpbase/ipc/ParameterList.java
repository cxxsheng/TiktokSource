package com.bytedance.bdp.bdpbase.ipc;

import X.C1759820vmr;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.ipc.ParameterList;

/* loaded from: classes30.dex */
public class ParameterList implements Parcelable {
    public static final Parcelable.Creator<ParameterList> CREATOR = new Parcelable.Creator<ParameterList>() { // from class: X.0vmt
        @Override // android.os.Parcelable.Creator
        public final ParameterList[] newArray(int i) {
            return new ParameterList[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ParameterList createFromParcel(Parcel parcel) {
            return new ParameterList(parcel);
        }
    };
    public final byte[] a;
    public final Object[] b;
    public final int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ParameterList(Parcel parcel) {
        int i = parcel.readInt();
        this.c = i;
        this.a = new byte[i];
        this.b = new Object[i];
        for (int i2 = 0; i2 < this.c; i2++) {
            byte b = parcel.readByte();
            this.a[i2] = b;
            this.b[i2] = C1759820vmr.LIZ[b].createFromParcel(parcel);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.c);
        for (int i2 = 0; i2 < this.c; i2++) {
            byte b = this.a[i2];
            parcel.writeByte(b);
            C1759820vmr.LIZ[b].LIZ(this.b[i2], i, parcel);
        }
    }

    public ParameterList(int i, byte[] bArr, Object[] objArr) {
        this.c = i;
        this.a = bArr;
        this.b = objArr;
    }
}
