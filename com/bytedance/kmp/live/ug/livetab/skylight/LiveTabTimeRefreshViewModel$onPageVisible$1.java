package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384370EvQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabTimeRefreshViewModel$onPageVisible$1", f = "LiveTabTimeRefreshViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabTimeRefreshViewModel$onPageVisible$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LiveTabTimeRefreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabTimeRefreshViewModel$onPageVisible$1(LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel, Continuation<? super LiveTabTimeRefreshViewModel$onPageVisible$1> continuation) {
        super(2, continuation);
        this.this$0 = liveTabTimeRefreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabTimeRefreshViewModel$onPageVisible$1(this.this$0, continuation);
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
            LiveTabSkylightViewModel liveTabSkylightViewModel = this.this$0.a;
            C384370EvQ c384370EvQ = new C384370EvQ("TIMER");
            this.label = 1;
            Object objLJIILLIIL = liveTabSkylightViewModel.LJIILLIIL(c384370EvQ, null, this);
            if (objLJIILLIIL != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objLJIILLIIL = Unit.INSTANCE;
            }
            if (objLJIILLIIL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
