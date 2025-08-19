package com.ss.ugc.android.cachalot.common.container;

import X.C0Z6O;
import X.C0ZF2;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SingleCardContainerCoreFactory implements ContainerCore.Factory {
    public static volatile SingleCardContainerCoreFactory LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "cachalot.container.single_card";

    public static SingleCardContainerCoreFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (SingleCardContainerCoreFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SingleCardContainerCoreFactory();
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
        C0Z6O c0z6o = new C0Z6O(cachalotContext.LIZJ);
        c0z6o.h = cachalotContext;
        new C0ZF2(cachalotContext);
        return c0z6o;
    }
}
