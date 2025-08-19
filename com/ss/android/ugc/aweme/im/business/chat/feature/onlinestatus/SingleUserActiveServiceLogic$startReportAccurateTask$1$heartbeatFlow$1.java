package com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1", f = "SingleUserActiveServiceLogic.kt", i = {0, 0, 1, 1}, l = {303, 304}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes45.dex */
public final class SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public int I$0;
    public /* synthetic */ Object L$0;
    public int label;

    public SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1(Continuation<? super SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1 singleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1 = new SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1(continuation);
        singleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1.L$0 = obj;
        return singleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0049 -> B:7:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L4c
            if (r0 == r4) goto L2a
            if (r0 != r5) goto L55
            int r3 = r7.I$0
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L17:
            int r3 = r3 + 1
        L19:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r7.L$0 = r2
            r7.I$0 = r3
            r7.label = r4
            java.lang.Object r0 = r2.emit(r0, r7)
            if (r0 != r6) goto L33
            return r6
        L2a:
            int r3 = r7.I$0
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L33:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r7.L$0 = r2
            r7.I$0 = r3
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r6) goto L17
            return r6
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            r3 = 0
            goto L19
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
