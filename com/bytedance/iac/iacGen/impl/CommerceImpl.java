package com.bytedance.iac.iacGen.impl;

import X.C21335118Uo;
import com.bytedance.iac.iacGen.api.CommerceApi;

/* loaded from: classes40.dex */
public final class CommerceImpl implements CommerceApi {
    public static volatile CommerceImpl LIZIZ;
    public final C21335118Uo LIZ = new C21335118Uo();

    public static CommerceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CommerceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommerceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.CommerceApi
    public final C21335118Uo getIntegration_control() {
        return this.LIZ;
    }
}
