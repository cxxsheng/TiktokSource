package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import X.RunnableC1292760jdX;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallWidgetBootService;

/* loaded from: classes19.dex */
public final class ECMallWidgetBootService implements IECMallWidgetBootService {
    public static volatile ECMallWidgetBootService LIZ;

    public static ECMallWidgetBootService LIZIZ() {
        if (LIZ == null) {
            synchronized (ECMallWidgetBootService.class) {
                if (LIZ == null) {
                    LIZ = new ECMallWidgetBootService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallWidgetBootService
    public final RunnableC1292760jdX LIZ(boolean z) {
        return new RunnableC1292760jdX(z);
    }
}
