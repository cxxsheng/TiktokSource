package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource", f = "DanmakuSource.kt", i = {0, 0, 0, 1, 1, 1}, l = {189, 203}, m = "wrapSegmentReq", n = {"this", "playTime", "maxEndTime", "this", "playTime", "maxEndTime"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
/* loaded from: classes14.dex */
public final class DanmakuSource$wrapSegmentReq$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$wrapSegmentReq$1(DanmakuSource danmakuSource, Continuation<? super DanmakuSource$wrapSegmentReq$1> continuation) {
        super(continuation);
        this.this$0 = danmakuSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(0L, 0L, this);
    }
}
