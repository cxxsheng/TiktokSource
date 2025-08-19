package com.lynx.tasm.behavior.ui.utils;

import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.utils.FloatUtils;
import java.util.Arrays;

/* loaded from: classes46.dex */
public class Spacing {
    public static final int[] sFlagsMap = {1, 2, 4, 8, 16, 32, 64, 128, 256};
    public float mDefaultValue;
    public boolean mHasAliasesSet;
    public final float[] mSpacing;
    public int mValueFlags;

    public Spacing() {
        this(0.0f);
    }

    public void reset() {
        Arrays.fill(this.mSpacing, 1.0E21f);
        this.mHasAliasesSet = false;
        this.mValueFlags = 0;
    }

    public static float[] newFullSpacingArray() {
        return new float[]{1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f};
    }

    public float getRaw(int i) {
        return this.mSpacing[i];
    }

    public Spacing(float f) {
        this.mSpacing = newFullSpacingArray();
        this.mValueFlags = 0;
        this.mDefaultValue = f;
    }

    public float get(int i) {
        float f;
        char c;
        if (i != 4 && i != 5) {
            f = this.mDefaultValue;
        } else {
            f = 1.0E21f;
        }
        int i2 = this.mValueFlags;
        if (i2 == 0) {
            return f;
        }
        int[] iArr = sFlagsMap;
        if ((iArr[i] & i2) != 0) {
            return this.mSpacing[i];
        }
        if (this.mHasAliasesSet) {
            if (i != 1 && i != 3) {
                c = 6;
            } else {
                c = 7;
            }
            if ((iArr[c] & i2) != 0) {
                return this.mSpacing[c];
            }
            if ((i2 & iArr[8]) != 0) {
                return this.mSpacing[8];
            }
        }
        return f;
    }

    public float getWithFallback(int i, int i2) {
        if ((this.mValueFlags & sFlagsMap[i]) != 0) {
            return this.mSpacing[i];
        }
        return get(i2);
    }

    public boolean set(int i, float f) {
        boolean z = false;
        if (FloatUtils.floatsEqual(this.mSpacing[i], f)) {
            return false;
        }
        this.mSpacing[i] = f;
        if (MeasureUtils.isUndefined(f)) {
            this.mValueFlags = (~sFlagsMap[i]) & this.mValueFlags;
        } else {
            this.mValueFlags = sFlagsMap[i] | this.mValueFlags;
        }
        int i2 = this.mValueFlags;
        int[] iArr = sFlagsMap;
        if ((iArr[8] & i2) != 0 || (iArr[7] & i2) != 0 || (i2 & iArr[6]) != 0) {
            z = true;
        }
        this.mHasAliasesSet = z;
        return true;
    }
}
