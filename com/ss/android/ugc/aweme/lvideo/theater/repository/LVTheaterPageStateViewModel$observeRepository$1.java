package com.ss.android.ugc.aweme.lvideo.theater.repository;

import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$observeRepository$1", f = "LVTheaterPageStateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageStateViewModel$observeRepository$1 extends SuspendLambda implements Function2<LoadState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageStateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageStateViewModel$observeRepository$1(LVTheaterPageStateViewModel lVTheaterPageStateViewModel, Continuation<? super LVTheaterPageStateViewModel$observeRepository$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageStateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageStateViewModel$observeRepository$1 lVTheaterPageStateViewModel$observeRepository$1 = new LVTheaterPageStateViewModel$observeRepository$1(this.this$0, continuation);
        lVTheaterPageStateViewModel$observeRepository$1.L$0 = obj;
        return lVTheaterPageStateViewModel$observeRepository$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LoadState loadState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(loadState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.setState(new ALambdaS888S0100000_4((LoadState) this.L$0, 571));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
