package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1071570dsm;
import X.InterfaceC1074910dyA;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosVHComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosVHComponentFactory implements IFlowPhotosVHComponentFactory {
    public static AdFlowPhotosVHComponentFactory LIZJ() {
        return new AdFlowPhotosVHComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosVHComponentFactory
    public final boolean LIZIZ(C1071570dsm cardConfig) {
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        return cardConfig.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosVHComponentFactory
    public final AdFlowPhotosVHComponent LIZ(InterfaceC1074910dyA vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        return new AdFlowPhotosVHComponent(vhContext);
    }
}
