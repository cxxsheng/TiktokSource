package com.bytedance.android.livesdk.widget;

import X.C06X5;
import X.C06X9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class GuidePageController$2 extends FunctionReferenceImpl implements Function1<C06X9, Unit> {
    public GuidePageController$2(Object obj) {
        super(1, obj, C06X5.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/LiveShowGuideEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06X9 c06x9) {
        invoke2(c06x9);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C06X9 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C06X5) this.receiver).onEvent(p0);
    }
}
