package com.ss.android.ugc.aweme.search.videoabstract.fullsummary;

import X.C1IUN;
import X.C808402z1;
import X.C819860VzB;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoFullSummarySupportExperiment;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.videoabstract.fullsummary.FullSummaryDataProtocol;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FullSummaryBottomBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FullSummaryBottomBtnFactory LIZJ;
    public final C808402z1 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02z1
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return "video_full_summary";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "video_full_summary";
        }
    };

    public static FullSummaryBottomBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FullSummaryBottomBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FullSummaryBottomBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new C819860VzB() { // from class: X.0VzC
            @Override // X.C819860VzB, com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new SearchVideoAbstractBottomBtnPresenter(ability, new FullSummaryDataProtocol());
            }

            @Override // X.C819860VzB, com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                SearchExtraStruct searchExtraStruct = videoItemParams.getAweme().getSearchExtraStruct();
                if (searchExtraStruct != null && searchExtraStruct.getVideoFullSummary() != null) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("video_full_summary");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (C1IUN.LIZJ.d(feedParams.getEventType())) {
            Lazy lazy = VideoFullSummarySupportExperiment.LIZ;
            if (((Boolean) VideoFullSummarySupportExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
