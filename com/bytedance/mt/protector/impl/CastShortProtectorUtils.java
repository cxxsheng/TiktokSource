package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastShortProtectorUtils {
    public static short parseShort(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Short.parseShort(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastShortProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return (short) 0;
                }
                return (short) 0;
            }
        }
        return Short.parseShort(str);
    }

    public static Short valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Short.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastShortProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return (short) 0;
            }
        }
        return Short.valueOf(str);
    }

    public static short parseShort(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Short.parseShort(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastShortProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return (short) 0;
                }
                return (short) 0;
            }
        }
        return Short.parseShort(str, i);
    }

    public static Short valueOf(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Short.valueOf(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastShortProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return (short) 0;
            }
        }
        return Short.valueOf(str, i);
    }
}
