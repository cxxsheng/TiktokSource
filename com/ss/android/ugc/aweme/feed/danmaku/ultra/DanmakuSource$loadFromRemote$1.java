package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource", f = "DanmakuSource.kt", i = {0, 0, 0, 0, 0, 0}, l = {301, 305}, m = "loadFromRemote", n = {"this", "aid", "requestTag", "videoHighLightIds", "begin", "danmakuDensity"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "J$1"})
/* loaded from: classes14.dex */
public final class DanmakuSource$loadFromRemote$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$loadFromRemote$1(DanmakuSource danmakuSource, Continuation<? super DanmakuSource$loadFromRemote$1> continuation) {
        super(continuation);
        this.this$0 = danmakuSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(0L, this);
    }
}
