package com.im.platform.aweme.feed;

import X.C0M2L;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.uimodel.IMDetailFeedBottomUIModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes6.dex */
public final class IMDetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.setShowTitle(bool);
        if (!getDetailFeedContext().LJJIL().isShareMergeCanSlide()) {
            detailUIConfig.LIZ = bool;
        }
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new IMDetailFeedTopUIModel(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        if (!C0M2L.LIZ()) {
            return null;
        }
        IDetailFeedContext<PARAM> detailFeedContext = getDetailFeedContext();
        if (!(detailFeedContext instanceof IDetailFeedContext) || detailFeedContext == 0 || detailFeedContext.LJJIL().isShareMergeCanSlide()) {
            return null;
        }
        return new IMDetailFeedBottomUIModel(i, detailFeedContext);
    }
}
