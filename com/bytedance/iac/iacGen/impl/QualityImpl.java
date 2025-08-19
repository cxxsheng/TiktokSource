package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.QualityApi;

/* loaded from: classes12.dex */
public final class QualityImpl implements QualityApi {
    public static volatile QualityImpl LIZ;

    public static QualityImpl LIZ() {
        if (LIZ == null) {
            synchronized (QualityImpl.class) {
                if (LIZ == null) {
                    LIZ = new QualityImpl();
                }
            }
        }
        return LIZ;
    }

    public QualityImpl() {
        new Object() { // from class: X.02lu
        };
    }
}
