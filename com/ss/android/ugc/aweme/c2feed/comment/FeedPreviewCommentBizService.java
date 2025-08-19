package com.ss.android.ugc.aweme.c2feed.comment;

import X.C0UHY;
import X.C1348700l5l;
import android.view.View;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class FeedPreviewCommentBizService implements FeedDecoupleService {
    public static volatile FeedPreviewCommentBizService LIZ;

    public static FeedPreviewCommentBizService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedPreviewCommentBizService.class) {
                if (LIZ == null) {
                    LIZ = new FeedPreviewCommentBizService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final FeedDecoupleScene scene() {
        return FeedDecoupleScene.FEED_COMMENT;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final QIPresenter LIZ() {
        return new C1348700l5l() { // from class: X.0dll
            public final C1067230dlm u = new InterfaceC1077550e2Q() { // from class: X.0dlm
                @Override // X.InterfaceC1077550e2Q
                public boolean interceptLongClick(View view) {
                    return false;
                }

                @Override // X.InterfaceC1077550e2Q
                public void onClickAfterShowCommentList() {
                }

                @Override // X.InterfaceC1077550e2Q
                public void onClickBeforeShowCommentList() {
                }

                @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
                public Map<String, Integer> providePriorityInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
                public Map<String, String> providePrioritySceneInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC1077550e2Q
                public boolean interceptClick(View view) {
                    C2PreviewViewModel.w = System.currentTimeMillis();
                    return false;
                }
            };

            @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
                C1025120cfr c1025120cfr;
                InterfaceC1669210tQi interfaceC1669210tQiLIZ;
                VideoItemParams videoItemParams = this.g;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
                    interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1077550e2Q.class, this.u);
                }
            }

            @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                VideoItemParams videoItemParams;
                C1025120cfr c1025120cfr;
                InterfaceC1669210tQi interfaceC1669210tQiLIZ;
                super.mustBind(qModel, qUIManager);
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
                    interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1077550e2Q.class, this.u);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final int priority() {
        return C0UHY.LIZ();
    }
}
