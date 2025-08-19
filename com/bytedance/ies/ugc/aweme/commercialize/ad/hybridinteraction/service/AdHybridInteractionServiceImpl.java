package com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.service;

import X.C146D;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.AdHybridInteractionComponent;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdHybridInteractionServiceImpl implements IAdHybridInteractionService {
    public static volatile AdHybridInteractionServiceImpl LIZIZ;

    public static AdHybridInteractionServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (AdHybridInteractionServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdHybridInteractionServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionService
    public final AdHybridInteractionComponent LIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdHybridInteractionComponent(provider);
    }
}
