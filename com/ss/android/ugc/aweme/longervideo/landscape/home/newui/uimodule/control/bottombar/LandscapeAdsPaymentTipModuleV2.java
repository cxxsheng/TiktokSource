package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C1689070twk;
import X.C1691500u0f;
import X.C1692490u2G;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694520u5X;
import X.C1697760uAl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeAdsPaymentTipModuleV2 extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeAdsPaymentTipModuleV2";
    }

    public LandscapeAdsPaymentTipModuleV2() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C1689070twk(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            aweme = landscapeFeedItem.getAweme();
        }
        if (C1697760uAl.LIZIZ.LJIIL(aweme)) {
            return 8;
        }
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        if (c1694520u5X.LJIIJJI(aweme) && c1694520u5X.LJIIIIZZ(aweme)) {
            return 0;
        }
        C1691500u0f c1691500u0f = C1691500u0f.LIZIZ;
        if (c1691500u0f.LJIILIIL(aweme) && c1691500u0f.LJIIL(aweme)) {
            return 0;
        }
        C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
        if (c1692490u2G.LJIIIZ(aweme) && c1692490u2G.LJIIJJI(aweme)) {
            return 0;
        }
        if (!C1693080u3D.LJIILIIL(aweme) || !C1693090u3E.LJIJ(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22f5, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-2, -2, 8388691));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
