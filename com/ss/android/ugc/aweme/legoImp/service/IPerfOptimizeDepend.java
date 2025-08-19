package com.ss.android.ugc.aweme.legoImp.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.impl.PerfOptimizeDependImpl;

/* loaded from: classes21.dex */
public interface IPerfOptimizeDepend {
    void LIZ();

    boolean isGuestMode();

    boolean isTeenModeON();

    /* renamed from: com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend$-CC, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class CC {
        public static IPerfOptimizeDepend get() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPerfOptimizeDepend.class, false);
            if (serviceFromMap != null) {
                return (IPerfOptimizeDepend) serviceFromMap;
            }
            return PerfOptimizeDependImpl.LIZIZ();
        }
    }
}
