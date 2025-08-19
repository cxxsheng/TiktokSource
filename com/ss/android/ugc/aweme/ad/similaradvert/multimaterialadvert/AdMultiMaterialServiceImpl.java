package com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert;

import X.C1567020qlt;
import X.C410050Fvk;
import com.ss.android.ugc.aweme.commercialize.service.IAdMultiMaterialService;

/* loaded from: classes26.dex */
public final class AdMultiMaterialServiceImpl implements IAdMultiMaterialService {
    public static volatile AdMultiMaterialServiceImpl LIZ;

    public static AdMultiMaterialServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdMultiMaterialServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdMultiMaterialServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdMultiMaterialService
    public final C410050Fvk LIZIZ() {
        return new C410050Fvk();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdMultiMaterialService
    public final void LIZ(String str, C1567020qlt c1567020qlt) {
        AdMultiMaterialApi.LIZ(str, c1567020qlt);
    }
}
