package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.EcommerceApi;

/* loaded from: classes12.dex */
public final class EcommerceImpl implements EcommerceApi {
    public static volatile EcommerceImpl LIZ;

    public static EcommerceImpl LIZ() {
        if (LIZ == null) {
            synchronized (EcommerceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EcommerceImpl();
                }
            }
        }
        return LIZ;
    }

    public EcommerceImpl() {
        new Object() { // from class: X.02lm
        };
    }
}
