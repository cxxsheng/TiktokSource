package com.bytedance.android.xr.performance;

import X.AbstractC1817410xHk;

/* loaded from: classes12.dex */
public final class XrPerformanceApiImpl extends AbstractC1817410xHk {
    public static volatile XrPerformanceApiImpl LIZ;

    public static XrPerformanceApiImpl LIZJ() {
        if (LIZ == null) {
            synchronized (XrPerformanceApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrPerformanceApiImpl();
                }
            }
        }
        return LIZ;
    }
}
