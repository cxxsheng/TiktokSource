package com.ss.android.ugc.aweme.im.quickshare.logic;

import X.C1754050vdY;
import X.C1844250xz2;
import X.C1D95;
import X.C1D96;
import X.C786502vU;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.ab.ImFeedQuickShareForceFrequencyConfig;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class ForceFeedGuideShareLogic extends C1D95 {
    @Override // X.C1D95, X.C1D9D
    public final boolean LJ() {
        return true;
    }

    @Override // X.C1D95
    public final Map<String, String> LJII(Aweme aweme) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_type", "inapp_share_guide"));
    }

    @Override // X.C1D9D
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return OutsideShareRecomIMExperiment.LIZLLL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onForceShowEvent(C1844250xz2 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        VideoItemParams videoItemParamsLJIIIIZZ = LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ != null && (aweme = videoItemParamsLJIIIIZZ.getAweme()) != null && Intrinsics.areEqual(event.LIZ, aweme.getAid())) {
            C1D95.LJIIIZ(this, "force", null, AFLambdaS346S0000000_48.get$arr$(237), 6);
        }
    }

    @Override // X.C1D9D
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        boolean z;
        if (videoItemParams == null || !OutsideShareRecomIMExperiment.LIZLLL() || !C786502vU.LIZ.contains(videoItemParams.getEventType())) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIntValue = ((Number) ImFeedQuickShareForceFrequencyConfig.LIZ.getValue()).intValue();
        Keva keva = C1754050vdY.LJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_feed_share_guide_bar_last_show_time_scene_");
        sb.append("force");
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedGuideShareFrequencyHelper: in one day = ");
        long j2 = jCurrentTimeMillis - j;
        if (j2 < 86400000) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
        if (j2 < 86400000) {
            int iLIZ = C1D96.LIZ(jCurrentTimeMillis);
            int iLIZ2 = C1D96.LIZ(j);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("FeedGuideShareFrequencyHelper: date = ");
            sb3.append(iLIZ);
            sb3.append(", ");
            sb3.append(iLIZ2);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
            if (iLIZ == iLIZ2) {
                Keva keva2 = C1754050vdY.LJ().LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key_feed_share_guide_bar_show_scene_");
                sb4.append("force");
                int i = keva2.getInt(StringBuilderCache.release(sb4), 0);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("FeedGuideShareFrequencyHelper: showed: ");
                sb5.append(i);
                sb5.append(", total: ");
                sb5.append(iIntValue);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb5));
                if (i >= iIntValue && !LJIIJ()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(this.LIZ);
                    sb6.append(" :force meet frequency");
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb6));
                    Object obj = FeedImShareGuideStatistics.LIZ;
                    FeedImShareGuideStatistics.LIZ("frequency_control", videoItemParams.getAweme().getAid(), "", null, null, ForceFeedGuideShareLogic.class.getSimpleName(), 24);
                    return false;
                }
            }
        }
        return true;
    }
}
