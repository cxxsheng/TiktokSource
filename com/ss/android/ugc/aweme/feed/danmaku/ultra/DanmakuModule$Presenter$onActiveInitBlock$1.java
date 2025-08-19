package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter", f = "DanmakuModule.kt", i = {0, 1, 2}, l = {227, 306, 361}, m = "onActiveInitBlock", n = {"this", "danmakuPlayer", "danmakuPlayer"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes14.dex */
public final class DanmakuModule$Presenter$onActiveInitBlock$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuModule.Presenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuModule$Presenter$onActiveInitBlock$1(DanmakuModule.Presenter presenter, Continuation<? super DanmakuModule$Presenter$onActiveInitBlock$1> continuation) {
        super(continuation);
        this.this$0 = presenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.W(this);
    }
}
