package com.bytedance.locallife.aweme.groupon.container.api.service;

import X.C788130Up6;
import X.C990460blx;
import X.InterfaceC972900bJd;
import X.InterfaceC973680bKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2PageServiceImpl implements INearbyC2PageService {
    public static volatile NearbyC2PageServiceImpl LIZ;

    public static NearbyC2PageServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyC2PageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2PageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2PageService
    public final InterfaceC972900bJd LIZ(InterfaceC973680bKt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = context.getLifecycleOwner();
        c788130Up6.getClass();
        return (InterfaceC972900bJd) C788130Up6.LJFF(InterfaceC972900bJd.class, lifecycleOwner);
    }
}
