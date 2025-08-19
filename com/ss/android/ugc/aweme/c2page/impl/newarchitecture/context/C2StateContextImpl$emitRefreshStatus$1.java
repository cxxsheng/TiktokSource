package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl$emitRefreshStatus$1", f = "C2StateContextImpl.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2StateContextImpl$emitRefreshStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RefreshStatus $status;
    public int label;
    public final /* synthetic */ C2StateContextImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2StateContextImpl$emitRefreshStatus$1(C2StateContextImpl c2StateContextImpl, RefreshStatus refreshStatus, Continuation<? super C2StateContextImpl$emitRefreshStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = c2StateContextImpl;
        this.$status = refreshStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2StateContextImpl$emitRefreshStatus$1(this.this$0, this.$status, continuation);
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
            MutableSharedFlow<RefreshStatus> mutableSharedFlow = this.this$0.LIZIZ;
            RefreshStatus refreshStatus = this.$status;
            this.label = 1;
            if (mutableSharedFlow.emit(refreshStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
