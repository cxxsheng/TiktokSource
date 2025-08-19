package com.ss.android.ugc.aweme.utils;

/* loaded from: classes22.dex */
public final class EffectUtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(android.content.Context r9, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder, kotlin.Unit> r10, kotlin.coroutines.Continuation<? super X.C0GU1> r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.utils.EffectUtilsKt$obtainEffectPlatform$1
            if (r0 == 0) goto Lb3
            r5 = r11
            com.ss.android.ugc.aweme.utils.EffectUtilsKt$obtainEffectPlatform$1 r5 = (com.ss.android.ugc.aweme.utils.EffectUtilsKt$obtainEffectPlatform$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb3
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 2
            r7 = 1
            r3 = 0
            if (r0 == 0) goto L27
            if (r0 == r7) goto L45
            if (r0 != r4) goto Lba
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 0
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r1.asyncSpi(r0)
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 1106(0x452, float:1.55E-42)
            r1.<init>(r2, r0)
            r5.L$0 = r9
            r5.L$1 = r10
            r5.label = r7
            java.lang.Object r7 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r5, r1)
            if (r7 != r6) goto L56
            return r6
        L45:
            java.lang.Object r10 = r5.L$1
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r9 = r5.L$0
            android.content.Context r9 = (android.content.Context) r9
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r7 = r1.m1875unboximpl()
        L56:
            java.lang.Throwable r8 = kotlin.Result.m1869exceptionOrNullimpl(r7)
            if (r8 == 0) goto L89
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
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r8, r0)
        L89:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 == 0) goto L90
            r7 = r3
        L90:
            com.ss.android.ugc.aweme.services.IExternalService r7 = (com.ss.android.ugc.aweme.services.IExternalService) r7
            if (r7 != 0) goto L95
            return r3
        L95:
            com.ss.android.ugc.aweme.services.external.ability.IAbilityService r0 = r7.abilityService()
            com.ss.android.ugc.aweme.services.external.ability.IAVEffectService r2 = r0.effectService()
            android.content.Context r1 = r9.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.L$0 = r3
            r5.L$1 = r3
            r5.label = r4
            java.lang.Object r1 = LIZ(r2, r1, r10, r5)
            if (r1 != r6) goto L26
            return r6
        Lb3:
            com.ss.android.ugc.aweme.utils.EffectUtilsKt$obtainEffectPlatform$1 r5 = new com.ss.android.ugc.aweme.utils.EffectUtilsKt$obtainEffectPlatform$1
            r5.<init>(r11)
            goto L12
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.EffectUtilsKt.LIZIZ(android.content.Context, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(com.ss.android.ugc.aweme.services.external.ability.IAVEffectService r5, android.content.Context r6, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super X.C0GU1> r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.utils.EffectUtilsKt$buildEffectPlatformSuspend$1
            if (r0 == 0) goto L43
            r4 = r8
            com.ss.android.ugc.aweme.utils.EffectUtilsKt$buildEffectPlatformSuspend$1 r4 = (com.ss.android.ugc.aweme.utils.EffectUtilsKt$buildEffectPlatformSuspend$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto L49
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r1 = r1.m1875unboximpl()
        L28:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L2f
            r1 = 0
        L2f:
            return r1
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.ALambdaS235S0300000_12 r1 = new kotlin.jvm.internal.ALambdaS235S0300000_12
            r0 = 107(0x6b, float:1.5E-43)
            r1.<init>(r5, r6, r7, r0)
            r4.label = r2
            java.lang.Object r1 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r4, r1)
            if (r1 != r3) goto L28
            return r3
        L43:
            com.ss.android.ugc.aweme.utils.EffectUtilsKt$buildEffectPlatformSuspend$1 r4 = new com.ss.android.ugc.aweme.utils.EffectUtilsKt$buildEffectPlatformSuspend$1
            r4.<init>(r8)
            goto L12
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.EffectUtilsKt.LIZ(com.ss.android.ugc.aweme.services.external.ability.IAVEffectService, android.content.Context, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
