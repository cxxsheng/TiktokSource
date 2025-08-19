package com.ss.android.ugc.aweme.playlet.cinema.card;

import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.card.TripleColumnPlayletCoverCard$onBindData$1$1$1", f = "TripleColumnPlayletCoverCard.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class TripleColumnPlayletCoverCard$onBindData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TripleColumnPlayletCoverCardHolder $this_run;
    public int label;
    public final /* synthetic */ TripleColumnPlayletCoverCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripleColumnPlayletCoverCard$onBindData$1$1$1(TripleColumnPlayletCoverCard tripleColumnPlayletCoverCard, TripleColumnPlayletCoverCardHolder tripleColumnPlayletCoverCardHolder, Continuation<? super TripleColumnPlayletCoverCard$onBindData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tripleColumnPlayletCoverCard;
        this.$this_run = tripleColumnPlayletCoverCardHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripleColumnPlayletCoverCard$onBindData$1$1$1(this.this$0, this.$this_run, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow mutableStateFlowLIZ = this.this$0.d.LIZ();
            final TripleColumnPlayletCoverCardHolder tripleColumnPlayletCoverCardHolder = this.$this_run;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0kum
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    tripleColumnPlayletCoverCardHolder.l2(((BreakPointUpdate) obj2).getHorizontalBreakPoint());
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
