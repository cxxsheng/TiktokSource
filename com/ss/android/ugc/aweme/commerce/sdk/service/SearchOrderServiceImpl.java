package com.ss.android.ugc.aweme.commerce.sdk.service;

import X.C338280D7v;
import com.ss.android.ugc.aweme.commerce.service.ISearchOrderService;

/* loaded from: classes53.dex */
public final class SearchOrderServiceImpl implements ISearchOrderService {
    public static volatile SearchOrderServiceImpl LIZ;

    public static SearchOrderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchOrderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchOrderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ISearchOrderService
    public final C338280D7v LIZ() {
        return new C338280D7v();
    }
}
