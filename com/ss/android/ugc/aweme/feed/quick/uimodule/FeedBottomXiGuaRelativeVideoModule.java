package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C19NE;
import X.C21577819Px;
import X.C356801Jz;
import X.C803370VWq;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedBottomXiGuaRelativeVideoModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final boolean LJJIIZI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final boolean LJJIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    public FeedBottomXiGuaRelativeVideoModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.RELATED_XIGUA.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new FeedBottomXiGuaRelativeVideoPresenter());
        return qGroupPresenter;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        if (XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
            return BottomBarName.RELATED_VIDEO.getPriority() + 50;
        }
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIJLIJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        C19NE c19neLIZ;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIActionHandleConflict = super.handleConflict(conflictModule, qModel);
        if (qUIActionHandleConflict == QUIAction.HIDE && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (c19neLIZ = C803370VWq.LIZ(this.b)) != null) {
            c19neLIZ.Yk1(aweme);
        }
        return qUIActionHandleConflict;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        FeedComponentHideCtrl feedComponentHideCtrl;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if ((LJIJ() != QUIModuleBusinessScene.FEED || !Intrinsics.areEqual("homepage_hot", eventType) || (feedComponentHideCtrl = aweme.feedComponentHideCtrl) == null || !feedComponentHideCtrl.hideXigua) && C356801Jz.LIZ() != -100 && aweme.xiguaRelatedBar != null && C356801Jz.LIZ() != 0) {
            return 0;
        }
        return 8;
    }
}
