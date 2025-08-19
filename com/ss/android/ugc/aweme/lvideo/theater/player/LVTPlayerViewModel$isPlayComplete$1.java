package com.ss.android.ugc.aweme.lvideo.theater.player;

import kotlin.Pair;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel$isPlayComplete$1", f = "LVTPlayerViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTPlayerViewModel$isPlayComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isComplete;
    public final /* synthetic */ int $position;
    public int label;
    public final /* synthetic */ LVTPlayerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTPlayerViewModel$isPlayComplete$1(LVTPlayerViewModel lVTPlayerViewModel, int i, boolean z, Continuation<? super LVTPlayerViewModel$isPlayComplete$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTPlayerViewModel;
        this.$position = i;
        this.$isComplete = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTPlayerViewModel$isPlayComplete$1(this.this$0, this.$position, this.$isComplete, continuation);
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
            MutableStateFlow<Pair<Integer, Boolean>> mutableStateFlow = this.this$0.c;
            Pair<Integer, Boolean> pair = new Pair<>(Boxing.boxInt(this.$position), Boxing.boxBoolean(this.$isComplete));
            this.label = 1;
            if (mutableStateFlow.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
