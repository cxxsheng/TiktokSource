package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastByteProtectorUtils {
    public static byte parseByte(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Byte.parseByte(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastByteProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return (byte) 0;
                }
                return (byte) 0;
            }
        }
        return Byte.parseByte(str);
    }

    public static Byte valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Byte.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastByteProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return (byte) 0;
            }
        }
        return Byte.valueOf(str);
    }

    public static byte parseByte(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Byte.parseByte(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastByteProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return (byte) 0;
                }
                return (byte) 0;
            }
        }
        return Byte.parseByte(str, i);
    }

    public static Byte valueOf(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Byte.valueOf(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastByteProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return (byte) 0;
            }
        }
        return Byte.valueOf(str, i);
    }
}
