package com.bytedance.common.ultra.danmaku.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuPlayer$prepare$2$retainer$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public DanmakuPlayer$prepare$2$retainer$1(Object obj) {
        super(2, obj, DanmakuPlayer.class, "adjustViewSizeByDanmakus", "adjustViewSizeByDanmakus(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ((DanmakuPlayer) this.receiver).adjustViewSizeByDanmakus(i, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
