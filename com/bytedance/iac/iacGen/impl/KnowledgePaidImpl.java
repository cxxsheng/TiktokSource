package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.KnowledgePaidApi;

/* loaded from: classes12.dex */
public final class KnowledgePaidImpl implements KnowledgePaidApi {
    public static volatile KnowledgePaidImpl LIZ;

    public static KnowledgePaidImpl LIZ() {
        if (LIZ == null) {
            synchronized (KnowledgePaidImpl.class) {
                if (LIZ == null) {
                    LIZ = new KnowledgePaidImpl();
                }
            }
        }
        return LIZ;
    }

    public KnowledgePaidImpl() {
        new Object() { // from class: X.02lq
        };
    }
}
