package com.bytedance.locallife.aweme.groupon.container.api.service;

import X.C788130Up6;
import X.InterfaceC985000bd9;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2LiveServiceImpl implements INearbyC2LiveService {
    public static volatile NearbyC2LiveServiceImpl LIZ;

    public static NearbyC2LiveServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyC2LiveServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2LiveServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2LiveService
    public final InterfaceC985000bd9 LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC985000bd9) C788130Up6.LJFF(InterfaceC985000bd9.class, lifecycleOwner);
    }
}
