package com.bytedance.android.shopping.mall.feed;

import X.C361470Dza;
import X.InterfaceC361500Dzd;
import com.bytedance.android.ec.hybrid.service.IECMallFeedServiceAdApter;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECMallFeedServiceAdapter implements IECMallFeedServiceAdApter {
    public static volatile ECMallFeedServiceAdapter LIZ;

    public static ECMallFeedServiceAdapter LIZIZ() {
        if (LIZ == null) {
            synchronized (ECMallFeedServiceAdapter.class) {
                if (LIZ == null) {
                    LIZ = new ECMallFeedServiceAdapter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECMallFeedServiceAdApter
    public final InterfaceC361500Dzd LIZ(C361470Dza config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
        if (iECMallFeedServiceLIZJ != null) {
            return iECMallFeedServiceLIZJ.LIZ(config);
        }
        return null;
    }
}
