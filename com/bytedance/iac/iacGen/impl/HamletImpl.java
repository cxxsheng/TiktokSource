package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.HamletApi;

/* loaded from: classes12.dex */
public final class HamletImpl implements HamletApi {
    public static volatile HamletImpl LIZ;

    public static HamletImpl LIZ() {
        if (LIZ == null) {
            synchronized (HamletImpl.class) {
                if (LIZ == null) {
                    LIZ = new HamletImpl();
                }
            }
        }
        return LIZ;
    }

    public HamletImpl() {
        new Object() { // from class: X.02lo
        };
    }
}
