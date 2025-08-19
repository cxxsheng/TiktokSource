package com.ss.android.ugc.aweme.musicdsp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class HSVStruct implements Serializable {

    @SerializedName("h")
    public Float h;

    @SerializedName("s")
    public Float s;

    @SerializedName("v")
    public Float v;

    public final Float getH() {
        return this.h;
    }

    public final Float getS() {
        return this.s;
    }

    public final Float getV() {
        return this.v;
    }

    public HSVStruct() {
        Float fValueOf = Float.valueOf(0.0f);
        this.h = fValueOf;
        this.s = fValueOf;
        this.v = fValueOf;
    }

    public final float[] getFloatArray() {
        float fFloatValue;
        Float f = this.h;
        if (f != null) {
            float fFloatValue2 = f.floatValue();
            Float f2 = this.s;
            if (f2 != null) {
                float fFloatValue3 = f2.floatValue();
                Float f3 = this.v;
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                return new float[]{fFloatValue2, fFloatValue3 / 100.0f, fFloatValue / 100.0f};
            }
        }
        return null;
    }

    public final void setH(Float f) {
        this.h = f;
    }

    public final void setS(Float f) {
        this.s = f;
    }

    public final void setV(Float f) {
        this.v = f;
    }
}
