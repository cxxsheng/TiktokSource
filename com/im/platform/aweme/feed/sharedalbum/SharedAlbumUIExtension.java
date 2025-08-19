package com.im.platform.aweme.feed.sharedalbum;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class SharedAlbumUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.setShowTitle(bool);
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.setEnableAutoPlay(Boolean.TRUE);
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public List<FeedTypeConfig> buildCommonTypeConfigList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedTypeConfig(93, AFLambdaS353S0000000_1.get$arr$(48), AFLambdaS353S0000000_1.get$arr$(49), AFLambdaS367S0000000_13.get$arr$(38)));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new SharedAlbumFeedUIModel(i, getDetailFeedContext());
    }
}
