package com.ss.android.vesdk.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.runtime.VEMapBufferInfo;
import java.io.Serializable;

/* loaded from: classes19.dex */
public class VEMapBufferInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<VEMapBufferInfo> CREATOR = new Parcelable.Creator<VEMapBufferInfo>() { // from class: X.0eX2
        @Override // android.os.Parcelable.Creator
        public final VEMapBufferInfo[] newArray(int i) {
            return new VEMapBufferInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEMapBufferInfo createFromParcel(Parcel parcel) {
            return new VEMapBufferInfo(parcel);
        }
    };
    public static final long serialVersionUID = 1;
    public double CMTime;
    public float[] clientVertexes;
    public int[] clientVertexesLength;
    public double firstTriggerTime;
    public double[] timestamp;
    public double totalTriggerTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEMapBufferInfo() {
    }

    public VEMapBufferInfo(Parcel parcel) {
        this.CMTime = parcel.readDouble();
        this.firstTriggerTime = parcel.readDouble();
        this.totalTriggerTime = parcel.readDouble();
        this.timestamp = parcel.createDoubleArray();
        this.clientVertexes = parcel.createFloatArray();
        this.clientVertexesLength = parcel.createIntArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.CMTime);
        parcel.writeDouble(this.firstTriggerTime);
        parcel.writeDouble(this.totalTriggerTime);
        parcel.writeDoubleArray(this.timestamp);
        parcel.writeFloatArray(this.clientVertexes);
        parcel.writeIntArray(this.clientVertexesLength);
    }
}
