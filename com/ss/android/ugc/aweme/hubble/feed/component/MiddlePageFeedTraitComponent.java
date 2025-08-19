package com.ss.android.ugc.aweme.hubble.feed.component;

import X.C1B8J;
import X.C569080MDn;
import X.InterfaceC1231840i3H;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.api.IC2SearchMiddlePageTraitService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2SearchMiddlePageTraitServiceImpl;

/* loaded from: classes20.dex */
public final class MiddlePageFeedTraitComponent extends C1B8J implements InterfaceC1231840i3H {
    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        IC2SearchMiddlePageTraitService iC2SearchMiddlePageTraitServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2SearchMiddlePageTraitService.class, false);
        if (serviceFromMap != null) {
            iC2SearchMiddlePageTraitServiceLIZJ = (IC2SearchMiddlePageTraitService) serviceFromMap;
        } else {
            iC2SearchMiddlePageTraitServiceLIZJ = C2SearchMiddlePageTraitServiceImpl.LIZJ();
        }
        iC2SearchMiddlePageTraitServiceLIZJ.LIZIZ(C569080MDn.LIZ(LJIILIIL()));
    }
}
