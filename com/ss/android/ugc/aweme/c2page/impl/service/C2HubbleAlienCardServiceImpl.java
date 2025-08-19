package com.ss.android.ugc.aweme.c2page.impl.service;

import X.C0ME3;
import X.C1BBR;
import X.C1BBY;
import com.ss.android.ugc.aweme.c2page.api.IC2HubbleAlienCardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2HubbleAlienCardServiceImpl implements IC2HubbleAlienCardService {
    public static volatile C2HubbleAlienCardServiceImpl LIZIZ;

    public static C2HubbleAlienCardServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (C2HubbleAlienCardServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2HubbleAlienCardServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2HubbleAlienCardService
    public final C1BBY I4(C0ME3 pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return C1BBR.LJI(pageContext);
    }
}
