package com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule;

import X.C2297808sf;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CastFeedbackIconModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CastFeedbackIconModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public CastFeedbackIconModule2() {
        super(R.id.p6o);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter.add(new LandscapeSimplePresenter(fragment) { // from class: X.08s3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(model, "model");
                String aid = null;
                if (CastUtils.LJFF(model) && !C1D7C.LIZ()) {
                    if (!Intrinsics.areEqual(LLJLIL().q4.getValue(), Boolean.TRUE)) {
                        getQuery().gone();
                    }
                } else {
                    ICastService companion = ICastService.LIZ.getInstance();
                    Aweme aweme = model.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    if (!companion.LJIIL(aid)) {
                        getQuery().gone();
                    }
                }
                getQuery().clickListener(new ACListenerS42S0100000_4(this, 394));
                AppCompatImageView appCompatImageView = (AppCompatImageView) getQuery().viewNullable();
                if (appCompatImageView != null) {
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        if (((C2294708sA) LandscapeLayoutStrategyExp.LIZIZ.getValue()).LIZJ() && !CastUtils.LJFF(model)) {
                            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                            if (iLargeFontModeServiceLIZ.isLargeFontMode() || iLargeFontModeServiceLIZ.isElderModeEnable()) {
                                int iLJ = (int) (DuxUnitExtensionKt.LJ(24) * FontMode.LargeFont115.getFontScale());
                                marginLayoutParams.width = iLJ;
                                marginLayoutParams.height = iLJ;
                            }
                            marginLayoutParams.setMarginStart((int) DuxUnitExtensionKt.LJ(16));
                            appCompatImageView.setImageResource(R.drawable.__res_0x7f084433);
                        } else {
                            int i = C2297808sf.LIZ;
                            marginLayoutParams.width = i;
                            marginLayoutParams.height = i;
                            int i2 = C2297808sf.LIZIZ;
                            int i3 = C2297808sf.LIZJ;
                            marginLayoutParams.setMargins(i2, i3, i2, i3);
                            appCompatImageView.setImageResource(R.drawable.__res_0x7f084426);
                        }
                    }
                }
                C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
                C0HHR.LIZ(getView(), "反馈");
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        int i = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        int i2 = C2297808sf.LIZIZ;
        int i3 = C2297808sf.LIZJ;
        layoutParams.setMargins(i2, i3, i2, i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        duxImageView.setImageResource(R.drawable.__res_0x7f084426);
        return duxImageView;
    }
}
