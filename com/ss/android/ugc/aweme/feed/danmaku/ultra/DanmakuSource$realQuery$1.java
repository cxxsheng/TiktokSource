package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource", f = "DanmakuSource.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {372, 151}, m = "realQuery", n = {"this", "$this$withLock_u24default$iv", "begin", "end", "this", "$this$withLock_u24default$iv", "data", "begin", "end", "index", "segmentBeginTime"}, s = {"L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "I$0", "J$2"})
/* loaded from: classes14.dex */
public final class DanmakuSource$realQuery$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public long J$1;
    public long J$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$realQuery$1(DanmakuSource danmakuSource, Continuation<? super DanmakuSource$realQuery$1> continuation) {
        super(continuation);
        this.this$0 = danmakuSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(0L, 0L, this);
    }
}
