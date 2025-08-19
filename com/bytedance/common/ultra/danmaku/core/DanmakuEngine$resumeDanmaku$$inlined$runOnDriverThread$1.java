package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.ILocator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$resumeDanmaku$$inlined$runOnDriverThread$1", f = "DanmakuEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuEngine$resumeDanmaku$$inlined$runOnDriverThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DanmakuEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuEngine$resumeDanmaku$$inlined$runOnDriverThread$1(Continuation continuation, DanmakuEngine danmakuEngine) {
        super(2, continuation);
        this.this$0 = danmakuEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuEngine$resumeDanmaku$$inlined$runOnDriverThread$1(continuation, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ILocator locator;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IDanmakuItem iDanmakuItem = this.this$0.pausedDanmaku;
            if (iDanmakuItem != null && (locator = iDanmakuItem.getLocator()) != null) {
                locator.resume(this.this$0.getTimer().getDanmakuTime());
            }
            this.this$0.pausedDanmaku = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
