package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner;

import X.C09J5;
import X.C1689230tx0;
import X.C1689330txA;
import X.C1693080u3D;
import X.C1697760uAl;
import X.C2383509Fm;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BannerCenterPaymentMaskModuleV2 extends BaseLVRecommendModule {
    public final LVTPlayerViewModel a;
    public final C1689230tx0 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BannerCenterPaymentMaskModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1689330txA(this.a, this.b));
        final LVTPlayerViewModel lVTPlayerViewModel = this.a;
        qGroupPresenter2.add(new C09J5(lVTPlayerViewModel) { // from class: X.09J6
            @Override // X.C09J5
            public final void U() {
                if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
                    return;
                }
                View viewViewNullable = getQuery().find(R.id.ndb).viewNullable();
                if (viewViewNullable != null) {
                    ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = DuxUnitExtensionKt.LJ(26);
                        layoutParams.height = DuxUnitExtensionKt.LJ(26);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewViewNullable, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().find(R.id._2zr_res_0x7f0abc1a).viewNullable();
                if (appCompatTextView != null) {
                    appCompatTextView.setTextSize(2, 15.0f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lVTPlayerViewModel);
                Intrinsics.checkNotNullParameter(lVTPlayerViewModel, "playerVM");
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule
    public final int LJIIZILJ(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C1697760uAl.LIZIZ.LIZIZ(model.b)) {
            return 0;
        }
        Aweme aweme = model.b;
        if (aweme != null && C1693080u3D.LJIIJ(aweme)) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerCenterPaymentMaskModuleV2(LVTPlayerViewModel playerVM, C1689230tx0 bannerVM) {
        super(R.id.p_u_res_0x7f0a6c2a, 2);
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        this.a = playerVM;
        this.b = bannerVM;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2391, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
