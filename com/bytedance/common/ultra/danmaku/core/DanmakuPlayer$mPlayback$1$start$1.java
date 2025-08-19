package com.bytedance.common.ultra.danmaku.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$mPlayback$1", f = "DanmakuPlayer.kt", i = {0, 0}, l = {344}, m = "start", n = {"this", "playTime"}, s = {"L$0", "J$0"})
/* loaded from: classes14.dex */
public final class DanmakuPlayer$mPlayback$1$start$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuPlayer$mPlayback$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlayer$mPlayback$1$start$1(DanmakuPlayer$mPlayback$1 danmakuPlayer$mPlayback$1, Continuation<? super DanmakuPlayer$mPlayback$1$start$1> continuation) {
        super(continuation);
        this.this$0 = danmakuPlayer$mPlayback$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.start(0L, this);
    }
}
