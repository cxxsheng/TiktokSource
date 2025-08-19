package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.CrossPlatformApi;

/* loaded from: classes12.dex */
public final class CrossPlatformImpl implements CrossPlatformApi {
    public static volatile CrossPlatformImpl LIZ;

    public static CrossPlatformImpl LIZ() {
        if (LIZ == null) {
            synchronized (CrossPlatformImpl.class) {
                if (LIZ == null) {
                    LIZ = new CrossPlatformImpl();
                }
            }
        }
        return LIZ;
    }

    public CrossPlatformImpl() {
        new Object() { // from class: X.02ll
        };
    }
}
