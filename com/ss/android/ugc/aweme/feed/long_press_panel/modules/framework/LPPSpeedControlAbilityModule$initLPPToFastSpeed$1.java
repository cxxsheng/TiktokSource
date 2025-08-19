package com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework;

import X.AbstractC1680200tiR;
import X.C532440Knf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPSpeedControlAbilityModule$initLPPToFastSpeed$1", f = "LPPSpeedControlAbilityModule.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LPPSpeedControlAbilityModule$initLPPToFastSpeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MutableSharedFlow<AbstractC1680200tiR> $stateFlow;
    public int label;
    public final /* synthetic */ LPPSpeedControlAbilityModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPSpeedControlAbilityModule$initLPPToFastSpeed$1(MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow, LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule, Continuation<? super LPPSpeedControlAbilityModule$initLPPToFastSpeed$1> continuation) {
        super(2, continuation);
        this.$stateFlow = mutableSharedFlow;
        this.this$0 = lPPSpeedControlAbilityModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPSpeedControlAbilityModule$initLPPToFastSpeed$1(this.$stateFlow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowDistinctUntilChanged;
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
            MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow = this.$stateFlow;
            if (mutableSharedFlow != null && (flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mutableSharedFlow)) != null) {
                C532440Knf c532440Knf = new C532440Knf(this.this$0.f9905m);
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c532440Knf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object invokeSuspend$suspendConversion2(Function1 function1, AbstractC1680200tiR abstractC1680200tiR, Continuation continuation) {
        function1.invoke(abstractC1680200tiR);
        return Unit.INSTANCE;
    }
}
