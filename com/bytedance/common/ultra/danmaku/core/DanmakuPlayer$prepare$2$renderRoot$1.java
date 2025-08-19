package com.bytedance.common.ultra.danmaku.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class DanmakuPlayer$prepare$2$renderRoot$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public DanmakuPlayer$prepare$2$renderRoot$1(Object obj) {
        super(1, obj, DanmakuPlayer.class, "requestNextRender", "requestNextRender(I)V", 0);
    }

    public final void invoke(int i) {
        ((DanmakuPlayer) this.receiver).requestNextRender(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
