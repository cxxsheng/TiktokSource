package com.ss.android.ugc.aweme.feed.danmaku.ultra.async;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$13$lambda$12$$inlined$runOnDriverThreadDelay$1", f = "DanmakuSurfaceViewRenderAdapter.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$13$lambda$12$$inlined$runOnDriverThreadDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayTime;
    public int label;
    public final /* synthetic */ DanmakuSurfaceViewRenderAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$13$lambda$12$$inlined$runOnDriverThreadDelay$1(long j, Continuation continuation, DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter) {
        super(2, continuation);
        this.$delayTime = j;
        this.this$0 = danmakuSurfaceViewRenderAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$13$lambda$12$$inlined$runOnDriverThreadDelay$1(this.$delayTime, continuation, this.this$0);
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
            long j = this.$delayTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.p = null;
        this.this$0.LJIIIZ();
        return Unit.INSTANCE;
    }
}
