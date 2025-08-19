package com.ss.android.ugc.aweme.homepage.combine.data;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager$startTimingTask$1", f = "HomeCombineDataManager.kt", i = {}, l = {281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeCombineDataManager$startTimingTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $finalInterval;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeCombineDataManager$startTimingTask$1(long j, Continuation<? super HomeCombineDataManager$startTimingTask$1> continuation) {
        super(2, continuation);
        this.$finalInterval = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeCombineDataManager$startTimingTask$1(this.$finalInterval, continuation);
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
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0020 -> B:6:0x000e). Please report as a decompilation issue!!! */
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
            r2 = 1
            if (r0 == 0) goto L23
            if (r0 != r2) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
        Le:
            com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager r1 = com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager.LIZ
            com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene r0 = com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene.TIME_UP
            r1.getClass()
            com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager.LIZLLL(r0)
        L18:
            long r0 = r4.$finalInterval
            r4.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r3) goto Le
            return r3
        L23:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L18
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager$startTimingTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
