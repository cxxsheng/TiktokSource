package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C788130Up6;
import X.InterfaceC987890bho;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2HalfScreenServiceImpl implements INearbyC2HalfScreenService {
    public static volatile NearbyC2HalfScreenServiceImpl LIZ;

    public static NearbyC2HalfScreenServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyC2HalfScreenServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2HalfScreenServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.INearbyC2HalfScreenService
    public final InterfaceC987890bho LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC987890bho) C788130Up6.LJFF(InterfaceC987890bho.class, lifecycleOwner);
    }
}
