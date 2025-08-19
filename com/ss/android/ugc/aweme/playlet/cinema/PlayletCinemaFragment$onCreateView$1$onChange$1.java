package com.ss.android.ugc.aweme.playlet.cinema;

import com.bytedance.dux.window.bean.BreakPointUpdate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment$onCreateView$1$onChange$1", f = "PlayletCinemaFragment.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletCinemaFragment$onCreateView$1$onChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BreakPointUpdate $windowSizeWithPageSize;
    public int label;
    public final /* synthetic */ PlayletCinemaFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaFragment$onCreateView$1$onChange$1(PlayletCinemaFragment playletCinemaFragment, BreakPointUpdate breakPointUpdate, Continuation<? super PlayletCinemaFragment$onCreateView$1$onChange$1> continuation) {
        super(2, continuation);
        this.this$0 = playletCinemaFragment;
        this.$windowSizeWithPageSize = breakPointUpdate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletCinemaFragment$onCreateView$1$onChange$1(this.this$0, this.$windowSizeWithPageSize, continuation);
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
            MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) this.this$0.C.getValue();
            BreakPointUpdate breakPointUpdate = this.$windowSizeWithPageSize;
            this.label = 1;
            if (mutableSharedFlow.emit(breakPointUpdate, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
