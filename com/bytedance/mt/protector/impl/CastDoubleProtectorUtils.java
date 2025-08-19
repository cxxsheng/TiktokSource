package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastDoubleProtectorUtils {
    public static double parseDouble(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Double.parseDouble(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastDoubleProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0.0d;
                }
                return 0.0d;
            }
        }
        return Double.parseDouble(str);
    }

    public static Double valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Double.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastDoubleProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return Double.valueOf(0.0d);
            }
        }
        return Double.valueOf(str);
    }
}
