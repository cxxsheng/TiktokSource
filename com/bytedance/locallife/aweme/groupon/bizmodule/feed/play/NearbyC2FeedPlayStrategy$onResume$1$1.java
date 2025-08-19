package com.bytedance.locallife.aweme.groupon.bizmodule.feed.play;

import X.InterfaceC972570bJ6;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.struct.HalfShowedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy$onResume$1$1", f = "NearbyC2FeedPlayStrategy.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2FeedPlayStrategy$onResume$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NearbyC2FeedPlayStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2FeedPlayStrategy$onResume$1$1(NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy, Continuation<? super NearbyC2FeedPlayStrategy$onResume$1$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2FeedPlayStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2FeedPlayStrategy$onResume$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        NearbyHalfDialogManager nearbyHalfDialogManager;
        NearbyHalfDialogManager nearbyHalfDialogManager2;
        NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL;
        NearbyHalfScreenStruct halfScreen;
        HalfShowedAction halfShowedAction;
        Integer stayFeedPlay;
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy = this.this$0;
        if (nearbyC2FeedPlayStrategy.h) {
            return Unit.INSTANCE;
        }
        NearbyC2DialogHelper nearbyC2DialogHelper = nearbyC2FeedPlayStrategy.b;
        if (nearbyC2DialogHelper != null && (nearbyHalfDialogManager2 = nearbyC2DialogHelper.LIZIZ) != null && (nearbyBottomDialogStructLIZLLL = nearbyHalfDialogManager2.LIZLLL()) != null && (halfScreen = nearbyBottomDialogStructLIZLLL.getHalfScreen()) != null && (halfShowedAction = halfScreen.getHalfShowedAction()) != null && (stayFeedPlay = halfShowedAction.getStayFeedPlay()) != null && stayFeedPlay.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        NearbyC2DialogHelper nearbyC2DialogHelper2 = this.this$0.b;
        if (nearbyC2DialogHelper2 != null && (nearbyHalfDialogManager = nearbyC2DialogHelper2.LIZIZ) != null && nearbyHalfDialogManager.LJFF() && !z) {
            return Unit.INSTANCE;
        }
        Iterator<T> it = this.this$0.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC972570bJ6) it.next()).LIZ();
        }
        this.this$0.LJII(true);
        this.this$0.e = null;
        return Unit.INSTANCE;
    }
}
