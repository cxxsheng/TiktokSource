package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class EqualsProtectorUtils {
    public static boolean equals(Object obj, Object obj2) {
        if (C1259090ilE.LIZIZ() && obj == null) {
            InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
            if (interfaceC1259130ilI != null) {
                NullPointerException nullPointerException = new NullPointerException("equals NPE");
                C1277540jEz.LIZIZ(EqualsProtectorUtils.class, nullPointerException);
                interfaceC1259130ilI.LJ(nullPointerException);
                return false;
            }
            return false;
        }
        return obj.equals(obj2);
    }
}
