package com.bytedance.iac.iacGen.impl;

import X.C1565620qjd;
import X.C1565650qjg;
import X.C464160I1z;
import com.bytedance.iac.iacGen.api.InfrastructureApi;

/* loaded from: classes26.dex */
public final class InfrastructureImpl implements InfrastructureApi {
    public static volatile InfrastructureImpl LIZLLL;
    public final C1565620qjd LIZ = new C1565620qjd();
    public final C1565650qjg LIZIZ;
    public final C464160I1z LIZJ;

    public static InfrastructureImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (InfrastructureImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new InfrastructureImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.iac.iacGen.api.InfrastructureApi
    public final C464160I1z LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.iac.iacGen.api.InfrastructureApi
    public final C1565650qjg LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.InfrastructureApi
    public final C1565620qjd getGeckoConfig() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qjg] */
    public InfrastructureImpl() {
        new Object() { // from class: X.0qjf
        };
        this.LIZIZ = new Object() { // from class: X.0qjg
        };
        this.LIZJ = new C464160I1z();
    }
}
