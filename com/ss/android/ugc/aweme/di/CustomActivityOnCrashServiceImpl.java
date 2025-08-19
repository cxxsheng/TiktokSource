package com.ss.android.ugc.aweme.di;

import X.C02PJ;
import X.C762402rb;
import com.ss.android.ugc.customactivityoncrash_base.ICustomActivityOnCrashService;

/* loaded from: classes12.dex */
public class CustomActivityOnCrashServiceImpl implements ICustomActivityOnCrashService {
    public static volatile CustomActivityOnCrashServiceImpl LIZIZ;
    public final ICustomActivityOnCrashService LIZ = (ICustomActivityOnCrashService) C02PJ.LIZ(C762402rb.class, "com.ss.android.ugc.customactivityoncrash_implement.CustomActivityOnCrashService");

    public static CustomActivityOnCrashServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CustomActivityOnCrashServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CustomActivityOnCrashServiceImpl();
                }
            }
        }
        return LIZIZ;
    }
}
