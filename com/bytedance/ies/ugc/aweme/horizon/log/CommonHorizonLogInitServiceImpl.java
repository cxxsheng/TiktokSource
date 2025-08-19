package com.bytedance.ies.ugc.aweme.horizon.log;

import X.C1660270tCI;
import X.C1660320tCN;
import X.C1670350tSY;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonLogInitService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes28.dex */
public final class CommonHorizonLogInitServiceImpl implements ICommonHorizonLogInitService {
    public static volatile CommonHorizonLogInitServiceImpl LIZIZ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static CommonHorizonLogInitServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CommonHorizonLogInitServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommonHorizonLogInitServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonLogInitService
    public final void init() {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        C1660270tCI.LIZ = C1670350tSY.LIZ;
        C1660320tCN.LIZ = false;
    }
}
