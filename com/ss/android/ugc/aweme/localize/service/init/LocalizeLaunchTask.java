package com.ss.android.ugc.aweme.localize.service.init;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class LocalizeLaunchTask {
    public static boolean LJFF;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(282));
    public boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C376740Ej7 r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$1
            if (r0 == 0) goto L4b
            r4 = r9
            com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$1 r4 = (com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L39
            if (r0 != r1) goto L51
            boolean r8 = r4.Z$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            if (r8 == 0) goto L36
            kotlinx.coroutines.CoroutineScope r0 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools.LIZ()
            r1 = 0
            com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$2 r3 = new com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$2
            r3.<init>(r1)
            r4 = 3
            r2 = r1
            r5 = r1
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r3)
            r6.LIZIZ = r1
            com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager r0 = com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager.LIZ
            r4.Z$0 = r8
            r4.label = r1
            java.lang.Object r0 = com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager.LIZ(r7, r4)
            if (r0 != r2) goto L24
            return r2
        L4b:
            com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$1 r4 = new com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$syncData$1
            r4.<init>(r6, r9)
            goto L12
        L51:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask.LIZ(X.0Ej7, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
