package com.ss.android.ugc.aweme.localize.service.init;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class DataMigrate {
    public boolean LIZ;

    public final Object LIZ(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DataMigrate$start$2(this, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
