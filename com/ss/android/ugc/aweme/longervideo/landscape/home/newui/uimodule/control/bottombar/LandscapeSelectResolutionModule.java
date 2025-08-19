package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C20123013hh;
import X.C2297808sf;
import X.C2313308vA;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeSelectResolutionModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeSelectResolutionModule";
    }

    public LandscapeSelectResolutionModule() {
        super(R.id.p62, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C2313308vA(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme;
        boolean z = qModel instanceof LandscapeFeedItem;
        Aweme aweme2 = null;
        if (z) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || !aweme.isCopyRightLongVideo()) {
            C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
            if (z && (landscapeFeedItem2 = (LandscapeFeedItem) qModel) != null) {
                aweme2 = landscapeFeedItem2.getAweme();
            }
            if (ResolutionSelectExperiment.LIZIZ(aweme2)) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setShadowLayer(1.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
        duxTextView.setText("智能");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i = C2297808sf.LIZJ;
            int i2 = C2297808sf.LIZLLL;
            layoutParams.setMargins(i, i2, i, i2);
        } else {
            int i3 = C2297808sf.LIZIZ;
            int i4 = C2297808sf.LIZLLL;
            layoutParams.setMargins(i3, i4, i3, i4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        return duxTextView;
    }
}
