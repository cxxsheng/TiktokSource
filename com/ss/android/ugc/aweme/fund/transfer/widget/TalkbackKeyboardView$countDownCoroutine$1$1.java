package com.ss.android.ugc.aweme.fund.transfer.widget;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView$countDownCoroutine$1$1", f = "TalkbackKeyboardView.kt", i = {0, 1}, l = {125, 126}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes45.dex */
public final class TalkbackKeyboardView$countDownCoroutine$1$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public int I$0;
    public /* synthetic */ Object L$0;
    public int label;

    public TalkbackKeyboardView$countDownCoroutine$1$1(Continuation<? super TalkbackKeyboardView$countDownCoroutine$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TalkbackKeyboardView$countDownCoroutine$1$1 talkbackKeyboardView$countDownCoroutine$1$1 = new TalkbackKeyboardView$countDownCoroutine$1$1(continuation);
        talkbackKeyboardView$countDownCoroutine$1$1.L$0 = obj;
        return talkbackKeyboardView$countDownCoroutine$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:7:0x0017). Please report as a decompilation issue!!! */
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
            if (r0 == 0) goto L26
            if (r0 == r4) goto L1c
            if (r0 != r5) goto L52
            int r3 = r7.I$0
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L17:
            if (r3 >= 0) goto L2f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            int r3 = r7.I$0
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            r3 = 10
        L2f:
            int r1 = r3 + (-1)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r7.L$0 = r2
            r7.I$0 = r1
            r7.label = r4
            java.lang.Object r0 = r2.emit(r0, r7)
            if (r0 != r6) goto L42
            return r6
        L42:
            r3 = r1
        L43:
            r7.L$0 = r2
            r7.I$0 = r3
            r7.label = r5
            r0 = 100
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r6) goto L17
            return r6
        L52:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView$countDownCoroutine$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
