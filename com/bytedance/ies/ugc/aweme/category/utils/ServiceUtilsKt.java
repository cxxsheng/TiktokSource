package com.bytedance.ies.ugc.aweme.category.utils;

/* loaded from: classes2.dex */
public final class ServiceUtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(com.ss.android.ugc.aweme.services.IExternalService r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.AsyncAVService> r7) {
        /*
            boolean r0 = r7 instanceof com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt$asyncAVService$1
            if (r0 == 0) goto L4f
            r4 = r7
            com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt$asyncAVService$1 r4 = (com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt$asyncAVService$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L3d
            if (r0 != r2) goto L55
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r2 = r1.m1875unboximpl()
        L28:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r1 == 0) goto L35
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
            java.lang.String r0 = "CategoryServices: IExternalService asyncAVService"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r1, r0)
        L35:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L3c
            r2 = 0
        L3c:
            return r2
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.ALambdaS135S1100000_9 r1 = new kotlin.jvm.internal.ALambdaS135S1100000_9
            r0 = 2
            r1.<init>(r5, r6, r0)
            r4.label = r2
            java.lang.Object r2 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r4, r1)
            if (r2 != r3) goto L28
            return r3
        L4f:
            com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt$asyncAVService$1 r4 = new com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt$asyncAVService$1
            r4.<init>(r7)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(com.ss.android.ugc.aweme.services.IExternalService, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
