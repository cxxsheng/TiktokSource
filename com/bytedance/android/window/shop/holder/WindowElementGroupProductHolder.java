package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C0O06;
import X.C0O07;
import X.C0O0D;
import X.C605410Ni4;
import X.C607690Nlk;
import X.C608660NnJ;
import X.C608700NnN;
import X.C609300NoL;
import X.C611240NrT;
import X.C611590Ns2;
import X.C614920NxP;
import X.C616450Nzs;
import X.C616500Nzx;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowElementGroupProductHolder extends C0NOU<C607690Nlk> {
    public final WindowLayoutType w;

    @Override // X.C0NL6
    public final boolean o2() {
        if (this.w == WindowLayoutType.SINGLECOLUMN) {
            return true;
        }
        return false;
    }

    public static final class UIPresenter extends QPresenter {
        public final C0O07 a;
        public final Lazy b;
        public C0O0D c;
        public C611590Ns2 d;
        public final Lazy e;
        public final Lazy f;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onUnBind() {
            C614920NxP c614920NxP;
            Object value = this.b.getValue();
            C616450Nzs c616450Nzs = (C616450Nzs) this.e.getValue();
            C611590Ns2 c611590Ns2 = this.d;
            if (c611590Ns2 != null) {
                c614920NxP = c611590Ns2.Q;
            } else {
                c614920NxP = null;
            }
            value.getClass();
            C616500Nzx.LIZIZ(c616450Nzs, c614920NxP);
            C0O0D c0o0d = this.c;
            if (c0o0d == null) {
                return;
            }
            this.a.LIZJ((C616450Nzs) this.e.getValue(), c0o0d);
        }

        public UIPresenter(Fragment fragment) {
            C0O06 c0o06LIZ;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ArrayList arrayList = new ArrayList();
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            if (WindowConstDef.LJIJ) {
                c0o06LIZ = C0O06.c.LIZ(fragment);
            } else {
                c0o06LIZ = null;
            }
            this.a = new C0O07(arrayList, c0o06LIZ);
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 552));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 553));
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 554));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            C611590Ns2 c611590Ns2;
            C0O0D c0o0d;
            C614920NxP c614920NxP = null;
            if (qModel instanceof C611590Ns2) {
                c611590Ns2 = (C611590Ns2) qModel;
            } else {
                c611590Ns2 = null;
            }
            this.d = c611590Ns2;
            if (c611590Ns2 != null) {
                c0o0d = c611590Ns2.P;
            } else {
                c0o0d = null;
            }
            this.c = c0o0d;
            if (c0o0d == null) {
                return;
            }
            this.f.getValue().getClass();
            this.a.LIZIZ((C616450Nzs) this.e.getValue(), c0o0d);
            C616500Nzx c616500Nzx = (C616500Nzx) this.b.getValue();
            C616450Nzs c616450Nzs = (C616450Nzs) this.e.getValue();
            if (c611590Ns2 != null) {
                c614920NxP = c611590Ns2.Q;
            }
            c616500Nzx.LIZ(c616450Nzs, c614920NxP);
        }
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
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (!((Boolean) WindowConstDef.LJIIL.getValue()).booleanValue()) {
            c608700NnN.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
        }
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(c608700NnN);
        qGroupPresenter.add(new UIPresenter(fragment));
        return qGroupPresenter;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowElementGroupProductHolder(Fragment fragment, WindowLayoutType windowLayoutType) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (windowLayoutType == WindowLayoutType.SINGLECOLUMN) {
            WindowDynamicViewCache windowDynamicViewCache = WindowDynamicViewCache.a;
            Context contextRequireContext = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            viewLIZ = WindowDynamicViewCache.LIZ(contextRequireContext, "window_card_101_single");
            if (viewLIZ == null) {
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext2 = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                viewLIZ = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext2), R.layout.__res_0x7f0d0f13, null, false, 4, null);
            }
        } else {
            WindowDynamicViewCache windowDynamicViewCache2 = WindowDynamicViewCache.a;
            Context contextRequireContext3 = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            viewLIZ = WindowDynamicViewCache.LIZ(contextRequireContext3, "window_card_101_double");
            if (viewLIZ == null) {
                ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
                Context contextRequireContext4 = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                viewLIZ = IAsyncInflater.DefaultImpls.getView$default(companion2.get(contextRequireContext4), R.layout.__res_0x7f0d0f0e, null, false, 4, null);
            }
        }
        super(viewLIZ, fragment, AFLambdaS368S0000000_14.get$arr$(189));
        this.w = windowLayoutType;
    }
}
