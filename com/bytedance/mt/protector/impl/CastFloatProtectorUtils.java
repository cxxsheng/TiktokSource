package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastFloatProtectorUtils {
    public static float parseFloat(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Float.parseFloat(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastFloatProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0.0f;
                }
                return 0.0f;
            }
        }
        return Float.parseFloat(str);
    }

    public static Float valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Float.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastFloatProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return Float.valueOf(0.0f);
            }
        }
        return Float.valueOf(str);
    }
}
