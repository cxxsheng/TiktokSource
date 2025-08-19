package com.ss.android.ugc.aweme.commerce.sdk.image;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$init$1", f = "ECHostDynamicOptService.kt", i = {1}, l = {50, 51}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class ECHostDynamicOptService$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;

    public ECHostDynamicOptService$init$1(Continuation<? super ECHostDynamicOptService$init$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECHostDynamicOptService$init$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r1 = 2
            r3 = 1
            if (r0 == 0) goto L6d
            if (r0 == r3) goto L7b
            if (r0 != r1) goto Lbc
            java.lang.Object r5 = r6.L$0
            X.037Q r5 = (X.C037Q) r5
            kotlin.ResultKt.throwOnFailure(r7)
        L15:
            java.util.Map r7 = (java.util.Map) r7
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.a
            r0.getClass()
            java.util.HashMap r1 = new java.util.HashMap
            if (r7 != 0) goto L6b
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L24:
            r1.<init>(r0)
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.c = r1
            java.util.HashMap r1 = new java.util.HashMap
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r1.<init>(r0)
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.d = r1
            if (r5 == 0) goto Lb9
            boolean r0 = r5.LIZIZ()
            if (r0 != r3) goto L94
            java.util.HashMap r4 = new java.util.HashMap
            java.util.Map<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.d
            r4.<init>(r0)
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L4b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r0)
            if (r0 == 0) goto L4b
            r4.put(r1, r0)
            goto L4b
        L6b:
            r0 = r7
            goto L24
        L6d:
            kotlin.ResultKt.throwOnFailure(r7)
            X.037Q r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECImageDynamicHostsOptConfigExperiment.LIZ
            r6.label = r3
            java.lang.Object r7 = com.ss.android.ugc.aweme.commerce.sdk.image.ECImageDynamicHostsOptConfigExperiment.LIZ(r6)
            if (r7 != r2) goto L7e
            return r2
        L7b:
            kotlin.ResultKt.throwOnFailure(r7)
        L7e:
            X.037Q r7 = (X.C037Q) r7
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.a
            r6.L$0 = r7
            r6.label = r1
            java.lang.Object r0 = r0.LIZ(r6)
            if (r0 != r2) goto L8d
            return r2
        L8d:
            r5 = r7
            r7 = r0
            goto L15
        L90:
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.d = r4
            if (r5 == 0) goto Lb9
        L94:
            boolean r0 = r5.LIZ()
            if (r0 != r3) goto Lb9
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.a
            r0.getClass()
            com.ss.android.ugc.aweme.utils.ActivityStack.addAppBackGroundListener(r0)
            boolean r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.g
            if (r0 != 0) goto Lb9
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.g = r3
            com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
            com.ss.android.ugc.aweme.lego.Lego$Transaction r1 = r0.transaction()
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$commitRefreshHostsRecordTask$1 r0 = new com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$commitRefreshHostsRecordTask$1
            r0.<init>()
            r1.add(r0)
            r1.commit()
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$init$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
