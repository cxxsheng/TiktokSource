package com.ss.android.vesdk.entities;

/* loaded from: classes30.dex */
public final class VESensorEvent {
    public final VESensorEventType LIZ;
    public final double LIZIZ;
    public final double[] LIZJ;

    public enum VESensorEventType {
        None,
        Accelerometer,
        Gyroscope,
        Gravity,
        DeviceRotation,
        GameRotation
    }

    public VESensorEvent(VESensorEventType vESensorEventType, double d, double[] dArr) {
        this.LIZ = vESensorEventType;
        this.LIZIZ = d;
        this.LIZJ = dArr;
    }

    public VESensorEvent(VESensorEventType vESensorEventType, double d, float[] fArr) {
        this.LIZ = vESensorEventType;
        this.LIZIZ = d;
        this.LIZJ = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            this.LIZJ[i] = fArr[i];
        }
    }
}
