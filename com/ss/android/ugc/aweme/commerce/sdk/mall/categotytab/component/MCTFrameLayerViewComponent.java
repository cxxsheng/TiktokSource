package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.C039G;
import X.C047S;
import X.C0N66;
import X.C0N6B;
import X.C0O4K;
import X.C5643021u;
import X.C585330Mqm;
import X.C585360Mqp;
import X.C592960N7j;
import X.C594480NDf;
import X.InterfaceC585340Mqn;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MCTFrameLayerViewComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements InterfaceC585340Mqn, ViewPager.OnPageChangeListener {
    public static final /* synthetic */ Collection k;
    public LinearLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public View g;
    public C585330Mqm h;
    public final Set<C0N66> i = new LinkedHashSet();
    public int j;

    static {
        ArrayList arrayList = new ArrayList(2);
        k = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return k;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFrameLayerViewComponent";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC585340Mqn
    public final ViewGroup X6() {
        return this.d;
    }

    @Override // X.InterfaceC585340Mqn
    public final FrameLayout c6() {
        return this.f;
    }

    @Override // X.InterfaceC585340Mqn
    public final C585330Mqm hO() {
        return this.h;
    }

    @Override // X.InterfaceC585340Mqn
    public final ViewGroup k8() {
        return this.e;
    }

    @Override // X.InterfaceC585340Mqn
    public final void Tg(C0N66 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C5643021u.LIZIZ(new ALambdaS539S0200000_14(this, listener, 153));
    }

    @Override // X.InterfaceC585340Mqn
    public final void ne(C585330Mqm style) {
        Intrinsics.checkNotNullParameter(style, "style");
        C5643021u.LIZIZ(new ALambdaS539S0200000_14(style, this, 154));
    }

    @Override // X.InterfaceC585340Mqn
    public final void ru(C0N66 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C5643021u.LIZIZ(new ALambdaS539S0200000_14(this, listener, 152));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8m);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qf3);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wcf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qf4);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Context context = parent.getContext();
            eCDensityUtil.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new FrameLayout.LayoutParams(-1, ECDensityUtil.LIZJ(38, context, true)));
        }
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        List<MallCategoryTab> list = ((MCTFMiddleware) LIZLLL()).LJII.LIZ;
        if (list != null) {
            Iterator<MallCategoryTab> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getTabId(), CategoryTabId.HOME.getId())) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf != null && numValueOf.intValue() >= 0) {
                this.j = numValueOf.intValue();
            }
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            int width = frameLayout.getWidth();
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.setTranslationX(-((i - this.j) * width));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            int width = frameLayout.getWidth();
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.setTranslationX(-(((i - this.j) * width) + i2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        FrameLayout.LayoutParams layoutParams;
        if (i == 201) {
            C585360Mqp.LIZ(InterfaceC585340Mqn.class, this);
            return;
        }
        if (i == 202) {
            int iLIZIZ = C594480NDf.LIZIZ(LIZJ().getActivity());
            FrameLayout frameLayout = this.f;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = C047S.LIZ(Integer.valueOf(iLIZIZ));
            }
            C0N6B c0n6bLJ = C585360Mqp.LJ();
            if (c0n6bLJ != null) {
                c0n6bLJ.addOnPageChangeListener(this);
            }
        }
    }
}
