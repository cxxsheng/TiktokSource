package com.ss.android.vesdk.clipparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;

/* loaded from: classes10.dex */
public class VEClipTimelineParam implements Parcelable {
    public static final Parcelable.Creator<VEClipTimelineParam> CREATOR = new Parcelable.Creator<VEClipTimelineParam>() { // from class: X.0SBd
        @Override // android.os.Parcelable.Creator
        public final VEClipTimelineParam[] newArray(int i) {
            return new VEClipTimelineParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEClipTimelineParam createFromParcel(Parcel parcel) {
            return new VEClipTimelineParam(parcel);
        }
    };
    public float[] curveSpeedPointX;
    public float[] curveSpeedPointY;
    public boolean isReverseCurveSpeed;
    public double speed;
    public int trimIn;
    public int trimOut;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEClipTimelineParam() {
        this.speed = 1.0d;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trimIn: ");
        sb.append(this.trimIn);
        sb.append(" trimOut: ");
        sb.append(this.trimOut);
        sb.append(" speed: ");
        sb.append(this.speed);
        return StringBuilderCache.release(sb);
    }

    public VEClipTimelineParam(Parcel parcel) {
        boolean z;
        this.trimIn = parcel.readInt();
        this.trimOut = parcel.readInt();
        this.speed = parcel.readDouble();
        this.curveSpeedPointX = parcel.createFloatArray();
        this.curveSpeedPointY = parcel.createFloatArray();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isReverseCurveSpeed = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.trimIn);
        parcel.writeInt(this.trimOut);
        parcel.writeDouble(this.speed);
        parcel.writeFloatArray(this.curveSpeedPointX);
        parcel.writeFloatArray(this.curveSpeedPointY);
        parcel.writeByte(this.isReverseCurveSpeed ? (byte) 1 : (byte) 0);
    }
}
