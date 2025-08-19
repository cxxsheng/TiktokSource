package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$rePlaybackEvent$1$1", f = "DanmakuPlaybackAdapter.kt", i = {0, 1, 2}, l = {118, 119, 120, 122}, m = "invokeSuspend", n = {"it", "it", "it"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$rePlaybackEvent$1$1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ISimPlayer $videoPlayer;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuPlaybackAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$rePlaybackEvent$1$1(ISimPlayer iSimPlayer, DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super DanmakuPlaybackAdapter$rePlaybackEvent$1$1> continuation) {
        super(2, continuation);
        this.$videoPlayer = iSimPlayer;
        this.this$0 = danmakuPlaybackAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuPlaybackAdapter$rePlaybackEvent$1$1 danmakuPlaybackAdapter$rePlaybackEvent$1$1 = new DanmakuPlaybackAdapter$rePlaybackEvent$1$1(this.$videoPlayer, this.this$0, continuation);
        danmakuPlaybackAdapter$rePlaybackEvent$1$1.L$0 = obj;
        return danmakuPlaybackAdapter$rePlaybackEvent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r4 = 4
            r5 = 3
            r1 = 2
            r0 = 1
            if (r2 == 0) goto L1a
            if (r2 == r0) goto L2c
            if (r2 == r1) goto L48
            if (r2 == r5) goto L62
            if (r2 != r4) goto L7d
            kotlin.ResultKt.throwOnFailure(r7)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r2 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r2 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r2
            r6.L$0 = r2
            r6.label = r0
            java.lang.Object r0 = r2.prepare(r6)
            if (r0 != r3) goto L33
            return r3
        L2c:
            java.lang.Object r2 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r2 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L33:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r6.$videoPlayer
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            float r0 = r0.getSpeed()
            r6.L$0 = r2
            r6.label = r1
            java.lang.Object r0 = r2.speed(r0, r6)
            if (r0 != r3) goto L4f
            return r3
        L48:
            java.lang.Object r2 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r2 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L4f:
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter r1 = r6.this$0
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r6.$videoPlayer
            long r0 = r1.LIZIZ(r0)
            r6.L$0 = r2
            r6.label = r5
            java.lang.Object r0 = r2.start(r0, r6)
            if (r0 != r3) goto L69
            return r3
        L62:
            java.lang.Object r2 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r2 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L69:
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter r0 = r6.this$0
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$PlaybackState r1 = r0.LJI
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$PlaybackState r0 = com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter.PlaybackState.Paused
            if (r1 != r0) goto L17
            r0 = 0
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r0 = r2.pause(r6)
            if (r0 != r3) goto L17
            return r3
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$rePlaybackEvent$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
