package com.ss.android.ugc.aweme.feed.bottominput;

import X.C1073930dwa;
import X.C8244033v;
import X.C8339037m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes33.dex */
public final class FollowFeedBottomCommentInputActionModule extends FeedBottomActionClientModule {
    public final C1073930dwa c = new C1073930dwa();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d04d3;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FollowFeedBottomCommentInputActionModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9300;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    static {
        new Object() { // from class: X.10sE
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.LJJ(qModel);
    }
}
