package com.bytedance.iac.iacGen.impl;

import X.C1IOH;
import com.bytedance.iac.iacGen.api.FinancialApi;

/* loaded from: classes49.dex */
public final class FinancialImpl implements FinancialApi {
    public static volatile FinancialImpl LIZIZ;
    public final C1IOH LIZ = new Object() { // from class: X.1IOH
    };

    public static FinancialImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (FinancialImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FinancialImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.FinancialApi
    public final C1IOH getIntegration_control() {
        return this.LIZ;
    }
}
