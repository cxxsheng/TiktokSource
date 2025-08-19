package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC609060Nnx;
import X.C612980NuH;
import X.C613030NuM;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.innerflow.widget.ECWindowInnerFlowTextTagGroup;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowTagListElementPresenter extends AbstractC609060Nnx<C612980NuH> {
    public final Lazy c;
    public final Lazy d;

    public final ECWindowInnerFlowTextTagGroup V() {
        return (ECWindowInnerFlowTextTagGroup) this.c.getValue();
    }

    public ECWindowInnerFlowTagListElementPresenter() {
        super(C613030NuM.LIZ);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 781));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 782));
    }

    @Override // X.AbstractC609060Nnx
    public final void U() {
        List<View> children = ViewKt.getChildren(V());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(V());
        for (View view : children) {
            if ((view instanceof TextView) && view != null) {
                ((ECWindowInnerFlowViewModel) this.d.getValue()).e.LJFF.LIZIZ(view);
            }
        }
    }

    @Override // X.AbstractC609060Nnx
    public final void T(C612980NuH c612980NuH) {
        List<String> list;
        C612980NuH c612980NuH2 = c612980NuH;
        if (V().getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(V());
        }
        if (c612980NuH2 != null && (list = c612980NuH2.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                V().addView(((ECWindowInnerFlowViewModel) this.d.getValue()).e.LJFF.LIZ(new ALambdaS190S1100000_14(this, (String) it.next(), 34)));
            }
        }
    }
}
