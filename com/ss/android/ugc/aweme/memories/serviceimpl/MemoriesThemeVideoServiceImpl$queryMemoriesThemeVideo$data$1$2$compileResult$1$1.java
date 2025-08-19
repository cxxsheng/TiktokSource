package com.ss.android.ugc.aweme.memories.serviceimpl;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$data$1$2$compileResult$1$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$data$1$2$compileResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $progress;
    public final /* synthetic */ MutableSharedFlow<Float> $progressFlow;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$data$1$2$compileResult$1$1(MutableSharedFlow<Float> mutableSharedFlow, float f, Continuation<? super MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$data$1$2$compileResult$1$1> continuation) {
        super(2, continuation);
        this.$progressFlow = mutableSharedFlow;
        this.$progress = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$data$1$2$compileResult$1$1(this.$progressFlow, this.$progress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float fFloatValue;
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
            Float f = (Float) CollectionsKt___CollectionsKt.firstOrNull((List) this.$progressFlow.getReplayCache());
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            float f2 = this.$progress;
            if (f2 > fFloatValue) {
                MutableSharedFlow<Float> mutableSharedFlow = this.$progressFlow;
                Float fBoxFloat = Boxing.boxFloat(f2);
                this.label = 1;
                if (mutableSharedFlow.emit(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
