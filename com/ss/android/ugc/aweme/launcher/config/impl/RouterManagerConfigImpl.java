package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C2249181Ctt;
import X.InterfaceC2249141Ctp;
import X.InterfaceC2249151Ctq;
import com.ss.android.ugc.aweme.app.IInitAllService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.router.IRouterManagerConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class RouterManagerConfigImpl implements IRouterManagerConfig {
    public static RouterManagerConfigImpl LIZJ() {
        return new RouterManagerConfigImpl();
    }

    @Override // com.ss.android.ugc.aweme.router.IRouterManagerConfig
    public final InterfaceC2249151Ctq LIZIZ() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.router.IRouterManagerConfig
    public final List<InterfaceC2249141Ctp> LIZ() {
        C2249181Ctt c2249181CttLJIIIIZZ;
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null && (c2249181CttLJIIIIZZ = iInitAllServiceLJJI.LJIIIIZZ()) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c2249181CttLJIIIIZZ);
            return arrayList;
        }
        return null;
    }
}
