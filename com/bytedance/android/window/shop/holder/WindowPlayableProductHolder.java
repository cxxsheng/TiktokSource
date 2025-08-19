package com.bytedance.android.window.shop.holder;

import X.AbstractC609120No3;
import X.AbstractC611480Nrr;
import X.C0NOU;
import X.C0O06;
import X.C0O07;
import X.C0O0D;
import X.C1057003y1;
import X.C596250NKa;
import X.C605410Ni4;
import X.C608450Nmy;
import X.C608660NnJ;
import X.C609300NoL;
import X.C611240NrT;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C611500Nrt;
import X.C611550Nry;
import X.C611590Ns2;
import X.C611810NsO;
import X.C612210Nt2;
import X.C614920NxP;
import X.C616450Nzs;
import X.C616500Nzx;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowViewFactory;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.window.shop.holder.presenter.ECWindowPlayableProductOptVideoElementPresenter;
import com.bytedance.android.window.shop.holder.presenter.ECWindowPlayableProductVideoElementPresenter;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowPlayableProductHolder extends C0NOU<C611550Nry> implements InterfaceC611420Nrl {
    public static final boolean B = ECSettingKeys.getEC_WINDOW_VIDEO_PRODUCT_USE_EC_PLAYER();
    public final AbstractC611480Nrr A;
    public final WindowLayoutType w;
    public final C611380Nrh x;
    public final C611500Nrt y;
    public final C608450Nmy z;

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        this.x.LIZLLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        this.x.LJJIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        this.x.LJJJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        this.x.getClass();
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        this.x.LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.x.LJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        return this.x.LLF();
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.x.g0(c611450Nro);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        return this.x.isPlaying();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return this.x.s();
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        this.x.stopPlay();
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        this.x.getClass();
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZLLL(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZJ(c611380Nrh);
    }

    @Override // X.C0NL6
    public final boolean o2() {
        if (this.w == WindowLayoutType.SINGLECOLUMN) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LJ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        return C611440Nrn.LJFF(c611380Nrh);
    }

    public static final class UIPresenter extends QPresenter {
        public final C0O07 a;
        public final Lazy b;
        public C0O0D c;
        public C611590Ns2 d;
        public final Lazy e;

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
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 570));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 571));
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
            this.a.LIZIZ((C616450Nzs) this.e.getValue(), c0o0d);
            C616500Nzx c616500Nzx = (C616500Nzx) this.b.getValue();
            C616450Nzs c616450Nzs = (C616450Nzs) this.e.getValue();
            if (c611590Ns2 != null) {
                c614920NxP = c611590Ns2.Q;
            }
            c616500Nzx.LIZ(c616450Nzs, c614920NxP);
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return this.A.LJJJJIZL(visibleArea);
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C612210Nt2 c612210Nt2 = new C612210Nt2();
        c612210Nt2.LIZIZ(this.z, AFLambdaS368S0000000_14.get$arr$(197));
        c612210Nt2.LIZIZ(this.A, AFLambdaS368S0000000_14.get$arr$(198));
        c612210Nt2.LIZ(this.y);
        c612210Nt2.LIZIZ(new UIPresenter(fragment), AFLambdaS368S0000000_14.get$arr$(199));
        return c612210Nt2;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2;
        Double dValueOf = Double.valueOf(4.5d);
        if (spanIndex == 1) {
            return new Rect(C596250NKa.LIZ(dValueOf), 0, C596250NKa.LIZ(8), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(8), 0, C596250NKa.LIZ(dValueOf), C596250NKa.LIZ(9));
    }

    public WindowPlayableProductHolder(final Fragment fragment, WindowLayoutType windowLayoutType) {
        int i;
        int i2;
        AbstractC611480Nrr eCWindowPlayableProductVideoElementPresenter;
        ViewGroup viewGroup;
        String str;
        C611380Nrh c611380Nrh = new C611380Nrh();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ShoppingAsyncInflater shoppingAsyncInflater = companion.get(contextRequireContext);
        WindowLayoutType windowLayoutType2 = WindowLayoutType.SINGLECOLUMN;
        if (windowLayoutType == windowLayoutType2) {
            i = R.layout.__res_0x7f0d0f11;
        } else {
            i = R.layout.__res_0x7f0d0f10;
        }
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, i, null, false, 4, null));
        this.w = windowLayoutType;
        this.x = c611380Nrh;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hc9);
        boolean z = B;
        if (z) {
            i2 = R.layout.__res_0x7f0d0f0f;
        } else {
            i2 = R.layout.__res_0x7f0d0f12;
        }
        viewStub.setLayoutResource(i2);
        viewStub.inflate();
        WindowViewFactory.LIZIZ.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.store_product_card_source_wrapper);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hcd)) != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1057003y1 c1057003y1 = new C1057003y1(context);
            if (windowLayoutType == windowLayoutType2) {
                str = "product_bottom_recommend_single";
            } else {
                str = "product_bottom_recommend_double";
            }
            s2(c1057003y1, str, "dynamic_view");
            s2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "store_entry_group", "linear_group");
            s2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y7y), "tags", "window_product_tags");
            viewGroup.addView(c1057003y1, -1, -2);
        }
        C611500Nrt c611500Nrt = new C611500Nrt(this, fragment);
        this.y = c611500Nrt;
        C608450Nmy c608450Nmy = new C608450Nmy(fragment, windowLayoutType, new WindowPlayableProductHolder$productGroupPresenter$1(c611500Nrt));
        c608450Nmy.LLJJL(new C608660NnJ(fragment));
        c608450Nmy.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
        c608450Nmy.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        c608450Nmy.LLJJL(new C609300NoL(fragment));
        c608450Nmy.LLJJL(new C611240NrT(fragment));
        c608450Nmy.LLJJL(new ECWindowProductCardTagInfoElementPresenter(fragment));
        c608450Nmy.LLJJL(new AbstractC609120No3<WindowV2ProductItemVO>(fragment) { // from class: X.0NoB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.AbstractC609120No3
            public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
                if (windowV2ProductItemVO == null) {
                    return;
                }
                this.b.LJI(windowV2ProductItemVO);
            }
        });
        this.z = c608450Nmy;
        if (z) {
            eCWindowPlayableProductVideoElementPresenter = new ECWindowPlayableProductOptVideoElementPresenter(c611380Nrh);
        } else {
            eCWindowPlayableProductVideoElementPresenter = new ECWindowPlayableProductVideoElementPresenter(c611380Nrh);
        }
        this.A = eCWindowPlayableProductVideoElementPresenter;
    }

    public final void s2(View view, String type, String type2) {
        if (view == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        view.setTag(R.id.haz, type);
        view.setId(C611810NsO.LIZ("window", type));
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.window.shop.holder.WindowPlayableProductHolder.setViewTags()");
        Intrinsics.checkNotNullParameter(type2, "type");
        view.setTag(R.id.hc8, type2);
    }
}
