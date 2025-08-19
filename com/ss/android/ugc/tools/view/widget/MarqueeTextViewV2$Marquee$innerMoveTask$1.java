package com.ss.android.ugc.tools.view.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class MarqueeTextViewV2$Marquee$innerMoveTask$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MarqueeTextViewV2$Marquee$innerMoveTask$1(Object obj) {
        super(0, obj, Runnable.class, "run", "run()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((Runnable) this.receiver).run();
    }
}
