package com.bytedance.iac.iacGen.impl;

import X.C1D7D;
import com.bytedance.iac.iacGen.api.CastApi;

/* loaded from: classes44.dex */
public final class CastImpl implements CastApi {
    public static volatile CastImpl LIZIZ;
    public final C1D7D LIZ = new Object() { // from class: X.1D7D
    };

    public static CastImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CastImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CastImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.CastApi
    public final C1D7D getIntegration_control() {
        return this.LIZ;
    }
}
