package com.ss.android.ugc.aweme.homepage.operation.business.lottie.activity;

import X.C2023007pR;
import X.C2248821CtJ;
import X.C561660Lth;
import X.InterfaceC1094880eUN;
import X.InterfaceC561550LtW;
import com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HomeTabOfflineServiceImpl implements IHomeTabOfflineService {
    public static volatile HomeTabOfflineServiceImpl LIZJ;
    public final List<String> LIZ = new ArrayList();
    public final List<InterfaceC1094880eUN> LIZIZ = new ArrayList();

    public static HomeTabOfflineServiceImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (HomeTabOfflineServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new HomeTabOfflineServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public HomeTabOfflineServiceImpl() {
        InterfaceC561550LtW interfaceC561550LtW = new InterfaceC561550LtW() { // from class: X.1CtQ
            @Override // X.InterfaceC561550LtW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC561550LtW
            public final String LIZLLL() {
                return "tab_config";
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZ(InterfaceC807002yn interfaceC807002yn) {
                C2023007pR c2023007pR;
                if ((interfaceC807002yn instanceof C2023007pR) && (c2023007pR = (C2023007pR) interfaceC807002yn) != null) {
                    this.LIZ.LJ(c2023007pR);
                }
            }
        };
        C561660Lth c561660Lth = C561660Lth.LIZIZ;
        c561660Lth.LIZIZ(interfaceC561550LtW);
        c561660Lth.LIZ(new ALambdaS932S0100000_48(this, 153));
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final void LIZ(C2248821CtJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            if (((ArrayList) this.LIZIZ).contains(listener)) {
                ((ArrayList) this.LIZIZ).remove(listener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final boolean LIZIZ(String tabIds) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        synchronized (this) {
            zContains = ((ArrayList) this.LIZ).contains(tabIds);
        }
        return zContains;
    }

    public final void LJ(C2023007pR c2023007pR) {
        Set<String> setKeySet;
        Map<String, Object> mapLIZ = c2023007pR.LIZ();
        if (mapLIZ != null && (setKeySet = mapLIZ.keySet()) != null) {
            synchronized (this) {
                ((ArrayList) this.LIZ).clear();
                ((ArrayList) this.LIZ).addAll(setKeySet);
                Iterator it = ((ArrayList) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1094880eUN) it.next()).LIZ(this.LIZ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final void LIZJ(C2248821CtJ listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            ((ArrayList) this.LIZIZ).add(listener);
            if (z) {
                listener.LIZ(this.LIZ);
            }
        }
    }
}
