package com.ss.android.ugc.aweme.localize.core.sync;

import X.C376740Ej7;
import X.C376770EjA;
import X.C376880EjL;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizeSyncManager {
    public static final LocalizeSyncManager LIZ = new LocalizeSyncManager();
    public static final C376770EjA LIZIZ = new C376770EjA();

    public static Object LIZ(C376740Ej7 c376740Ej7, Continuation continuation) {
        if (!LocalizeUtils.LIZJ()) {
            return Unit.INSTANCE;
        }
        LocalizeLog.LIZ().LIZ(C376880EjL.LIZIZ, "startBatchSyncByPlan");
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeSyncManager$startBatchSyncByPlan$2(c376740Ej7, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C376740Ej7 r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$1
            if (r0 == 0) goto L56
            r6 = r9
            com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$1 r6 = (com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L56
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2a
            if (r0 != r4) goto L5c
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            X.0EjA r1 = com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager.LIZIZ
            r0 = 0
            r1.LIZ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0EjA r3 = com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager.LIZIZ
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L36
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            X.0EjS r2 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZ()
            X.0EjL r1 = X.C376880EjL.LIZIZ
            java.lang.String r0 = "stage:startSyncPlan for single_mode"
            r2.LIZ(r1, r0)
            r3.LIZ = r4
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$2 r1 = new com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$2
            r0 = 0
            r1.<init>(r8, r0)
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L22
            return r5
        L56:
            com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$1 r6 = new com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$1
            r6.<init>(r7, r9)
            goto L12
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager.LIZIZ(X.0Ej7, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
