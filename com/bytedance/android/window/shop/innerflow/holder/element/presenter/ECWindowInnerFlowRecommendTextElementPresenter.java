package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC609060Nnx;
import X.C612250Nt6;
import X.C613040NuN;
import X.C613100NuT;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.innerflow.widget.ECExpandableTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowRecommendTextElementPresenter extends AbstractC609060Nnx<C612250Nt6> {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.AbstractC609060Nnx
    public final void U() {
        ECExpandableTextView eCExpandableTextViewV = V();
        eCExpandableTextViewV.b = true;
        eCExpandableTextViewV.invalidate();
    }

    public final ECExpandableTextView V() {
        return (ECExpandableTextView) this.d.getValue();
    }

    public ECWindowInnerFlowRecommendTextElementPresenter() {
        super(C613040NuN.LIZ);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 780));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 778));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 779));
    }

    @Override // X.AbstractC609060Nnx
    public final void T(C612250Nt6 c612250Nt6) {
        C612250Nt6 c612250Nt62 = c612250Nt6;
        if (c612250Nt62 != null) {
            C613100NuT c613100NuT = ((ECWindowInnerFlowViewModel) this.c.getValue()).e;
            if (c613100NuT.LIZIZ == null) {
                c613100NuT.LIZIZ = V().getBitmapFixedHeight();
            }
            V().setBitmapCache(((ECWindowInnerFlowViewModel) this.c.getValue()).e.LIZIZ);
            if (c612250Nt62.LIZ != null) {
                V().setText(c612250Nt62.LIZ);
                V().setVisibility(0);
            } else {
                V().setVisibility(8);
            }
            String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(c612250Nt62.LIZIZ);
            if (strTakeIfNotEmpty == null) {
                ((View) this.e.getValue()).setVisibility(8);
            } else {
                ((TextView) this.e.getValue()).setText(strTakeIfNotEmpty);
                ((View) this.e.getValue()).setVisibility(0);
            }
        }
    }
}
