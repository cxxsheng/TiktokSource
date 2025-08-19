package com.ss.android.ugc.aweme.ml.impl.perflevel;

import com.ss.android.ugc.aweme.ml.api.SmartPerfService;

/* loaded from: classes12.dex */
public final class SmartPerfServiceImpl implements SmartPerfService {
    public static volatile SmartPerfServiceImpl LIZ;

    public static SmartPerfServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SmartPerfServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SmartPerfServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
