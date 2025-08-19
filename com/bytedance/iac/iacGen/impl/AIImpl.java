package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.AIApi;

/* loaded from: classes12.dex */
public final class AIImpl implements AIApi {
    public static volatile AIImpl LIZ;

    public static AIImpl LIZ() {
        if (LIZ == null) {
            synchronized (AIImpl.class) {
                if (LIZ == null) {
                    LIZ = new AIImpl();
                }
            }
        }
        return LIZ;
    }

    public AIImpl() {
        new Object() { // from class: X.02lk
        };
    }
}
