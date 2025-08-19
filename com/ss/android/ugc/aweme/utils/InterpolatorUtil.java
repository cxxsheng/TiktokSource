package com.ss.android.ugc.aweme.utils;

import X.InterfaceC2367651HfU;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.PathMeasure;

/* loaded from: classes49.dex */
public final class InterpolatorUtil {
    public static TimeInterpolator LIZ(final float... fArr) {
        final InterfaceC2367651HfU interfaceC2367651HfU = new InterfaceC2367651HfU() { // from class: X.1HfT
            @Override // X.InterfaceC2367651HfU
            public final void LIZ(Path path) {
                float[] fArr2 = fArr;
                if (fArr2 != null && fArr2.length == 4) {
                    path.quadTo(fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                } else {
                    path.quadTo(0.6f, 0.8f, 1.0f, 1.0f);
                }
            }
        };
        return new TimeInterpolator(interfaceC2367651HfU) { // from class: X.1HfS
            public final PathMeasure LIZ;
            public final float[] LIZIZ;
            public final float LIZJ;

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                this.LIZ.getPosTan(f * this.LIZJ, this.LIZIZ, null);
                return this.LIZIZ[1];
            }

            {
                Path path = new Path();
                path.reset();
                interfaceC2367651HfU.LIZ(path);
                PathMeasure pathMeasure = new PathMeasure(path, false);
                this.LIZ = pathMeasure;
                this.LIZIZ = new float[2];
                this.LIZJ = pathMeasure.getLength();
            }
        };
    }
}
