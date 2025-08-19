package com.bytedance.common.utility.android;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* loaded from: classes48.dex */
public class ShakeDetector implements SensorEventListener {
    public float mAccel;
    public float mAccelCurrent;
    public float mAccelLast;
    public RingBuffer mBuffer;
    public long mLastShakeTime;
    public long mLastTime;
    public OnShakeListener mListener;
    public Sensor mSensor;
    public SensorManager mSensorMgr;

    public interface OnShakeListener {
        void onShake();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public static class RingBuffer {
        public final float[] mAccelRing;
        public int mIndex;
        public int mSize;
        public final long[] mStampRing;

        public void clear() {
            this.mIndex = 0;
            for (int i = 0; i < this.mSize; i++) {
                this.mStampRing[i] = 0;
            }
        }

        public RingBuffer(int i) {
            this.mSize = i;
            this.mAccelRing = new float[i];
            this.mStampRing = new long[i];
        }

        public boolean levelReached(long j) {
            boolean z;
            int i = this.mIndex;
            boolean z2 = true;
            int i2 = 0;
            int i3 = 0;
            long j2 = 0;
            long j3 = 0;
            while (true) {
                int i4 = this.mSize;
                if (i2 >= i4) {
                    return false;
                }
                i--;
                if (i < 0) {
                    i = i4 - 1;
                }
                long j4 = this.mStampRing[i];
                if (j4 <= 0 || j - j4 > 1000) {
                    return false;
                }
                if (j2 > 0 && j2 - j4 > 800) {
                    return false;
                }
                if (j3 > 0 && j3 - j4 > 500) {
                    return false;
                }
                float f = this.mAccelRing[i];
                if (Math.abs(f) >= 2.0f) {
                    if (f > 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 == 0 || z != z2) {
                        i3++;
                        z2 = z;
                        j2 = j4;
                        if (i3 >= 3) {
                            return true;
                        }
                    }
                    j3 = j4;
                }
                i2++;
            }
        }

        public void add(float f, long j) {
            float[] fArr = this.mAccelRing;
            int i = this.mIndex;
            fArr[i] = f;
            this.mStampRing[i] = j;
            this.mIndex = (i + 1) % this.mSize;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor = sensorEvent.sensor;
        if (sensor == null || sensor.getType() != 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastShakeTime >= 1500 && jCurrentTimeMillis - this.mLastTime > 100) {
            this.mLastTime = jCurrentTimeMillis;
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            this.mAccelLast = this.mAccelCurrent;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
            this.mAccelCurrent = fSqrt;
            float f4 = (this.mAccel * 0.9f) + (fSqrt - this.mAccelLast);
            this.mAccel = f4;
            this.mBuffer.add(f4, jCurrentTimeMillis);
            if (Math.abs(this.mAccel) > 2.0f && this.mBuffer.levelReached(jCurrentTimeMillis)) {
                this.mBuffer.clear();
                this.mLastShakeTime = jCurrentTimeMillis;
                OnShakeListener onShakeListener = this.mListener;
                if (onShakeListener != null) {
                    onShakeListener.onShake();
                }
            }
        }
    }

    public ShakeDetector(Context context, OnShakeListener onShakeListener) {
    }
}
