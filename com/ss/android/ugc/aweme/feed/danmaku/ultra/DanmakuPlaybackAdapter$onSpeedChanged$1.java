package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onSpeedChanged$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onSpeedChanged$1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $speed;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$onSpeedChanged$1(float f, Continuation<? super DanmakuPlaybackAdapter$onSpeedChanged$1> continuation) {
        super(2, continuation);
        this.$speed = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuPlaybackAdapter$onSpeedChanged$1 danmakuPlaybackAdapter$onSpeedChanged$1 = new DanmakuPlaybackAdapter$onSpeedChanged$1(this.$speed, continuation);
        danmakuPlaybackAdapter$onSpeedChanged$1.L$0 = obj;
        return danmakuPlaybackAdapter$onSpeedChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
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
            IDanmakuPlayback iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
            float f = this.$speed;
            this.label = 1;
            if (iDanmakuPlayback.speed(f, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
