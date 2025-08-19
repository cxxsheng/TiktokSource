package com.ss.android.ugc.aweme.impl;

import X.C465560I7j;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend;

/* loaded from: classes3.dex */
public final class PerfOptimizeDependImpl implements IPerfOptimizeDepend {
    public static volatile PerfOptimizeDependImpl LIZ;

    public static PerfOptimizeDependImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PerfOptimizeDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new PerfOptimizeDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend
    public final boolean isGuestMode() {
        return ComplianceServiceProvider.businessService().isGuestMode();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend
    public final boolean isTeenModeON() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend
    public final void LIZ() {
        C465560I7j c465560I7j;
        if (C465560I7j.LIZJ != null) {
            c465560I7j = C465560I7j.LIZJ;
        } else {
            synchronized (C465560I7j.class) {
                if (C465560I7j.LIZJ == null) {
                    C465560I7j.LIZJ = new C465560I7j();
                }
            }
            c465560I7j = C465560I7j.LIZJ;
        }
        c465560I7j.LIZIZ.LJFF("scene_enter_live");
    }
}
