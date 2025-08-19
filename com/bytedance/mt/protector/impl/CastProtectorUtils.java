package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1259140ilJ;
import android.graphics.Color;
import com.bytedance.mt.protector.ProtectorType;

/* loaded from: classes21.dex */
public class CastProtectorUtils {
    public static int HSVToColor(int i, float[] fArr) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Color.HSVToColor(i, fArr);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.CAST_COLOR, th);
                if (c1259140ilJLIZ != null) {
                    return ((Integer) c1259140ilJLIZ.LIZ).intValue();
                }
                throw th;
            }
        }
        return Color.HSVToColor(i, fArr);
    }

    public static void RGBToHSV(int i, int i2, int i3, float[] fArr) {
        if (C1259090ilE.LIZIZ()) {
            try {
                Color.RGBToHSV(i, i2, i3, fArr);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.CAST_COLOR, th) != null) {
                    return;
                } else {
                    throw th;
                }
            }
        }
        Color.RGBToHSV(i, i2, i3, fArr);
    }
}
