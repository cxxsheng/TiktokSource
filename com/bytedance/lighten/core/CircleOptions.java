package com.bytedance.lighten.core;

import X.C1892540zEv;

/* loaded from: classes32.dex */
public class CircleOptions {
    public final float LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final C1892540zEv LJFF;
    public final RoundingMethod LJI;

    public enum RoundingMethod {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    public static class Builder {
        public boolean LIZ;
        public float LIZIZ;
        public int LIZJ;
        public float LIZLLL;
        public float LJ;
        public C1892540zEv LJFF;
        public final RoundingMethod LJI = RoundingMethod.BITMAP_ONLY;

        public CircleOptions build() {
            return new CircleOptions(this);
        }

        public Builder cornersRadius(float f) {
            this.LIZLLL = f;
            return this;
        }

        public Builder roundAsCircle(boolean z) {
            this.LIZ = z;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public CircleOptions(Builder builder) {
        this.LIZJ = builder.LIZ;
        this.LIZ = builder.LIZIZ;
        this.LIZIZ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
    }
}
