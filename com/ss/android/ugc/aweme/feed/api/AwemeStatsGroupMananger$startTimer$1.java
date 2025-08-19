package com.ss.android.ugc.aweme.feed.api;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger$startTimer$1", f = "AwemeStatsGroupMananger.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class AwemeStatsGroupMananger$startTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AwemeStatsGroupMananger$startTimer$1(Continuation<? super AwemeStatsGroupMananger$startTimer$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeStatsGroupMananger$startTimer$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002f -> B:6:0x000e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L32
            if (r0 != r4) goto L36
            kotlin.ResultKt.throwOnFailure(r7)
        Le:
            java.util.List<java.util.Map<java.lang.String, java.lang.String>> r0 = com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 <= 0) goto L1f
            boolean r0 = com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger.LJII
            if (r0 != 0) goto L1f
            com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger.LIZJ()
        L1f:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r0
            X.0ef2 r0 = X.C1102470egc.LIZ
            long r0 = r0.LIZJ()
            long r2 = r2 * r0
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r6)
            if (r0 != r5) goto Le
            return r5
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L1f
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger$startTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
