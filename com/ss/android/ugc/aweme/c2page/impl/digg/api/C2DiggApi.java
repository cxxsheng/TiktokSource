package com.ss.android.ugc.aweme.c2page.impl.digg.api;

/* loaded from: classes13.dex */
public final class C2DiggApi {
    public static final C2DiggApi LIZ = new C2DiggApi();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1BC6 r9, kotlin.coroutines.Continuation<? super X.C01GY> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$1
            if (r0 == 0) goto L84
            r6 = r10
            com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$1 r6 = (com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L84
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L40
            if (r0 != r5) goto L8a
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            androidx.core.util.Pair r1 = (androidx.core.util.Pair) r1
            X.01GY r3 = new X.01GY
            F r2 = r1.first
            java.lang.String r0 = "first"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            S r1 = r1.second
            java.lang.String r0 = "second"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            r3.<init>(r2, r0)
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef
            r4.<init>()
            java.lang.String r0 = r9.LIZJ
            int r0 = X.C16EP.LIZ(r0)
            r4.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.lang.String r0 = X.C1006140cBF.LJIIJJI()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L7d
            java.lang.String r1 = X.C1006140cBF.LIZJ()
            java.lang.String r0 = "getCurrentCityCode(...)"
        L65:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.element = r1
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$pair$1 r1 = new com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$pair$1
            r0 = 0
            r1.<init>(r9, r4, r3, r0)
            r6.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r1 != r7) goto L22
            return r7
        L7d:
            java.lang.String r1 = X.C1006140cBF.LJIIJJI()
            java.lang.String r0 = "getSelectCityCode(...)"
            goto L65
        L84:
            com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$1 r6 = new com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$1
            r6.<init>(r8, r10)
            goto L12
        L8a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi.LIZ(X.1BC6, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
