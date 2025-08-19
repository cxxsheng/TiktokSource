package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C8397039s;
import com.bytedance.android.shopping.api.mall.IECMallDeliveryService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECMallDeliveryService implements IECMallDeliveryService {
    public static volatile ECMallDeliveryService LIZ;

    public static ECMallDeliveryService LIZIZ() {
        if (LIZ == null) {
            synchronized (ECMallDeliveryService.class) {
                if (LIZ == null) {
                    LIZ = new ECMallDeliveryService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallDeliveryService
    public final void LIZ(String url, String pageName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        EventBusWrapper.post(new C8397039s(url, pageName));
    }
}
