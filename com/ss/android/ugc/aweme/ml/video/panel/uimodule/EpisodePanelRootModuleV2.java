package com.ss.android.ugc.aweme.ml.video.panel.uimodule;

import X.C0XIG;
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
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelPagerPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelTitlePresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.RootLoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.RootMetaRequestPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EpisodePanelRootModuleV2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EpisodePanelRootModuleV2";
    }

    public EpisodePanelRootModuleV2() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter2.add(new RootLoadingPresenter(fragment));
            qGroupPresenter2.add(new PanelTitlePresenter(fragment));
            qGroupPresenter2.add(new PanelPagerPresenter(fragment, new C0XIG() { // from class: X.0XI7
                @Override // X.C0XIG
                public final Fragment create() {
                    return new C0XI3();
                }
            }));
            qGroupPresenter2.add(new RootMetaRequestPresenter(fragment));
            qGroupPresenter2.add(new SwitchVideoPresenter(fragment));
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22cc, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
