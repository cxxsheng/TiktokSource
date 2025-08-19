package com.bytedance.iac.iacGen.impl;

import X.C1551990qNe;
import com.bytedance.iac.iacGen.api.MiniAppApi;

/* loaded from: classes26.dex */
public final class MiniAppImpl implements MiniAppApi {
    public static volatile MiniAppImpl LIZIZ;
    public final C1551990qNe LIZ = new C1551990qNe();

    public static MiniAppImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (MiniAppImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniAppImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.MiniAppApi
    public final C1551990qNe getIntegration_control() {
        return this.LIZ;
    }
}
