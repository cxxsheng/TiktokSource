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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter$onActiveInitBlock$6$7$1", f = "DanmakuModule.kt", i = {}, l = {358, 358}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuModule$Presenter$onActiveInitBlock$6$7$1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $curTime;
    public final /* synthetic */ boolean $open;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuModule$Presenter$onActiveInitBlock$6$7$1(boolean z, long j, Continuation<? super DanmakuModule$Presenter$onActiveInitBlock$6$7$1> continuation) {
        super(2, continuation);
        this.$open = z;
        this.$curTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuModule$Presenter$onActiveInitBlock$6$7$1 danmakuModule$Presenter$onActiveInitBlock$6$7$1 = new DanmakuModule$Presenter$onActiveInitBlock$6$7$1(this.$open, this.$curTime, continuation);
        danmakuModule$Presenter$onActiveInitBlock$6$7$1.L$0 = obj;
        return danmakuModule$Presenter$onActiveInitBlock$6$7$1;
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
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            IDanmakuPlayback iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
            if (this.$open) {
                long j = this.$curTime;
                this.label = 1;
                if (iDanmakuPlayback.start(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 2;
                if (iDanmakuPlayback.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
