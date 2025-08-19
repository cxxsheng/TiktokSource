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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onResumePlay$1", f = "DanmakuPlaybackAdapter.kt", i = {0}, l = {166, 168}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onResumePlay$1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $needSeek;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuPlaybackAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$onResumePlay$1(boolean z, DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super DanmakuPlaybackAdapter$onResumePlay$1> continuation) {
        super(2, continuation);
        this.$needSeek = z;
        this.this$0 = danmakuPlaybackAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuPlaybackAdapter$onResumePlay$1 danmakuPlaybackAdapter$onResumePlay$1 = new DanmakuPlaybackAdapter$onResumePlay$1(this.$needSeek, this.this$0, continuation);
        danmakuPlaybackAdapter$onResumePlay$1.L$0 = obj;
        return danmakuPlaybackAdapter$onResumePlay$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDanmakuPlayback iDanmakuPlayback;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
            if (this.$needSeek) {
                long j = this.this$0.LJIIIZ;
                this.L$0 = iDanmakuPlayback;
                this.label = 1;
                if (iDanmakuPlayback.seek(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (iDanmakuPlayback.resume(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
