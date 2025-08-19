package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$init$1", f = "PreConnectInitTask.kt", i = {}, l = {15, 16, 16, 18}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectInitTask$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public PreConnectInitTask$init$1(Continuation<? super PreConnectInitTask$init$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectInitTask$init$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r6.label
            r3 = 4
            r2 = 3
            r1 = 2
            r0 = 1
            if (r4 == 0) goto L26
            if (r4 == r0) goto L32
            if (r4 == r1) goto L49
            if (r4 == r2) goto L5b
            if (r4 != r3) goto L6c
            kotlin.ResultKt.throwOnFailure(r7)
        L17:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZ
            r0.getClass()
            java.lang.String r1 = "init"
            java.lang.String r0 = "PreConnectInitTask"
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZIZ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.label = r0
            java.lang.Object r7 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZIZ(r6)
            if (r7 != r5) goto L35
            return r5
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
        L35:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            if (r0 != 0) goto L40
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            r6.label = r1
            java.lang.Object r7 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZ(r6)
            if (r7 != r5) goto L4c
            return r5
        L49:
            kotlin.ResultKt.throwOnFailure(r7)
        L4c:
            X.07ys r7 = (X.C2081507ys) r7
            long r0 = r7.LJ()
            r6.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r6)
            if (r0 != r5) goto L5e
            return r5
        L5b:
            kotlin.ResultKt.throwOnFailure(r7)
        L5e:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.a
            com.ss.android.ugc.aweme.utils.ActivityStack.addAppBackGroundListener(r0)
            r6.label = r3
            java.lang.Object r0 = r0.LIZJ(r6)
            if (r0 != r5) goto L17
            return r5
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$init$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
