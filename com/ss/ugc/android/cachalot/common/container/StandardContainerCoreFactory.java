package com.ss.ugc.android.cachalot.common.container;

import X.C0ZF2;
import X.C0ZF3;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StandardContainerCoreFactory implements ContainerCore.Factory {
    public static volatile StandardContainerCoreFactory LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "cachalot.container.standard";

    public static StandardContainerCoreFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (StandardContainerCoreFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new StandardContainerCoreFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final String getBusinessName() {
        return this.LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final String getContainerName() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final ContainerCore LIZ(CachalotContext cachalotContext, Integer num) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        C0ZF3 c0zf3 = new C0ZF3(cachalotContext.LIZJ, cachalotContext.LIZ.LIZLLL, num);
        c0zf3.LJJIJLIJ(cachalotContext);
        c0zf3.i = new C0ZF2(cachalotContext);
        return c0zf3;
    }
}
