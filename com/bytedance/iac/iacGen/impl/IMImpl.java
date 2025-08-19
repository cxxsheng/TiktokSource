package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.IMApi;

/* loaded from: classes12.dex */
public final class IMImpl implements IMApi {
    public static volatile IMImpl LIZ;

    public static IMImpl LIZ() {
        if (LIZ == null) {
            synchronized (IMImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMImpl();
                }
            }
        }
        return LIZ;
    }

    public IMImpl() {
        new Object() { // from class: X.02lp
        };
    }
}
