package com.bytedance.android.livesdk.widget;

import X.C06X5;
import X.C06XB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class GuidePageController$1 extends FunctionReferenceImpl implements Function1<C06XB, Unit> {
    public GuidePageController$1(Object obj) {
        super(1, obj, C06X5.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/clearscreen/ShowClearGuideEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06XB c06xb) {
        invoke2(c06xb);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C06XB p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C06X5) this.receiver).onEvent(p0);
    }
}
