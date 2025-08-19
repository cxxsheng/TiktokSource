package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C596250NKa;
import X.C607030Nkg;
import X.C608650NnI;
import X.C608990Nnq;
import X.ViewOnClickListenerC606100NjB;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.product.presenter.element.addCart.ECWindowProductCardAddCartElementPresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.product.presenter.buy.ECWindowProductCardBuyElementPresenter;
import com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotSaleProductGroupPresenter;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardLiveHotPlayBackElementPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHotsaleProductHolder extends C0NOU<C607030Nkg> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(8));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowHotsaleProductHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e57, null, false, 4, null), fragment, AFLambdaS368S0000000_14.get$arr$(191));
    }

    @Override // X.C0NOU
    public final QIPresenter q2(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ECWindowHotSaleProductGroupPresenter eCWindowHotSaleProductGroupPresenter = new ECWindowHotSaleProductGroupPresenter(fragment);
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ECWindowProductCardBuyElementPresenter(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ViewOnClickListenerC606100NjB(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ECWindowProductCardAddCartElementPresenter(fragment) { // from class: X.0NnL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC609120No3
            public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
                Long l;
                C609010Nns c609010Nns;
                if (windowV2ProductItemVO != 0) {
                    this.e = windowV2ProductItemVO;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.g.getValue(), this.f);
                if ((windowV2ProductItemVO instanceof C608970Nno) && windowV2ProductItemVO != 0 && (l = windowV2ProductItemVO.c) != null) {
                    if (SourceType.Companion.isThirdParty(l.longValue()) || ((c609010Nns = windowV2ProductItemVO.z) != null && Intrinsics.areEqual(c609010Nns.LIZ, Boolean.TRUE))) {
                        ((View) this.g.getValue()).setVisibility(8);
                    } else {
                        ((View) this.g.getValue()).setVisibility(0);
                    }
                }
            }
        });
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ECWindowProductCardLiveHotPlayBackElementPresenter(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new C608650NnI(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        eCWindowHotSaleProductGroupPresenter.LLJJL(new C608990Nnq(fragment) { // from class: X.0Nnp
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter
            public final void LLJLILLLLZIIL(WindowV2ProductItemVO item) {
                C608970Nno c608970Nno;
                Long l;
                Intrinsics.checkNotNullParameter(item, "item");
                ((PriceView) getQuery().find(R.id.y7n).view()).updatePrice(new C609000Nnr(this, item));
                TextView textView = (TextView) getQuery().find(R.id.y7t).view();
                View view = getQuery().find(R.id.ni6).view();
                if ((item instanceof C608970Nno) && (c608970Nno = (C608970Nno) item) != null && (l = c608970Nno.T) != null && l.longValue() >= 100) {
                    textView.setText(((Resources) this.h.getValue()).getString(R.string.__res_0x7f118290, C345000DXr.LIZ(l.longValue())));
                    textView.setVisibility(0);
                    view.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    view.setVisibility(8);
                }
            }

            @Override // X.C608990Nnq, com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter
            public final void LLJLIL(PriceBuilder it, WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.checkNotNullParameter(item, "item");
                super.LLJLIL(it, item);
                it.setPriceInFen(Long.valueOf(item.j));
                it.setBasePriceTextSize(C357840Dtj.LIZIZ(18));
                it.setYuanSymbolMarginRight(C357840Dtj.LIZIZ(1));
                it.setYuanSymbolBold(true);
                it.setSuffixText(item.i);
                it.setSuffixTextBold(false);
                it.setSuffixTextSizeRatio(0.6666667f);
                it.setSuffixTextMarginLeft(C357840Dtj.LIZIZ(2));
            }
        });
        return eCWindowHotSaleProductGroupPresenter;
    }
}
