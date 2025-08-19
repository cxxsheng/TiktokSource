package com.ss.android.ugc.aweme.profile.tab2.item_show;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$handle$2", f = "OtherEventObserver.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class OtherEventObserver$handle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ItemVisibleObserver.VisibleReason $reason;
    public int label;
    public final /* synthetic */ OtherEventObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherEventObserver$handle$2(OtherEventObserver otherEventObserver, ItemVisibleObserver.VisibleReason visibleReason, Continuation<? super OtherEventObserver$handle$2> continuation) {
        super(2, continuation);
        this.this$0 = otherEventObserver;
        this.$reason = visibleReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OtherEventObserver$handle$2(this.this$0, this.$reason, continuation);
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
            OtherEventObserver otherEventObserver = this.this$0;
            ItemVisibleObserver.VisibleReason visibleReason = this.$reason;
            this.label = 1;
            if (otherEventObserver.LIZIZ(visibleReason, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
