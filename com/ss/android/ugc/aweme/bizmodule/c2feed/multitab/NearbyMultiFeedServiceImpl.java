package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab;

import X.C788130Up6;
import X.C990460blx;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMultiFeedServiceImpl implements INearbyMultiFeedService {
    public static volatile NearbyMultiFeedServiceImpl LIZ;

    public static NearbyMultiFeedServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (NearbyMultiFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyMultiFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService
    public final InterfaceC975880bOR LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC975880bOR) C788130Up6.LJFF(InterfaceC975880bOR.class, lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService
    public final void LIZIZ(InterfaceC973680bKt context, InterfaceC975880bOR impl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(impl, "impl");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = context.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC975880bOR.class, impl, lifecycleOwner);
    }
}
