package com.ss.android.ugc.aweme.dsp.common.arch;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dsp.common.arch.BaseFrequencyControl$natureDailyCountRecord$2", f = "BaseFrequencyControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BaseFrequencyControl$natureDailyCountRecord$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BaseFrequencyControl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFrequencyControl$natureDailyCountRecord$2(BaseFrequencyControl baseFrequencyControl, Continuation<? super BaseFrequencyControl$natureDailyCountRecord$2> continuation) {
        super(2, continuation);
        this.this$0 = baseFrequencyControl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFrequencyControl$natureDailyCountRecord$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BaseFrequencyControl.g.getValue().storeStringArray(this.this$0.LIZJ(), new String[]{this.this$0.f.getFirst(), String.valueOf(this.this$0.f.getSecond().longValue())});
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
