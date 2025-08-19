package com.ss.android.ugc.aweme.ml.video.panel.uimodule;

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
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.AlbumCollectPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeFrameListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeSeqListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListLoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListMetaPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PayBtnPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.segment.PanelSegmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PanelListRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PanelListRootModule";
    }

    public PanelListRootModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter2.add(new PanelListLoadingPresenter(fragment));
            qGroupPresenter2.add(R.id.yme, new EpisodeSeqListPresenter(fragment));
            qGroupPresenter2.add(R.id.yme, new EpisodeFrameListPresenter(fragment));
            qGroupPresenter2.add(new PanelListMetaPresenter(fragment));
            qGroupPresenter2.add(new AlbumCollectPresenter(fragment));
            qGroupPresenter2.add(new PayBtnPresenter(fragment, false));
            if (LongVideoPanelExp.LIZIZ() == 2) {
                qGroupPresenter2.add(new PanelSegmentPresenter(fragment));
            }
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22de, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
