package com.bytedance.iac.iacGen.impl;

import X.C854090XVs;
import com.bytedance.iac.iacGen.api.LiveApi;

/* loaded from: classes14.dex */
public final class LiveImpl implements LiveApi {
    public static volatile LiveImpl LIZIZ;
    public final C854090XVs LIZ = new C854090XVs();

    public static LiveImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (LiveImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.LiveApi
    public final C854090XVs getIntegration_control() {
        return this.LIZ;
    }
}
