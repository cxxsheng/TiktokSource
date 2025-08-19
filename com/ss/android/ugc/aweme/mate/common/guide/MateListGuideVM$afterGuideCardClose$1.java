package com.ss.android.ugc.aweme.mate.common.guide;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM$afterGuideCardClose$1", f = "MateListGuideVM.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MateListGuideVM$afterGuideCardClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $closeFrom;
    public int label;
    public final /* synthetic */ MateListGuideVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListGuideVM$afterGuideCardClose$1(MateListGuideVM mateListGuideVM, int i, Continuation<? super MateListGuideVM$afterGuideCardClose$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListGuideVM;
        this.$closeFrom = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListGuideVM$afterGuideCardClose$1(this.this$0, this.$closeFrom, continuation);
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
            MutableSharedFlow<Integer> mutableSharedFlow = this.this$0.f;
            Integer numBoxInt = Boxing.boxInt(this.$closeFrom);
            this.label = 1;
            if (mutableSharedFlow.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
