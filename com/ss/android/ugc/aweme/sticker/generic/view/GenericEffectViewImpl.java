package com.ss.android.ugc.aweme.sticker.generic.view;

import X.C1369710lde;
import X.C1826360xWB;
import X.C1826370xWC;
import X.C706770RhA;
import X.InterfaceC1826480xWN;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import com.ss.android.ugc.aweme.sticker.generic.view.tab.GenericEffectTabListView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GenericEffectViewImpl extends AbstractGenericEffectView {
    public final Lazy G;

    @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
    public final View LJIIZILJ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewLJIIZILJ = super.LJIIZILJ(content);
        Function1<? super ViewGroup, Unit> function1 = this.f.LJIIJJI.LIZLLL;
        if (function1 != null) {
            Intrinsics.checkNotNull(viewLJIIZILJ, "null cannot be cast to non-null type android.view.ViewGroup");
            function1.invoke(viewLJIIZILJ);
        }
        return viewLJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
    public final ViewGroup LJIILL(ViewGroup root) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(root.getContext());
        if (this.f.LJIIJJI.LJIILIIL != null) {
            i = R.layout.__res_0x7f0d370a;
        } else {
            i = R.layout.__res_0x7f0d3709;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, root, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
    public void LJIIJJI(ViewGroup content) throws Throwable {
        Intrinsics.checkNotNullParameter(content, "content");
        super.LJIIJJI(content);
        ConstraintLayout constraintLayoutLIZLLL = this.g.LIZLLL(LJII());
        Intrinsics.checkNotNullParameter(constraintLayoutLIZLLL, "<set-?>");
        this.q = constraintLayoutLIZLLL;
        StyleView styleViewLIZ = this.g.LIZ(LJII());
        Intrinsics.checkNotNullParameter(styleViewLIZ, "<set-?>");
        this.r = styleViewLIZ;
        StyleTabLayout styleTabLayout = null;
        if (!this.f.LJIIJJI.LJJIIJZLJL) {
            styleViewLIZ.setVisibility(8);
        }
        StyleTabLayout styleTabLayout2 = this.p;
        if (styleTabLayout2 != null) {
            styleTabLayout = styleTabLayout2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        Context context = content.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        styleTabLayout.setSelectedTabIndicatorCornerRadius(UIUtils.dip2Px(context, this.f.LJIJI));
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
    public final GenericEffectTabListView LJIJ(ViewGroup content) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(content, "content");
        C1826360xWB c1826360xWB = this.f.LJIIJJI;
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id._4t3_res_0x7f0ac7d2);
        viewPager.setOffscreenPageLimit(3);
        ViewGroup.LayoutParams layoutParams = viewPager.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        C1826370xWC c1826370xWC = this.f;
        if (c1826370xWC.LJ > 0) {
            if (!c1826370xWC.LJIIJJI.LJJIIZ.LIZ && marginLayoutParams != null) {
                if (c1826360xWB.LJIJJLI > 0.0f) {
                    int iLIZJ = (int) (C706770RhA.LIZJ(this.a) * c1826360xWB.LJIJJLI);
                    Context context = viewPager.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iDip2Px = iLIZJ - ((int) UIUtils.dip2Px(context, 60.0f));
                } else {
                    Context context2 = viewPager.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iDip2Px = (int) UIUtils.dip2Px(context2, this.f.LJ);
                }
                marginLayoutParams.height = iDip2Px;
            }
            if (this.f.LJIIL.LJII.LJJJ && marginLayoutParams != null) {
                Context context3 = viewPager.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(context3, 4.0f);
                Context context4 = viewPager.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(context4, 4.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, marginLayoutParams);
        }
        Function1<? super ViewPager, Unit> function1 = c1826360xWB.LIZIZ;
        if (function1 != null) {
            Intrinsics.checkNotNull(viewPager);
            function1.invoke(viewPager);
        }
        Intrinsics.checkNotNull(viewPager);
        GenericEffectCategoryPagerView genericEffectCategoryPagerView = new GenericEffectCategoryPagerView(viewPager, (IGenericEffectCategoryListViewModel) this.j.getValue(), this.i, this.d, this.e, (IGenericEffectCategoryViewProvider) this.G.getValue());
        StyleTabLayout styleTabLayout = this.p;
        if (styleTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout = null;
        }
        styleTabLayout.setSupportCustomIndicator(false);
        Function1<? super TabLayout, Unit> function12 = this.f.LJIIJJI.LIZJ;
        if (function12 != null) {
            StyleTabLayout styleTabLayout2 = this.p;
            if (styleTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout2 = null;
            }
            function12.invoke(styleTabLayout2);
        }
        StyleTabLayout styleTabLayout3 = this.p;
        if (styleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout3 = null;
        }
        return new GenericEffectTabListView(styleTabLayout3, this.a, this.c, this.f, genericEffectCategoryPagerView, this.d, (IGenericEffectCategoryListViewModel) this.j.getValue(), (IGenericEffectCategoryViewProvider) this.G.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectViewImpl(FragmentActivity activity, ViewGroup root, LifecycleOwner lifecycleOwner, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, C1826370xWC stickerViewConfigure, FragmentManager fragmentManager, IGenericEffectCategoryListViewModel iGenericEffectCategoryListViewModel, IGenericEffectCategoryViewProvider<C1369710lde, Fragment> iGenericEffectCategoryViewProvider, InterfaceC1826480xWN tabBarProvider, boolean z) {
        super(activity, root, lifecycleOwner, requiredDependency, optionalDependency, stickerViewConfigure, tabBarProvider, fragmentManager, iGenericEffectCategoryListViewModel, z);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(tabBarProvider, "tabBarProvider");
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(iGenericEffectCategoryViewProvider, (IGenericEffectCategoryViewProvider<C1369710lde, Fragment>) 854));
    }
}
