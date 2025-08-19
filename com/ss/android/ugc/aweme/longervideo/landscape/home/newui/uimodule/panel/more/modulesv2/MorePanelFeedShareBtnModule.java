package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C1693090u3E;
import X.C1694520u5X;
import X.C23671099e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MorePanelFeedShareBtnModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MorePanelFeedShareBtnModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new FeedShareBtnPresenter(fragment);
    }

    public MorePanelFeedShareBtnModule(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        Aweme aweme2;
        if ((qModel instanceof LandscapeFeedItem) && (aweme = (landscapeFeedItem = (LandscapeFeedItem) qModel).getAweme()) != null && aweme.isCopyRightLongVideo() && FlsExpServiceImpl.LJIIJ().LJIIL() && (aweme2 = landscapeFeedItem.getAweme()) != null && C1693090u3E.LJIIJJI(aweme2) && !C1694520u5X.LIZIZ.LJIIL(landscapeFeedItem.getAweme())) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f08443b);
        morePanelCommonItemViewLIZ.I1("一起看");
        morePanelCommonItemViewLIZ.setSortedPriority(90);
        return morePanelCommonItemViewLIZ;
    }
}
