package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.InterfaceC376730Ej6;
import X.InterfaceC377010EjY;
import X.InterfaceC377060Ejd;

/* loaded from: classes54.dex */
public final class SingleSyncNode implements InterfaceC377010EjY {
    public InterfaceC376730Ej6 LIZ;
    public InterfaceC377060Ejd LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d8  */
    @Override // X.InterfaceC377010EjY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C376740Ej7 r26, X.C376820EjF r27, kotlin.coroutines.Continuation<? super X.C377040Ejb> r28) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode.LIZ(X.0Ej7, X.0EjF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r8, X.C376740Ej7 r9, com.ss.android.ugc.aweme.localize.core.sync.SyncQuantityMode r10, kotlin.coroutines.Continuation<? super X.C377050Ejc> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$syncOneTable$1
            if (r0 == 0) goto L75
            r5 = r11
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$syncOneTable$1 r5 = (com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$syncOneTable$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L75
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 == r1) goto L28
            if (r0 != r6) goto L7b
            java.lang.Object r3 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            return r3
        L28:
            java.lang.Object r8 = r5.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode r1 = (com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L51
        L34:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0Ejd r0 = r7.LIZIZ
            if (r0 == 0) goto L3e
            r0.onStart(r8)
        L3e:
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher r0 = new com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher
            r0.<init>(r8, r9, r10)
            r5.L$0 = r7
            r5.L$1 = r8
            r5.label = r1
            java.lang.Object r2 = r0.LIZIZ(r5)
            if (r2 != r4) goto L50
            return r4
        L50:
            r1 = r7
        L51:
            r3 = r2
            X.0Ejc r3 = (X.C377050Ejc) r3
            X.0Ejd r0 = r1.LIZIZ
            if (r0 == 0) goto L5b
            r0.onFinish(r8)
        L5b:
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L27
            X.0Ej8 r2 = r3.LIZIZ
            if (r2 == 0) goto L27
            X.0Ej6 r1 = r1.LIZ
            if (r1 == 0) goto L27
            r5.L$0 = r3
            r0 = 0
            r5.L$1 = r0
            r5.label = r6
            java.lang.Object r0 = r1.LIZ(r2, r5)
            if (r0 != r4) goto L27
            return r4
        L75:
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$syncOneTable$1 r5 = new com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$syncOneTable$1
            r5.<init>(r7, r11)
            goto L12
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode.LIZIZ(java.lang.String, X.0Ej7, com.ss.android.ugc.aweme.localize.core.sync.SyncQuantityMode, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
