package com.ss.android.ugc.aweme.feed.danmaku.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.datasource.DanmakuListSource", f = "DanmakuListSource.kt", i = {0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "request", n = {"this", "itemId", "offset", "count"}, s = {"L$0", "L$1", "J$0", "J$1"})
/* loaded from: classes14.dex */
public final class DanmakuListSource$request$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuListSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuListSource$request$1(DanmakuListSource danmakuListSource, Continuation<? super DanmakuListSource$request$1> continuation) {
        super(continuation);
        this.this$0 = danmakuListSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0L, 0L, this);
    }
}
