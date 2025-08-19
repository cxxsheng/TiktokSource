package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes6.dex */
public final class HPFreqVisitedUnreadUIExtension extends DetailFeedUIExtension<HPFreqVisitedFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.LJIIIIZZ = Boolean.TRUE;
        Boolean bool = Boolean.FALSE;
        detailUIConfig.setEnablePullUp2Leave(bool);
        detailUIConfig.LJIIJ = "没有更多视频了";
        detailUIConfig.setEnableAutoPlay(bool);
        detailUIConfig.setShowTitle(Boolean.valueOf(!TextUtils.isEmpty(((HPFreqVisitedFeedParam) getFeedParam()).getTitle())));
        detailUIConfig.LJ = ((HPFreqVisitedFeedParam) getFeedParam()).getTitle();
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        return new HPFreqVisitedUnreadIndicatorModule(i, getDetailFeedContext());
    }
}
