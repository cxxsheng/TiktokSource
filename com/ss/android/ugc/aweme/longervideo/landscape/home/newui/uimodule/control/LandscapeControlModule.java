package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control;

import X.C2294508s8;
import X.C2296208sP;
import Y.AObjectS66S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.LandscapeControlPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeBottomBarModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.center.LandscapeCenterModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.lock.LandscapeLockModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical.LandscapeBrightnessIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.right.LandscapeRightRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeTitleBarModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.LandscapeTouchFrameLayout;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeControlModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeControlModule";
    }

    public LandscapeControlModule() {
        super(R.id.smv, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new LandscapeTitleBarModule(), new LandscapeCenterModule(), new LandscapeBrightnessIconModule(), new LandscapeRightRootModule(), new LandscapeBottomBarModule(), new LandscapeLockModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter.add(new LandscapeControlPresenter(fragment));
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        qGroupPresenter.add(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.08sy
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                LLJZ().V0.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(this, (LandscapeTouchFrameLayout) view, 23), true);
            }
        });
        Fragment fragment3 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment3);
        qGroupPresenter.add(new C2294508s8(fragment3));
        Fragment fragment4 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment4);
        qGroupPresenter.add(new C2296208sP(fragment4));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || landscapeFeedItem.isFirstEnter()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2348, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
