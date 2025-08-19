package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuModule$Presenter$onBindSafe$2$adapter$1 extends FunctionReferenceImpl implements Function1<Continuation<? super IDanmakuPlayer>, Object>, SuspendFunction {
    public DanmakuModule$Presenter$onBindSafe$2$adapter$1(Object obj) {
        super(1, obj, DanmakuModule.Presenter.class, "onActiveInitBlock", "onActiveInitBlock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super IDanmakuPlayer> continuation) {
        return ((DanmakuModule.Presenter) this.receiver).W(continuation);
    }
}
