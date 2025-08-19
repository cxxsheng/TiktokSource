package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onRenderFirstFrame$1$1", f = "DanmakuPlaybackAdapter.kt", i = {0, 1}, l = {152, 153, 154}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onRenderFirstFrame$1$1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ISimPlayer $videoPlayer;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuPlaybackAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$onRenderFirstFrame$1$1(ISimPlayer iSimPlayer, DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super DanmakuPlaybackAdapter$onRenderFirstFrame$1$1> continuation) {
        super(2, continuation);
        this.$videoPlayer = iSimPlayer;
        this.this$0 = danmakuPlaybackAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuPlaybackAdapter$onRenderFirstFrame$1$1 danmakuPlaybackAdapter$onRenderFirstFrame$1$1 = new DanmakuPlaybackAdapter$onRenderFirstFrame$1$1(this.$videoPlayer, this.this$0, continuation);
        danmakuPlaybackAdapter$onRenderFirstFrame$1$1.L$0 = obj;
        return danmakuPlaybackAdapter$onRenderFirstFrame$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r5 = 3
            r1 = 2
            r0 = 1
            if (r2 == 0) goto L17
            if (r2 == r0) goto L29
            if (r2 == r1) goto L45
            if (r2 != r5) goto L60
            kotlin.ResultKt.throwOnFailure(r7)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r3 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r3 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r3
            r6.L$0 = r3
            r6.label = r0
            java.lang.Object r0 = r3.prepare(r6)
            if (r0 != r4) goto L30
            return r4
        L29:
            java.lang.Object r3 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r3 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r3
            kotlin.ResultKt.throwOnFailure(r7)
        L30:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r6.$videoPlayer
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            float r0 = r0.getSpeed()
            r6.L$0 = r3
            r6.label = r1
            java.lang.Object r0 = r3.speed(r0, r6)
            if (r0 != r4) goto L4c
            return r4
        L45:
            java.lang.Object r3 = r6.L$0
            com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback r3 = (com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback) r3
            kotlin.ResultKt.throwOnFailure(r7)
        L4c:
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter r1 = r6.this$0
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r6.$videoPlayer
            long r1 = r1.LIZIZ(r0)
            r0 = 0
            r6.L$0 = r0
            r6.label = r5
            java.lang.Object r0 = r3.start(r1, r6)
            if (r0 != r4) goto L14
            return r4
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onRenderFirstFrame$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
