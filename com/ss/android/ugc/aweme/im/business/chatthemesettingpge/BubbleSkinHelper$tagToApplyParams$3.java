package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public /* synthetic */ class BubbleSkinHelper$tagToApplyParams$3 extends FunctionReferenceImpl implements Function4<SimpleDraweeView, View, View, Integer, Unit> {
    public BubbleSkinHelper$tagToApplyParams$3(Object obj) {
        super(4, obj, BubbleSkinHelper.class, "applyLbParams", "applyLbParams(Lcom/facebook/drawee/view/SimpleDraweeView;Landroid/view/View;Landroid/view/View;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(SimpleDraweeView simpleDraweeView, View view, View view2, Integer num) {
        invoke(simpleDraweeView, view, view2, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SimpleDraweeView p0, View p1, View view, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.endToStart = p1.getId();
            layoutParams2.bottomToBottom = p1.getId();
            p0.setTranslationX(i);
            return;
        }
        if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
            return;
        }
        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388691;
        p0.setTranslationX(-i);
    }
}
