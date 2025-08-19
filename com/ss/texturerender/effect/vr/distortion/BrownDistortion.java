package com.ss.texturerender.effect.vr.distortion;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import java.util.Arrays;

/* loaded from: classes30.dex */
public class BrownDistortion {
    public final String LOG_TAG;
    public float[] mCoefficients;
    public int mTexType;

    private float distortionFactor(float f) {
        float fFloatValue = 1.0f;
        float f2 = 1.0f;
        for (float f3 : this.mCoefficients) {
            f2 *= f;
            fFloatValue += Float.valueOf(f3).floatValue() * f2;
        }
        return fFloatValue;
    }

    public float[] distort(float f, float f2) {
        float fDistortionFactor = distortionFactor((f * f) + (f2 * f2));
        return new float[]{f * fDistortionFactor, fDistortionFactor * f2};
    }

    public BrownDistortion(float[] fArr, int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        this.mTexType = i;
        this.mCoefficients = Arrays.copyOf(fArr, fArr.length);
        int i2 = this.mTexType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new BrownDistortion:");
        sb.append(Arrays.toString(this.mCoefficients));
        TextureRenderLog.i(i2, logTag, StringBuilderCache.release(sb));
    }

    public float[] distortInverse(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        if (fSqrt - 0.0f < Math.ulp(0.0f)) {
            return new float[]{f, f2};
        }
        float f3 = fSqrt / 2.0f;
        float f4 = fSqrt / 3.0f;
        float fDistortionFactor = fSqrt - (distortionFactor(f3 * f3) * f3);
        while (true) {
            float f5 = f3;
            f3 = f4;
            float f6 = f4 - f5;
            if (Math.abs(f6) > 1.0E-4f) {
                float fDistortionFactor2 = fSqrt - (distortionFactor(f4 * f4) * f4);
                f4 -= (f6 / (fDistortionFactor2 - fDistortionFactor)) * fDistortionFactor2;
                fDistortionFactor = fDistortionFactor2;
            } else {
                float f7 = f4 / fSqrt;
                return new float[]{f * f7, f7 * f2};
            }
        }
    }
}
