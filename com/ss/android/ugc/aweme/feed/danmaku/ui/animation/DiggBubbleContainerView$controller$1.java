package com.ss.android.ugc.aweme.feed.danmaku.ui.animation;

import X.C830680WbX;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public final /* synthetic */ class DiggBubbleContainerView$controller$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public DiggBubbleContainerView$controller$1(Object obj) {
        super(0, obj, C830680WbX.class, "postInvalidate", "postInvalidate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((View) this.receiver).postInvalidate();
    }
}
