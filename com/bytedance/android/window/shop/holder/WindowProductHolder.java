package com.bytedance.android.window.shop.holder;

import X.AbstractC609120No3;
import X.C0NOU;
import X.C0O06;
import X.C0O07;
import X.C0O0D;
import X.C1057003y1;
import X.C596250NKa;
import X.C605410Ni4;
import X.C607700Nll;
import X.C608660NnJ;
import X.C608700NnN;
import X.C609300NoL;
import X.C611240NrT;
import X.C611590Ns2;
import X.C611810NsO;
import X.C614920NxP;
import X.C616450Nzs;
import X.C616500Nzx;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowViewFactory;
import com.bytedance.android.ec.window.base.product.presenter.element.extmodule.ECWindowProductExtModuleElementPresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductHolder extends C0NOU<C607700Nll> {
    public static final boolean x;
    public final WindowLayoutType w;

    @Override // X.C0NL6
    public final boolean o2() {
        if (this.w == WindowLayoutType.SINGLECOLUMN) {
            return true;
        }
        return false;
    }

    static {
        boolean z;
        if (ECAppInfoService.INSTANCE.isSaas() && !ECSettingKeys.getEC_WINDOW_SUPPORT_EXT_AREA()) {
            z = false;
        } else {
            z = true;
        }
        x = z;
    }

    public static final class UIPresenter extends AbstractC609120No3<C611590Ns2> {
        public final C0O07 g;
        public final Lazy h;
        public C0O0D i;
        public C611590Ns2 j;
        public final Lazy k;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onUnBind() {
            C614920NxP c614920NxP;
            Object value = this.h.getValue();
            C616450Nzs c616450Nzs = (C616450Nzs) this.k.getValue();
            C611590Ns2 c611590Ns2 = this.j;
            if (c611590Ns2 != null) {
                c614920NxP = c611590Ns2.Q;
            } else {
                c614920NxP = null;
            }
            value.getClass();
            C616500Nzx.LIZIZ(c616450Nzs, c614920NxP);
            C0O0D c0o0d = this.i;
            if (c0o0d == null) {
                return;
            }
            this.g.LIZJ((C616450Nzs) this.k.getValue(), c0o0d);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UIPresenter(Fragment fragment) {
            C0O06 c0o06LIZ;
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ArrayList arrayList = new ArrayList();
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            if (WindowConstDef.LJIJ) {
                c0o06LIZ = C0O06.c.LIZ(fragment);
            } else {
                c0o06LIZ = null;
            }
            this.g = new C0O07(arrayList, c0o06LIZ);
            this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 573));
            this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 574));
        }

        @Override // X.AbstractC609120No3
        public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
            C0O0D c0o0d;
            C611590Ns2 c611590Ns2 = (C611590Ns2) windowV2ProductItemVO;
            this.j = c611590Ns2;
            C614920NxP c614920NxP = null;
            if (c611590Ns2 != null) {
                c0o0d = c611590Ns2.P;
            } else {
                c0o0d = null;
            }
            this.i = c0o0d;
            if (c0o0d != null) {
                this.g.LIZIZ((C616450Nzs) this.k.getValue(), c0o0d);
                C616500Nzx c616500Nzx = (C616500Nzx) this.h.getValue();
                C616450Nzs c616450Nzs = (C616450Nzs) this.k.getValue();
                if (c611590Ns2 != null) {
                    c614920NxP = c611590Ns2.Q;
                }
                c616500Nzx.LIZ(c616450Nzs, c614920NxP);
            }
        }
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
        if (this.w == WindowLayoutType.DOUBLECOLUMN) {
            if (spanIndex % 2 == 1) {
                return new Rect(C596250NKa.LIZ(Double.valueOf(4.5d)), 0, C596250NKa.LIZ(8), C596250NKa.LIZ(9));
            }
            return new Rect(C596250NKa.LIZ(8), 0, C596250NKa.LIZ(Double.valueOf(4.5d)), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(8), 0, C596250NKa.LIZ(8), C596250NKa.LIZ(8));
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C608700NnN c608700NnN = new C608700NnN(fragment, this.w);
        c608700NnN.LLJJL(new C608660NnJ(fragment));
        c608700NnN.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
        c608700NnN.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        c608700NnN.LLJJL(new C609300NoL(fragment));
        c608700NnN.LLJJL(new C611240NrT(fragment));
        c608700NnN.LLJJL(new ECWindowProductCardTagInfoElementPresenter(fragment));
        c608700NnN.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
        c608700NnN.LLJJL(new UIPresenter(fragment));
        if (x) {
            c608700NnN.LLJJL(new ECWindowProductExtModuleElementPresenter(fragment));
        }
        return c608700NnN;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowProductHolder(Fragment fragment, WindowLayoutType windowLayoutType) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ShoppingAsyncInflater shoppingAsyncInflater = companion.get(PluginResourcesKt.pluginContext(contextRequireContext, true));
        WindowLayoutType windowLayoutType2 = WindowLayoutType.SINGLECOLUMN;
        if (windowLayoutType == windowLayoutType2) {
            if (x) {
                i = R.layout.__res_0x7f0d0f13;
            } else {
                i = R.layout.__res_0x7f0d0f14;
            }
        } else {
            i = R.layout.__res_0x7f0d0f0e;
        }
        super(IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, i, null, false, 4, null), fragment, AFLambdaS368S0000000_14.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        this.w = windowLayoutType;
        WindowViewFactory.LIZIZ.getClass();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hcd);
        if (viewGroup != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1057003y1 c1057003y1 = new C1057003y1(context);
            if (windowLayoutType == windowLayoutType2) {
                str = "product_bottom_recommend_single";
            } else {
                str = "product_bottom_recommend_double";
            }
            s2(c1057003y1, str, "dynamic_view");
            s2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.store_product_card_source_wrapper), "store_entry_group", "linear_group");
            s2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y7y), "tags", "window_product_tags");
            viewGroup.addView(c1057003y1, -1, -2);
            ViewGroup.LayoutParams layoutParams = c1057003y1.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : null);
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = DimensUtilKt.getDp(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1057003y1, marginLayoutParams);
            }
        }
    }

    public final void s2(View view, String type, String type2) {
        if (view == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        view.setTag(R.id.haz, type);
        view.setId(C611810NsO.LIZ("window", type));
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.window.shop.holder.WindowProductHolder.setViewTags()");
        Intrinsics.checkNotNullParameter(type2, "type");
        view.setTag(R.id.hc8, type2);
    }
}
