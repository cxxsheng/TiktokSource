package com.bytedance.locallife.aweme.groupon.bizmodule.feed.play;

import X.C990500bm1;
import X.InterfaceC990540bm5;
import java.util.PriorityQueue;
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

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy$onFailed$1$1", f = "NearbyC2FeedPlayStrategy.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2FeedPlayStrategy$onFailed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NearbyC2FeedPlayStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2FeedPlayStrategy$onFailed$1$1(NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy, Continuation<? super NearbyC2FeedPlayStrategy$onFailed$1$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2FeedPlayStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2FeedPlayStrategy$onFailed$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC990540bm5 interfaceC990540bm5;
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
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy = this.this$0;
        int i2 = nearbyC2FeedPlayStrategy.g + 1;
        nearbyC2FeedPlayStrategy.g = i2;
        if (i2 >= 3) {
            while (true) {
                C990500bm1 c990500bm1 = (C990500bm1) ((PriorityQueue) this.this$0.c).peek();
                if (c990500bm1 == null || (interfaceC990540bm5 = c990500bm1.a) == null || interfaceC990540bm5.LJIL()) {
                    break;
                }
                this.this$0.c.remove();
            }
            this.this$0.g = 0;
        }
        this.this$0.LJII(false);
        this.this$0.e = null;
        return Unit.INSTANCE;
    }
}
