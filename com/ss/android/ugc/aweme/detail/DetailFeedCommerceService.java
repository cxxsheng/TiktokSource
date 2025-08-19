package com.ss.android.ugc.aweme.detail;

import X.C0LN6;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.IDetailFeedCommerceService;

/* loaded from: classes15.dex */
public final class DetailFeedCommerceService implements IDetailFeedCommerceService {
    public static volatile DetailFeedCommerceService LIZ;

    public static DetailFeedCommerceService LIZJ() {
        if (LIZ == null) {
            synchronized (DetailFeedCommerceService.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedCommerceService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IDetailFeedCommerceService
    public final void LIZ() {
        C0LN6 c0ln6 = C0LN6.LIZ;
    }

    public static IDetailFeedCommerceService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailFeedCommerceService.class, false);
        if (serviceFromMap != null) {
            return (IDetailFeedCommerceService) serviceFromMap;
        }
        return LIZJ();
    }
}
