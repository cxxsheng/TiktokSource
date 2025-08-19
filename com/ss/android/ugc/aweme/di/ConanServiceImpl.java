package com.ss.android.ugc.aweme.di;

import X.C02PJ;
import X.C762302ra;
import com.ss.android.ugc.aweme.conan.IConanService;

/* loaded from: classes12.dex */
public class ConanServiceImpl implements IConanService {
    public static volatile ConanServiceImpl LIZIZ;
    public final IConanService LIZ = (IConanService) C02PJ.LIZ(C762302ra.class, "com.ss.android.ugc.aweme.conan.ConanService");

    public static ConanServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (ConanServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ConanServiceImpl();
                }
            }
        }
        return LIZIZ;
    }
}
