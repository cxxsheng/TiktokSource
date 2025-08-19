package com.ss.android.ugc.aweme.localize.core.recovery;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizeRecovery {
    public static Object LIZ(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeRecovery$resetDatabase$2(null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009b -> B:12:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super X.C376500Eij> r17) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation r8, kotlin.jvm.functions.Function1 r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetWithDelay$1
            if (r0 == 0) goto L5c
            r5 = r8
            com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetWithDelay$1 r5 = (com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetWithDelay$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r6 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 3
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L2b
            if (r1 == r0) goto L3b
            if (r1 == r2) goto L4e
            if (r1 != r3) goto L62
            kotlin.ResultKt.throwOnFailure(r6)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r6)
            r5.L$0 = r9
            r5.label = r0
            r0 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r4) goto L42
            return r4
        L3b:
            java.lang.Object r9 = r5.L$0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            kotlin.ResultKt.throwOnFailure(r6)
        L42:
            r0 = 0
            r5.L$0 = r0
            r5.label = r2
            java.lang.Object r0 = r9.invoke(r5)
            if (r0 != r4) goto L51
            return r4
        L4e:
            kotlin.ResultKt.throwOnFailure(r6)
        L51:
            r5.label = r3
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r4) goto L28
            return r4
        L5c:
            com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetWithDelay$1 r5 = new com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetWithDelay$1
            r5.<init>(r7, r8)
            goto L12
        L62:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery.LIZJ(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    public static Object LIZIZ(LocalizeRecovery localizeRecovery, String str, Continuation continuation) {
        localizeRecovery.getClass();
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeRecovery$resetTable$2(str, true, null), continuation);
    }
}
