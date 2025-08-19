package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource", f = "DanmakuSource.kt", i = {0}, l = {86}, m = "prepareMessageDanmakus", n = {"this"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class DanmakuSource$prepareMessageDanmakus$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$prepareMessageDanmakus$1(DanmakuSource danmakuSource, Continuation<? super DanmakuSource$prepareMessageDanmakus$1> continuation) {
        super(continuation);
        this.this$0 = danmakuSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
