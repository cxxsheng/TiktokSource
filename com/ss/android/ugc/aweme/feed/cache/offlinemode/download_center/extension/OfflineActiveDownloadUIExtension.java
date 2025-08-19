package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.extension;

import X.C0M2Q;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class OfflineActiveDownloadUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(66));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new OfflineActiveDownloadBottomUIModule(i, getDetailFeedContext());
    }
}
