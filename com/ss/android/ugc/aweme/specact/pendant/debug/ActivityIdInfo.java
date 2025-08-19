package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1FQA;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;

/* loaded from: classes47.dex */
public final class ActivityIdInfo implements UgDebugTextInfoViewProvider {
    public static volatile ActivityIdInfo LIZ;

    public static ActivityIdInfo LIZ() {
        if (LIZ == null) {
            synchronized (ActivityIdInfo.class) {
                if (LIZ == null) {
                    LIZ = new ActivityIdInfo();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "当前挂件activity_id";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        UniversalPendantManager universalPendantManager;
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String activityId;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        C1FQA lastFissionFeedPendantManager = null;
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        }
        if (!(lastFissionFeedPendantManager instanceof UniversalPendantManager) || (universalPendantManager = (UniversalPendantManager) lastFissionFeedPendantManager) == null || (ugAwemeActivitySetting = universalPendantManager.c) == null || (activityId = ugAwemeActivitySetting.getActivityId()) == null) {
            return "无挂件信息";
        }
        return activityId;
    }
}
