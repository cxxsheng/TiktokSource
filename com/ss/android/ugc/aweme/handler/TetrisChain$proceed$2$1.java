package com.ss.android.ugc.aweme.handler;

import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.handler.TetrisChain$proceed$2$1", f = "TetrisChain.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class TetrisChain$proceed$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1020310cY6<PARAM, MODEL> $it;
    public final /* synthetic */ TetrisChain<PARAM, MODEL> $nextChain;
    public final /* synthetic */ long $start;
    public int label;
    public final /* synthetic */ TetrisChain<PARAM, MODEL> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisChain$proceed$2$1(long j, TetrisChain<PARAM, MODEL> tetrisChain, InterfaceC1020310cY6<PARAM, MODEL> interfaceC1020310cY6, TetrisChain<PARAM, MODEL> tetrisChain2, Continuation<? super TetrisChain$proceed$2$1> continuation) {
        super(2, continuation);
        this.$start = j;
        this.this$0 = tetrisChain;
        this.$it = interfaceC1020310cY6;
        this.$nextChain = tetrisChain2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TetrisChain$proceed$2$1(this.$start, this.this$0, this.$it, this.$nextChain, continuation);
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
            this.this$0.LJFF.LIZJ(this.$it);
            InterfaceC1020310cY6<PARAM, MODEL> interfaceC1020310cY6 = this.$it;
            InterfaceC1020340cY9 interfaceC1020340cY9 = this.$nextChain;
            this.label = 1;
            if (interfaceC1020310cY6.handle(interfaceC1020340cY9, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC1020340cY9 interfaceC1020340cY92 = this.this$0;
        TetrisChain<PARAM, MODEL> tetrisChain = this.$nextChain;
        String simpleName = this.$it.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        interfaceC1020340cY92.getClass();
        TetrisChain.LIZJ(tetrisChain, simpleName);
        this.this$0.LJFF.LIZLLL(this.$it);
        return Unit.INSTANCE;
    }
}
