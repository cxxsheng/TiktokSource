package com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.service.ICCommonFlavorService;

/* loaded from: classes12.dex */
public final class CCommonFlavorServiceDefaultImpl implements ICCommonFlavorService {
    public static volatile CCommonFlavorServiceDefaultImpl LIZ;

    public static CCommonFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (CCommonFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new CCommonFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.service.ICCommonFlavorService
    public final Boolean showDouEntryIfNeed() {
        return null;
    }
}
