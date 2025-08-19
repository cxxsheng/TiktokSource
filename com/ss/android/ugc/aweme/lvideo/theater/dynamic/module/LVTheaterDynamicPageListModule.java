package com.ss.android.ugc.aweme.lvideo.theater.dynamic.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.JXThraterDragRateExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterCommonDialogPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterGuideDynamicPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVTheaterDynamicPageListModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LVTheaterDynamicPageListModule";
    }

    public LVTheaterDynamicPageListModule() {
        super(R.id.syz);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter2.add(new TheaterDynamicPageListLoadPresenter(fragment));
            qGroupPresenter2.add(new TheaterGuideDynamicPresenter(fragment));
            qGroupPresenter2.add(new TheaterListScrollPresenter(fragment));
            qGroupPresenter2.add(new NewContentAvailableGuidePresenter(fragment));
            qGroupPresenter2.add(new TheaterCommonDialogPresenter(fragment));
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (JXThraterDragRateExp.LIZ() > 0.0f && (doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sy__res_0x7f0a7cee)) != null) {
            doubleBallSwipeRefreshLayout.setMoveSpinnerRate(JXThraterDragRateExp.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2387, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
