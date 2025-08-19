package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1FQA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes47.dex */
public final class ActivityTimeInfo implements UgDebugTextInfoViewProvider {
    public static volatile ActivityTimeInfo LIZ;

    public static ActivityTimeInfo LIZ() {
        if (LIZ == null) {
            synchronized (ActivityTimeInfo.class) {
                if (LIZ == null) {
                    LIZ = new ActivityTimeInfo();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "当前挂件活动的起止时间";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        C1FQA lastFissionFeedPendantManager;
        long jLongValue;
        Long endTime;
        UgAwemeActivitySetting ugAwemeActivitySetting;
        Long startTime;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        UniversalPendantManager universalPendantManager = null;
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (lastFissionFeedPendantManager instanceof UniversalPendantManager) {
            universalPendantManager = (UniversalPendantManager) lastFissionFeedPendantManager;
        }
        long jLongValue2 = 0;
        if (universalPendantManager != null && (ugAwemeActivitySetting = universalPendantManager.c) != null && (startTime = ugAwemeActivitySetting.getStartTime()) != null) {
            jLongValue = startTime.longValue();
        } else {
            jLongValue = 0;
            if (universalPendantManager != null) {
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            StringBuilder sb = StringBuilderCache.get();
            long j = 1000;
            sb.append(simpleDateFormat.format(new Date(jLongValue * j)));
            sb.append(" ~ ");
            sb.append(simpleDateFormat.format(new Date(jLongValue2 * j)));
            return StringBuilderCache.release(sb);
        }
        UgAwemeActivitySetting ugAwemeActivitySetting2 = universalPendantManager.c;
        if (ugAwemeActivitySetting2 != null && (endTime = ugAwemeActivitySetting2.getEndTime()) != null) {
            jLongValue2 = endTime.longValue();
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb2 = StringBuilderCache.get();
        long j2 = 1000;
        sb2.append(simpleDateFormat2.format(new Date(jLongValue * j2)));
        sb2.append(" ~ ");
        sb2.append(simpleDateFormat2.format(new Date(jLongValue2 * j2)));
        return StringBuilderCache.release(sb2);
    }
}
