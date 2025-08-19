package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C2302808tT;
import X.C23671099e;
import X.C793202wZ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeCacheVideoModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeCacheVideoModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LandscapeCacheVideoPresenter();
    }

    public LandscapeCacheVideoModule2(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if (!C793202wZ.LIZ || !(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null || C2302808tT.LIZ(aweme)) {
            return 8;
        }
        DownLoadUtils.LIZ.getClass();
        if (!DownLoadUtils.LIZ(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082bb8);
        morePanelCommonItemViewLIZ.I1("缓存视频");
        morePanelCommonItemViewLIZ.setSortedPriority(170);
        return morePanelCommonItemViewLIZ;
    }
}
