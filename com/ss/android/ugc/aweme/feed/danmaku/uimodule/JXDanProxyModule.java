package com.ss.android.ugc.aweme.feed.danmaku.uimodule;

import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanProxyPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class JXDanProxyModule extends DanProxyModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "JXDanProxyModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.uimodule.DanProxyModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return 0;
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JXDanProxyModule(int i, DanProxyPresenter proxyPresenter) {
        super(i, proxyPresenter);
        Intrinsics.checkNotNullParameter(proxyPresenter, "proxyPresenter");
    }
}
