package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* loaded from: classes54.dex */
public final class SolariaNearLineRequest {
    public static final SolariaNearLineRequest LIZ = new SolariaNearLineRequest();
    public static final SolariaNearLineRequest$tagContextProvider$1 LIZIZ = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$tagContextProvider$1
        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            return 0;
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody r6, kotlin.coroutines.Continuation<? super kotlin.Result<com.google.gson.JsonObject>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$executeApiCall$1
            if (r0 == 0) goto L20
            r4 = r7
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$executeApiCall$1 r4 = (com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$executeApiCall$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L26
            goto L5b
        L20:
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$executeApiCall$1 r4 = new com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$executeApiCall$1
            r4.<init>(r5, r7)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.quota.BDNetworkTagManager r1 = com.ss.android.ugc.quota.BDNetworkTagManager.getInstance()     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$tagContextProvider$1 r0 = com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest.LIZIZ     // Catch: java.lang.Throwable -> L64
            android.util.Pair r0 = r1.buildBDNetworkTag(r0)     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L43
            java.lang.Object r1 = r0.second     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto L45
        L43:
            java.lang.String r1 = ""
        L45:
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi$Companion r0 = com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi.LIZ     // Catch: java.lang.Throwable -> L64
            r0.getClass()     // Catch: java.lang.Throwable -> L64
            kotlin.Lazy<com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi> r0 = com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi.Companion.LIZIZ     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi r0 = (com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineApi) r0     // Catch: java.lang.Throwable -> L64
            r4.label = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r0.requestNearLine(r1, r6, r4)     // Catch: java.lang.Throwable -> L64
            if (r1 != r3) goto L5e
            return r3
        L5b:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L64
        L5e:
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Throwable -> L64
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L64
            return r1
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ml.fea.por.nea59.sol4"
            java.lang.String r2 = "exeapical13ialu"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest.LIZ(com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
