package com.bytedance.android.window.shop.holder.presenter;

import X.C615860Nyv;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class WindowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4 extends FunctionReferenceImpl implements Function4<View, C615860Nyv, Integer, Function0<? extends Unit>, Unit> {
    public WindowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4(Object obj) {
        super(4, obj, WindowHeaderBubbleItemPresenter.class, "bubbleCardBindGuide", "bubbleCardBindGuide(Landroid/view/View;Lcom/bytedance/android/window/shop/repository/vo/WindowBubbleVO;ILkotlin/jvm/functions/Function0;)V", 0);
    }

    public final void invoke(View p0, C615860Nyv p1, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((WindowHeaderBubbleItemPresenter) this.receiver).LLJLILLLLZIIL(p0, p1, i, function0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(View view, C615860Nyv c615860Nyv, Integer num, Function0<? extends Unit> function0) {
        invoke(view, c615860Nyv, num.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }
}
