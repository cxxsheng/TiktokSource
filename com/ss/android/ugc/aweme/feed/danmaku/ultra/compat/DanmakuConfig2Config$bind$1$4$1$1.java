package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X8Y;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$4$1$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$bind$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
    public final /* synthetic */ C0X8Y $receiver;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$bind$1$4$1$1(IDanmakuPlayer iDanmakuPlayer, C0X8Y c0x8y, Continuation<? super DanmakuConfig2Config$bind$1$4$1$1> continuation) {
        super(2, continuation);
        this.$danmakuPlayer = iDanmakuPlayer;
        this.$receiver = c0x8y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuConfig2Config$bind$1$4$1$1(this.$danmakuPlayer, this.$receiver, continuation);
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
            this.$danmakuPlayer.invoke(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), new ALambdaS904S0100000_20(this.$receiver, 152));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
