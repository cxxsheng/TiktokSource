package com.bytedance.kite_device.soter;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.kite_device.soter.SoterExportResult;

/* loaded from: classes3.dex */
public class SoterExportResult implements Parcelable {
    public static final Parcelable.Creator<SoterExportResult> CREATOR = new Parcelable.Creator<SoterExportResult>() { // from class: X.0I6M
        @Override // android.os.Parcelable.Creator
        public final SoterExportResult[] newArray(int i) {
            return new SoterExportResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SoterExportResult createFromParcel(Parcel parcel) {
            return new SoterExportResult(parcel);
        }
    };
    public final int a;
    public final byte[] b;
    public final int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SoterExportResult() {
    }

    public SoterExportResult(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.createByteArray();
        this.c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
    }
}
