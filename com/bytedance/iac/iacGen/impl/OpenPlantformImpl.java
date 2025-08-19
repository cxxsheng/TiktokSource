package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.OpenPlantformApi;

/* loaded from: classes12.dex */
public final class OpenPlantformImpl implements OpenPlantformApi {
    public static volatile OpenPlantformImpl LIZ;

    public static OpenPlantformImpl LIZ() {
        if (LIZ == null) {
            synchronized (OpenPlantformImpl.class) {
                if (LIZ == null) {
                    LIZ = new OpenPlantformImpl();
                }
            }
        }
        return LIZ;
    }

    public OpenPlantformImpl() {
        new Object() { // from class: X.02ls
        };
    }
}
