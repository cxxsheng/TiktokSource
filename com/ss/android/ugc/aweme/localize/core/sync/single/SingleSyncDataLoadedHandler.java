package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C376740Ej7;
import X.C376750Ej8;
import X.InterfaceC376730Ej6;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class SingleSyncDataLoadedHandler implements InterfaceC376730Ej6 {
    public final C376740Ej7 LIZ;

    public SingleSyncDataLoadedHandler(C376740Ej7 syncContext) {
        Intrinsics.checkNotNullParameter(syncContext, "syncContext");
        this.LIZ = syncContext;
    }

    @Override // X.InterfaceC376730Ej6
    public final Object LIZ(C376750Ej8 c376750Ej8, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SingleSyncDataLoadedHandler$onDataFetch$2(this, c376750Ej8, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
