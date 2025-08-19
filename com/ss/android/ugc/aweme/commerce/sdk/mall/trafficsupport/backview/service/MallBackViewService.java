package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.service;

import X.C0NF1;
import com.ss.android.ugc.aweme.commerce.service.IMallBackViewService;

/* loaded from: classes7.dex */
public final class MallBackViewService implements IMallBackViewService {
    public static volatile MallBackViewService LIZ;

    public static MallBackViewService LIZIZ() {
        if (LIZ == null) {
            synchronized (MallBackViewService.class) {
                if (LIZ == null) {
                    LIZ = new MallBackViewService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.IMallBackViewService
    public final boolean LIZ(String str) {
        return C0NF1.LIZ(str);
    }
}
