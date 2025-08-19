package com.ss.android.vesdk;

import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEVideoUtils;

/* loaded from: classes19.dex */
public class VECurveSpeedUtils {
    public double mAveSpeed;
    public float[] mCurveSpeedPointX;
    public float[] mCurveSpeedPointY;
    public volatile long mNative;

    public double getAveCurveSpeed() {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "getAveCurveSpeed, mNative == 0");
            return -112.0d;
        }
        double dNativeGetAveCurveSpeed = TEVideoUtils.nativeGetAveCurveSpeed(this.mNative);
        this.mAveSpeed = dNativeGetAveCurveSpeed;
        return dNativeGetAveCurveSpeed;
    }

    public synchronized void destroy() {
        C1765120vvP.LJI("VECurveSpeedUtils", "destroy...");
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "destroy, mNative == 0");
        } else {
            TEVideoUtils.nativeCurveSpeedDestroy(this.mNative);
            this.mNative = 0L;
        }
    }

    public double getCurveSpeedWithSeqDelta(long j) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "getCurveSpeedWithSeqDelta, mNative == 0");
            return -112.0d;
        }
        return TEVideoUtils.nativeGetCurveSpeedWithSeqDelta(this.mNative, j * 1000);
    }

    public long mapSeqDeltaToTrimDelta(long j) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "mapSeqDeltaToTrimDelta, mNative == 0");
            return -112L;
        }
        return TEVideoUtils.nativeMapSeqDeltaToTrimDelta(this.mNative, j * 1000) / 1000;
    }

    public long mapTrimDeltaToSeqDelta(long j) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "mapTrimDeltaToSeqDelta, mNative == 0");
            return -112L;
        }
        return TEVideoUtils.nativeMapTrimDeltaToSeqDelta(this.mNative, j * 1000) / 1000;
    }

    public void setSeqDuration(long j) {
        if (this.mNative == 0) {
            C1765120vvP.LIZJ("VECurveSpeedUtils", "setSeqDuration, mNative == 0");
        } else {
            TEVideoUtils.nativeSetSeqDuration(this.mNative, j * 1000);
        }
    }

    public int setCurveSpeed(float[] fArr, float[] fArr2) {
        if (fArr != null && fArr2 != null && fArr.length == fArr2.length && fArr.length >= 2) {
            if (this.mNative == 0) {
                C1765120vvP.LIZJ("VECurveSpeedUtils", "setCurveSpeed, mNative == 0");
                return -112;
            }
            return TEVideoUtils.nativeSetCurveSpeedData(this.mNative, fArr, fArr2);
        }
        C1765120vvP.LIZJ("VECurveSpeedUtils", "setCurveSpeed,incorrect curve anchors, mNative == 0");
        return -100;
    }

    public VECurveSpeedUtils(float[] fArr, float[] fArr2) {
        if (fArr != null && fArr2 != null && fArr.length == fArr2.length && fArr.length >= 2) {
            this.mNative = TEVideoUtils.nativeCreateCurveSpeedUtils(fArr, fArr2);
            this.mCurveSpeedPointX = fArr;
            this.mCurveSpeedPointY = fArr2;
            int curveSpeed = setCurveSpeed(fArr, fArr2);
            double aveCurveSpeed = getAveCurveSpeed();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VECurveSpeedUtils ret1 ");
            sb.append(curveSpeed);
            sb.append(" ret2 ");
            sb.append(aveCurveSpeed);
            C1765120vvP.LIZ("VECurveSpeedUtils", StringBuilderCache.release(sb));
            return;
        }
        this.mNative = 0L;
        C1765120vvP.LIZJ("VECurveSpeedUtils", "incorrect curve anchors, mNative == 0");
    }

    public static float[] transferTrimPointXtoSeqPointX(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float[] fArr3 = new float[length];
        int i = 0;
        float f = 0.0f;
        fArr3[0] = 0.0f;
        while (i < length - 1) {
            int i2 = i + 1;
            f += (fArr[i2] - fArr[i]) / ((fArr2[i2] + fArr2[i]) * 0.5f);
            fArr3[i2] = f;
            i = i2;
        }
        for (int i3 = 1; i3 < length; i3++) {
            fArr3[i3] = fArr3[i3] / f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transferTrimPointXtoSeqPointX SeqPointX[");
            sb.append(i3);
            sb.append("]= ");
            sb.append(fArr3[i3]);
            C1765120vvP.LIZ("TAG", StringBuilderCache.release(sb));
        }
        return fArr3;
    }
}
