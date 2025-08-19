package com.ss.android.ugc.aweme.im.quickshare.logic;

import X.C098S;
import X.C1754050vdY;
import X.C1849430y7O;
import X.C1D95;
import X.C1D96;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FeedShareGuideBtnType7Logic extends C1D95 {
    public FeedImShareGuideObserver LIZLLL;
    public MobTriggerMode LJ = MobTriggerMode.NONE;
    public final int LJFF = 7;

    @Override // X.C1D95, X.C1D9D
    public final void LIZ() {
        FeedImShareGuideObserver feedImShareGuideObserver = this.LIZLLL;
        if (feedImShareGuideObserver != null) {
            feedImShareGuideObserver.LJI();
        }
    }

    @Override // X.C1D95, X.C1D9D
    public final void reset() {
        this.LJ = MobTriggerMode.NONE;
    }

    @Override // X.C1D95, X.C1D9D
    public final void LJFF() {
        super.LJFF();
        FeedImShareGuideObserver feedImShareGuideObserver = this.LIZLLL;
        if (feedImShareGuideObserver != null) {
            feedImShareGuideObserver.LIZIZ();
        }
    }

    @Override // X.C1D95, X.C1D9D
    public final boolean LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return C1849430y7O.LIZJ(this.LJFF, videoItemParams.getAweme());
    }

    @Override // X.C1D95
    public final Map<String, String> LJII(Aweme aweme) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show_type", "quick_share"));
        String value = this.LJ.getValue();
        if (value != null) {
            mapMutableMapOf.put("trigger_mode", value);
        }
        return mapMutableMapOf;
    }

    @Override // X.C1D9D
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        String eventType = feedParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (C1849430y7O.LIZIZ(eventType) && IMFeedShareGuideBarExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1D9D
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Aweme aweme;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if (C098S.LIZ(Boolean.valueOf(C1849430y7O.LIZJ(this.LJFF, aweme)))) {
                IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" :not show: isGuideTypeEnable: ");
                sb.append(this.LJFF);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return false;
            }
            if (!aweme.isFamiliar() && aweme.getFollowStatus() != 2) {
                double d = 60;
                if (!C1D96.LIZIZ(aweme, C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time", 0L), (long) (IMFeedShareGuideBarExperiment.LIZIZ().LJ() * d * d)) && !LJIIJ()) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.QUICK_SHARE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ);
                    sb2.append(" :not show: isMeetFrequency");
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    Object obj = FeedImShareGuideStatistics.LIZ;
                    FeedImShareGuideStatistics.LIZ("frequency_control", aweme.getAid(), this.LJ.getValue(), null, null, FeedShareGuideBtnType7Logic.class.getSimpleName(), 24);
                    return false;
                }
                return true;
            }
            IMModuleTag iMModuleTag3 = IMModuleTag.QUICK_SHARE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ);
            sb3.append(" :not show: followStatue");
            IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
        }
        return false;
    }

    @Override // X.C1D95, X.C1D9D
    public final void LIZIZ(QContext qContext, Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        VideoItemParams videoItemParamsLJIIIIZZ = LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ == null) {
            return;
        }
        ALambdaS623S0200000_48 aLambdaS623S0200000_48 = new ALambdaS623S0200000_48(this, videoItemParamsLJIIIIZZ, 3);
        AFLambdaS377S0000000_19 shouldShower = AFLambdaS377S0000000_19.get$arr$(377);
        Intrinsics.checkNotNullParameter(shouldShower, "shouldShower");
        FeedImShareGuideObserver feedImShareGuideObserver = new FeedImShareGuideObserver(qContext, videoItemParamsLJIIIIZZ, aLambdaS623S0200000_48, shouldShower);
        this.LIZLLL = feedImShareGuideObserver;
        feedImShareGuideObserver.LIZJ(fragment, feedItemViewModel);
    }
}
