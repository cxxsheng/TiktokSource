package com.ss.android.ugc.aweme.account.lego;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$startTimer$1", f = "FetchIntegratedLoginDataTask.kt", i = {}, l = {162, 163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask$startTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $t;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchIntegratedLoginDataTask$startTimer$1(long j, Continuation<? super FetchIntegratedLoginDataTask$startTimer$1> continuation) {
        super(2, continuation);
        this.$t = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FetchIntegratedLoginDataTask$startTimer$1(this.$t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L3e
            if (r0 == r1) goto L4e
            if (r0 != r2) goto L64
            kotlin.ResultKt.throwOnFailure(r5)
        L11:
            kotlinx.coroutines.Job r5 = (kotlinx.coroutines.Job) r5
            if (r5 == 0) goto L3b
            boolean r0 = r5.isActive()
            if (r0 != r1) goto L3b
            X.0Ure<X.0VE2> r2 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.e
            if (r2 == 0) goto L24
            long r0 = r4.$t
            r2.LJII(r0)
        L24:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start timer, time = "
            r2.append(r0)
            long r0 = r4.$t
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "IntegratedFetchTask"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.Deferred<java.lang.Boolean> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.h
            if (r0 == 0) goto L51
            r4.label = r1
            java.lang.Object r0 = r0.await(r4)
            if (r0 != r3) goto L51
            return r3
        L4e:
            kotlin.ResultKt.throwOnFailure(r5)
        L51:
            X.0VDy r0 = X.C798510VDy.LIZ
            boolean r0 = r0.LJI()
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.a
            r4.label = r2
            java.lang.Object r5 = r0.LIZLLL(r4)
            if (r5 != r3) goto L11
            return r3
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$startTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
