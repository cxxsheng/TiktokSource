package com.bytedance.android.window.shop.holder;

import X.C0NL6;
import X.C0NPE;
import X.C357840Dtj;
import X.C606710NkA;
import X.C606780NkH;
import X.C606810NkK;
import X.C606840NkN;
import X.C606970Nka;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.android.window.shop.widget.SubCategoryView;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.android.window.shop.widget.childcategory.HorizontalWeightedGroupView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHybridToolBarHolder extends C0NL6<C606810NkK> {
    public final LinearLayout r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7321t;
    public final Lazy u;

    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    public final ToolBarView q2() {
        ToolBarView toolBarView = (ToolBarView) this.s.getValue();
        if (toolBarView.getVisibility() != 0) {
            return null;
        }
        return toolBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHybridToolBarHolder(LinearLayout container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.r = container;
        container.setBackgroundColor(-1);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 568));
        this.f7321t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 566));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 567));
    }

    @Override // X.C0NL6
    public final void l2(C0NPE c0npe) {
        List<WindowChildCategoryVO.ChildCategoryVO> list;
        C606710NkA c606710NkA;
        List<C606780NkH> list2;
        C606810NkK vo = (C606810NkK) c0npe;
        Intrinsics.checkNotNullParameter(vo, "vo");
        C606840NkN c606840NkN = vo.j;
        ViewGroup.LayoutParams layoutParams = null;
        if (c606840NkN != null && (c606710NkA = c606840NkN.j) != null && (list2 = c606710NkA.j) != null && !list2.isEmpty()) {
            ((ToolBarView) this.s.getValue()).D1(c606840NkN);
        } else {
            ((View) this.s.getValue()).setVisibility(8);
        }
        C606970Nka c606970Nka = vo.l;
        if (c606970Nka == null) {
            ((View) this.u.getValue()).setVisibility(8);
        } else {
            ((SubCategoryView) this.u.getValue()).LIZ(c606970Nka);
            LinearLayout linearLayout = this.r;
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                layoutParams = layoutParams2;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            }
        }
        WindowChildCategoryVO windowChildCategoryVO = vo.f1879m;
        if (windowChildCategoryVO != null && (list = windowChildCategoryVO.LIZ) != null && !list.isEmpty()) {
            ((HorizontalWeightedGroupView) this.f7321t.getValue()).D1(windowChildCategoryVO.LIZ);
        } else {
            ((View) this.f7321t.getValue()).setVisibility(8);
        }
    }
}
