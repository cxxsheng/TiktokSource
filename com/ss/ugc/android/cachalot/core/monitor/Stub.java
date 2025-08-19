package com.ss.ugc.android.cachalot.core.monitor;

import X.C0ZER;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Stub implements ICachalotDowngrade {
    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final void LIZ(C0ZER cardInfo, int i, int i2, Throwable exception) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final void LIZIZ(C0ZER cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final int LIZJ() {
        return 0;
    }
}
