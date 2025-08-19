package com.ss.android.ugc.aweme.topic.util;

/* loaded from: classes22.dex */
public final class ShootUtils {
    public static final ShootUtils LIZ = new ShootUtils();

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(android.content.Context r10, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.composer.ICallbackService> r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.topic.util.ShootUtils$callbackService$1
            if (r0 == 0) goto La1
            r4 = r11
            com.ss.android.ugc.aweme.topic.util.ShootUtils$callbackService$1 r4 = (com.ss.android.ugc.aweme.topic.util.ShootUtils$callbackService$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r6 = 2
            r3 = 1
            r8 = 0
            if (r0 == 0) goto L2b
            if (r0 == r3) goto L4e
            if (r0 != r6) goto Lb5
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.services.AsyncAVService r1 = (com.ss.android.ugc.aweme.services.AsyncAVService) r1
            if (r1 != 0) goto La8
            return r8
        L2b:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r10 instanceof android.app.Activity
            if (r0 == 0) goto Lbd
            if (r10 == 0) goto Lbd
            com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 0
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r1.asyncSpi(r0)
            r2.withDialog(r10)
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 1084(0x43c, float:1.519E-42)
            r1.<init>(r2, r0)
            r4.label = r3
            java.lang.Object r3 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r4, r1)
            if (r3 != r5) goto L57
            return r5
        L4e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r3 = r1.m1875unboximpl()
        L57:
            java.lang.Throwable r7 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r7 == 0) goto L8a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AsyncService "
            r1.append(r0)
            java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "CategoryServices: "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r7, r0)
        L8a:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 == 0) goto L91
            r3 = r8
        L91:
            com.ss.android.ugc.aweme.services.IExternalService r3 = (com.ss.android.ugc.aweme.services.IExternalService) r3
            if (r3 != 0) goto L96
            return r8
        L96:
            r4.label = r6
            java.lang.String r0 = "topic_feature"
            java.lang.Object r1 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r3, r0, r4)
            if (r1 != r5) goto L26
            return r5
        La1:
            com.ss.android.ugc.aweme.topic.util.ShootUtils$callbackService$1 r4 = new com.ss.android.ugc.aweme.topic.util.ShootUtils$callbackService$1
            r4.<init>(r9, r11)
            goto L12
        La8:
            com.ss.android.ugc.aweme.services.external.IUIService r0 = r1.uiService()
            com.ss.android.ugc.aweme.services.composer.IComposerService r0 = r0.composerService()
            com.ss.android.ugc.aweme.services.composer.ICallbackService r0 = r0.callbackService()
            return r0
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lbd:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.util.ShootUtils.LIZ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
