package com.bytedance.covode.number;

import X.C1016850cSW;
import X.C1I1K;
import X.C459300Hsz;
import X.InterfaceC1016870cSY;
import java.io.File;

/* loaded from: classes49.dex */
public abstract class Covode {
    public abstract boolean report(InterfaceC1016870cSY interfaceC1016870cSY);

    public abstract boolean start(C1016850cSW c1016850cSW);

    public static CovodeNumberImpl getImpl() {
        return CovodeNumberImpl.LIZIZ;
    }

    public static File getCurrentCacheDir(C1016850cSW c1016850cSW) {
        return C459300Hsz.LIZJ(c1016850cSW.LIZ);
    }

    public static boolean reportCollections(InterfaceC1016870cSY interfaceC1016870cSY) {
        return getImpl().report(interfaceC1016870cSY);
    }

    public static boolean startCollecting(C1016850cSW c1016850cSW) {
        return getImpl().start(c1016850cSW);
    }

    public static void recordClassIndex(int i) {
        CovodeNumberImpl impl = getImpl();
        C1016850cSW c1016850cSW = impl.LIZ;
        if (c1016850cSW == null) {
            C1I1K c1i1k = CovodeNumberImpl.LIZJ;
            if (c1i1k != null && c1i1k.LIZJ) {
                if (i < 32767) {
                    c1i1k.LIZIZ.add(Short.valueOf((short) i));
                    return;
                } else {
                    c1i1k.LIZ.add(Integer.valueOf(i));
                    return;
                }
            }
            return;
        }
        if (!c1016850cSW.LIZIZ) {
            return;
        }
        impl.recordClassIndexToFile(i);
    }
}
