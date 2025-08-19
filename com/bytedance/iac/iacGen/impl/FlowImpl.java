package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.FlowApi;

/* loaded from: classes12.dex */
public final class FlowImpl implements FlowApi {
    public static volatile FlowImpl LIZ;

    public static FlowImpl LIZ() {
        if (LIZ == null) {
            synchronized (FlowImpl.class) {
                if (LIZ == null) {
                    LIZ = new FlowImpl();
                }
            }
        }
        return LIZ;
    }

    public FlowImpl() {
        new Object() { // from class: X.02ln
        };
    }
}
