package com.ss.android.ugc.aweme.feed.cocreate;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.CoCreateVM$receivedFollowEvent$1", f = "CoCreateVM.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoCreateVM$receivedFollowEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FollowStatus $status;
    public int label;
    public final /* synthetic */ CoCreateVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateVM$receivedFollowEvent$1(CoCreateVM coCreateVM, FollowStatus followStatus, Continuation<? super CoCreateVM$receivedFollowEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = coCreateVM;
        this.$status = followStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoCreateVM$receivedFollowEvent$1(this.this$0, this.$status, continuation);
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
            MutableSharedFlow<FollowStatus> mutableSharedFlow = this.this$0.e;
            FollowStatus followStatus = this.$status;
            this.label = 1;
            if (mutableSharedFlow.emit(followStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
