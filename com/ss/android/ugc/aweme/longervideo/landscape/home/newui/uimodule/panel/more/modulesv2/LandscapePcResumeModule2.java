package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C1D7C;
import X.C23671099e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapePcResumeExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePcResumeModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePcResumeModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapePcResumePresenter(fragment);
    }

    public LandscapePcResumeModule2(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        LandscapeFeedItem landscapeFeedItem;
        if (!C1D7C.LIZJ()) {
            return 8;
        }
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (MultiDeviceResumeNewExperiment.LIZIZ()) {
            Lazy lazy = MultiDeviceResumeUtils.LIZ;
            if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            if (MultiDeviceResumeUtils.LIZ(aweme)) {
                return 0;
            }
        }
        Lazy lazy2 = LandscapePcResumeExperiment.LIZ;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem2 = (LandscapeFeedItem) qModel;
        }
        if (!LandscapePcResumeExperiment.LIZ(landscapeFeedItem2)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        if (MultiDeviceResumeNewExperiment.LIZLLL()) {
            MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082de7);
            morePanelCommonItemViewLIZ.I1("电脑/Pad打开");
        } else {
            MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082d4e);
            morePanelCommonItemViewLIZ.I1("电脑续播");
        }
        morePanelCommonItemViewLIZ.setSortedPriority(150);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082e48);
        return morePanelCommonItemViewLIZ;
    }
}
