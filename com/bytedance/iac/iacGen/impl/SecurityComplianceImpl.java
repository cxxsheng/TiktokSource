package com.bytedance.iac.iacGen.impl;

import X.C0WMV;
import com.bytedance.iac.iacGen.api.SecurityComplianceApi;

/* loaded from: classes14.dex */
public final class SecurityComplianceImpl implements SecurityComplianceApi {
    public static volatile SecurityComplianceImpl LIZIZ;
    public final C0WMV LIZ = new Object() { // from class: X.0WMV
    };

    public static SecurityComplianceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SecurityComplianceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SecurityComplianceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.SecurityComplianceApi
    public final C0WMV LIZ() {
        return this.LIZ;
    }
}
