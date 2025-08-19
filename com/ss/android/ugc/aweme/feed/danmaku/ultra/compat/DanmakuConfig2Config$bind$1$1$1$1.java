package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS35S0001000_20;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$1$1$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$bind$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $alpha;
    public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$bind$1$1$1$1(IDanmakuPlayer iDanmakuPlayer, int i, Continuation<? super DanmakuConfig2Config$bind$1$1$1$1> continuation) {
        super(2, continuation);
        this.$danmakuPlayer = iDanmakuPlayer;
        this.$alpha = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuConfig2Config$bind$1$1$1$1(this.$danmakuPlayer, this.$alpha, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$danmakuPlayer.modifyConfig(new ALambdaS35S0001000_20(this.$alpha, 1));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
