package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.UGApi;

/* loaded from: classes12.dex */
public final class UGImpl implements UGApi {
    public static volatile UGImpl LIZ;

    public static UGImpl LIZ() {
        if (LIZ == null) {
            synchronized (UGImpl.class) {
                if (LIZ == null) {
                    LIZ = new UGImpl();
                }
            }
        }
        return LIZ;
    }

    public UGImpl() {
        new Object() { // from class: X.02lv
        };
    }
}
