package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C0XAI;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuModule$Presenter$onActiveInitBlock$3$1 extends FunctionReferenceImpl implements Function0<C0XAI> {
    public DanmakuModule$Presenter$onActiveInitBlock$3$1(Object obj) {
        super(0, obj, DanmakuModule.Presenter.class, "danmakuModelProvider", "danmakuModelProvider()Lcom/ss/android/ugc/aweme/feed/danmaku/IDanmakuQModel;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C0XAI invoke() {
        return ((DanmakuModule.Presenter) this.receiver).q;
    }
}
