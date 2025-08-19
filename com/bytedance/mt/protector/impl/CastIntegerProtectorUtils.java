package com.bytedance.mt.protector.impl;

import O.O;
import X.C1259090ilE;
import X.C1277540jEz;
import X.C1277550jF0;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastIntegerProtectorUtils {
    public static int parseInt(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Integer.parseInt(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0;
                }
                return 0;
            }
        }
        return Integer.parseInt(str);
    }

    public static Integer valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Integer.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0;
            }
        }
        return Integer.valueOf(str);
    }

    public static int parseUnsignedInt(String str) throws NumberFormatException {
        if (C1259090ilE.LIZIZ()) {
            try {
                if (str.length() > 1 && str.charAt(0) == '+') {
                    str = str.substring(1);
                }
                long j = Long.parseLong(str, 10);
                if ((j & 4294967295L) == j) {
                    return (int) j;
                }
                throw new NumberFormatException(O.C("Input ", str, " in base 10 is not in the range of an unsigned integer"));
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0;
            }
        }
        if (str.length() > 1 && str.charAt(0) == '+') {
            str = str.substring(1);
        }
        long j2 = Long.parseLong(str, 10);
        if ((j2 & 4294967295L) == j2) {
            return (int) j2;
        }
        throw new NumberFormatException(O.C("Input ", str, " in base 10 is not in the range of an unsigned integer"));
    }

    public static int parseInt(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Integer.parseInt(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0;
                }
                return 0;
            }
        }
        return Integer.parseInt(str, i);
    }

    public static int parseUnsignedInt(String str, int i) throws NumberFormatException {
        if (C1259090ilE.LIZIZ()) {
            try {
                return C1277550jF0.LIZ(i, str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0;
            }
        }
        if (str.length() > 1 && str.charAt(0) == '+') {
            str = str.substring(1);
        }
        long j = Long.parseLong(str, i);
        if ((4294967295L & j) == j) {
            return (int) j;
        }
        throw new NumberFormatException(O.C("Input ", str, " in base ", Integer.valueOf(i), " is not in the range of an unsigned integer"));
    }

    public static Integer valueOf(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Integer.valueOf(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastIntegerProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0;
            }
        }
        return Integer.valueOf(str, i);
    }
}
