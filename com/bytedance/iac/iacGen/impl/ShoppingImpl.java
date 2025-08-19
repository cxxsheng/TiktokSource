package com.bytedance.iac.iacGen.impl;

import X.C2259721DPz;
import com.bytedance.iac.iacGen.api.ShoppingApi;

/* loaded from: classes44.dex */
public final class ShoppingImpl implements ShoppingApi {
    public static volatile ShoppingImpl LIZIZ;
    public final C2259721DPz LIZ = new C2259721DPz();

    public static ShoppingImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (ShoppingImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShoppingImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.ShoppingApi
    public final C2259721DPz getIntegration_control() {
        return this.LIZ;
    }
}
