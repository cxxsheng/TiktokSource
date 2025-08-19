package com.ss.android.ugc.aweme.promotion.monitor;

import X.C2238311CcM;
import X.InterfaceC1328090kYW;
import com.ss.android.ugc.aweme.promotion.api.monitor.IInteractPromotionMonitorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class InteractPromotionMonitorServiceImpl implements IInteractPromotionMonitorService {
    public static volatile InteractPromotionMonitorServiceImpl LIZ;

    public static InteractPromotionMonitorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (InteractPromotionMonitorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InteractPromotionMonitorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.monitor.IInteractPromotionMonitorService
    public final InterfaceC1328090kYW getMonitor() {
        if (Intrinsics.areEqual("profile_visitor", "profile_visitor")) {
            return new C2238311CcM();
        }
        return new C2238311CcM();
    }
}
