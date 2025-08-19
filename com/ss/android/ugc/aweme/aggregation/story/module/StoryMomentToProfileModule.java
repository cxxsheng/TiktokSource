package com.ss.android.ugc.aweme.aggregation.story.module;

import X.C21629519e6;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.common.quick.uimodule.FamiliarFeedRootModule;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes12.dex */
public final class StoryMomentToProfileModule extends FamiliarFeedRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentToProfileModule";
    }

    @Override // com.ss.android.ugc.aweme.familiar.common.quick.uimodule.FamiliarFeedRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return MomentService.INSTANCE.LJJIJL();
    }

    public StoryMomentToProfileModule(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        if (qModel == null || !(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null || !C21629519e6.LJJJZ(aweme) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
            return 8;
        }
        return 0;
    }
}
