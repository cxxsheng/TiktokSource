package com.lynx.tasm.behavior.ui.utils;

import com.lynx.react.bridge.ReadableArray;

/* loaded from: classes46.dex */
public class TransformOrigin {
    public static final TransformOrigin TRANSFORM_ORIGIN_DEFAULT = new TransformOrigin();
    public final float p0;
    public final int p0Unit;
    public final float p1;
    public final int p1Unit;

    public float getP0() {
        return this.p0;
    }

    public float getP1() {
        return this.p1;
    }

    public boolean isP0Percent() {
        if (this.p0Unit == 1) {
            return true;
        }
        return false;
    }

    public boolean isP1Percent() {
        if (this.p1Unit == 1) {
            return true;
        }
        return false;
    }

    public TransformOrigin() {
        this.p0 = 0.5f;
        this.p0Unit = 1;
        this.p1 = 0.5f;
        this.p1Unit = 1;
    }

    public boolean hasPercent() {
        if (!isP0Percent() && !isP1Percent()) {
            return false;
        }
        return true;
    }

    public boolean isP0Valid() {
        if (this.p0 != 0.5f || this.p0Unit != 1) {
            return true;
        }
        return false;
    }

    public boolean isP1Valid() {
        if (this.p1 != 0.5f || this.p1Unit != 1) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        if (!isP0Valid() && !isP1Valid()) {
            return false;
        }
        return true;
    }

    public static TransformOrigin MakeTransformOrigin(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() >= 2) {
            return new TransformOrigin(readableArray);
        }
        return null;
    }

    public static boolean hasPercent(TransformOrigin transformOrigin) {
        if (transformOrigin != null && transformOrigin.isValid() && transformOrigin.hasPercent()) {
            return true;
        }
        return false;
    }

    public TransformOrigin(ReadableArray readableArray) {
        this.p0 = (float) readableArray.getDouble(0);
        this.p0Unit = readableArray.getInt(1);
        if (readableArray.size() >= 4) {
            this.p1 = (float) readableArray.getDouble(2);
            this.p1Unit = readableArray.getInt(3);
        } else {
            this.p1 = 0.5f;
            this.p1Unit = 1;
        }
    }

    public TransformOrigin(float f, float f2) {
        this.p0 = f;
        this.p1 = f2;
    }
}
