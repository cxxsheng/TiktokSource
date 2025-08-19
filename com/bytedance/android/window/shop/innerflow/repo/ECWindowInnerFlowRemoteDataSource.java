package com.bytedance.android.window.shop.innerflow.repo;

/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRemoteDataSource {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowCartInfoDTO> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1
            if (r0 == 0) goto L21
            r4 = r7
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1 r4 = (com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            goto L46
        L21:
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1 r4 = new com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1
            r4.<init>(r6, r7)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0NU3 r0 = com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowApi.LIZ     // Catch: java.lang.Throwable -> L4f
            r0.getClass()     // Catch: java.lang.Throwable -> L4f
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowApi r0 = X.C0NU3.LIZIZ     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L44
            r4.label = r1     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r3 = r0.getInnerFlowCartInfo(r4)     // Catch: java.lang.Throwable -> L4f
            if (r3 != r2) goto L49
            return r2
        L44:
            r3 = r5
            goto L4b
        L46:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L4f
        L49:
            com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowCartInfoDTO r3 = (com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowCartInfoDTO) r3     // Catch: java.lang.Throwable -> L4f
        L4b:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L4f
            goto L62
        L4f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.wi.sho1.inn5.rep3.ecw"
            java.lang.String r0 = "gsho1car1i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L62:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto L69
            return r3
        L69:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam r17, kotlin.coroutines.Continuation<? super com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO> r18) {
        /*
            r16 = this;
            r3 = r18
            boolean r0 = r3 instanceof com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1
            if (r0 == 0) goto L23
            r15 = r3
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1 r15 = (com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1) r15
            int r2 = r15.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r15.label = r2
        L14:
            java.lang.Object r3 = r15.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r13 = 0
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            goto L73
        L23:
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1 r15 = new com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1
            r0 = r16
            r15.<init>(r0, r3)
            goto L14
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0NU3 r0 = com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowApi.LIZ     // Catch: java.lang.Throwable -> L7c
            r0.getClass()     // Catch: java.lang.Throwable -> L7c
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowApi r3 = X.C0NU3.LIZIZ     // Catch: java.lang.Throwable -> L7c
            if (r3 == 0) goto L71
            java.lang.String r4 = r17.getSecAuthorId()     // Catch: java.lang.Throwable -> L7c
            int r5 = r17.getInnerFlowType()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r6 = r17.getCustomId()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = r17.getPromotionId()     // Catch: java.lang.Throwable -> L7c
            java.lang.StringBuilder r0 = r17.getFilterPromotionIds()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r8 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            long r9 = r17.getPageNum()     // Catch: java.lang.Throwable -> L7c
            int r0 = r17.getPageSize()     // Catch: java.lang.Throwable -> L7c
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r12 = r17.getPassThroughApi()     // Catch: java.lang.Throwable -> L7c
            r15.label = r1     // Catch: java.lang.Throwable -> L7c
            r14 = r13
            java.lang.Object r3 = r3.getInnerFlowData(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L7c
            if (r3 != r2) goto L76
            return r2
        L71:
            r3 = r13
            goto L78
        L73:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L7c
        L76:
            com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO r3 = (com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO) r3     // Catch: java.lang.Throwable -> L7c
        L78:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L7c
            goto L8f
        L7c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.wi.sho1.inn5.rep3.ecw"
            java.lang.String r0 = "ginnflo1d"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L8f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto L96
            return r3
        L96:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource.LIZ(com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
