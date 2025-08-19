package com.lynx.tasm.behavior.shadow;

import android.view.View;

/* loaded from: classes43.dex */
public enum MeasureMode {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    public final int mIntValue;

    public int intValue() {
        return this.mIntValue;
    }

    public static MeasureMode fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return AT_MOST;
                }
                throw new IllegalArgumentException("Unknown measureMode");
            }
            return EXACTLY;
        }
        return UNDEFINED;
    }

    public static int fromMeasureSpec(int i) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    return EXACTLY.intValue();
                }
                throw new IllegalArgumentException("Unknown measureSpec");
            }
            return UNDEFINED.intValue();
        }
        return AT_MOST.intValue();
    }

    MeasureMode(int i) {
        this.mIntValue = i;
    }
}
