package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.POIApi;

/* loaded from: classes12.dex */
public final class POIImpl implements POIApi {
    public static volatile POIImpl LIZ;

    public static POIImpl LIZ() {
        if (LIZ == null) {
            synchronized (POIImpl.class) {
                if (LIZ == null) {
                    LIZ = new POIImpl();
                }
            }
        }
        return LIZ;
    }

    public POIImpl() {
        new Object() { // from class: X.02lt
        };
    }
}
