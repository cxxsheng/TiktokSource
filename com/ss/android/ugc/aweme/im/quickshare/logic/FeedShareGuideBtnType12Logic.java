package com.ss.android.ugc.aweme.im.quickshare.logic;

import X.C1754050vdY;
import X.C1849340y7F;
import X.C1849350y7G;
import X.C1849360y7H;
import X.C1849430y7O;
import X.C1D95;
import X.C1D96;
import X.C1D99;
import X.C968700bCr;
import X.C968710bCs;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FeedShareGuideBtnType12Logic extends C1D95 {
    public C1D99 LIZLLL;
    public IFeedGuideShareDataFetcher LJFF;
    public final int LJ = 12;
    public MobTriggerMode LJI = MobTriggerMode.NONE;

    @Override // X.C1D95
    public final IFeedGuideShareDataFetcher LJI() {
        return this.LJFF;
    }

    @Override // X.C1D95, X.C1D9D
    public final void LIZ() {
        C1D99 c1d99 = this.LIZLLL;
        if (c1d99 != null) {
            c1d99.LJI();
        }
    }

    @Override // X.C1D95, X.C1D9D
    public final void reset() {
        this.LJI = MobTriggerMode.NONE;
    }

    @Override // X.C1D95, X.C1D9D
    public final void LJFF() {
        super.LJFF();
        C1D99 c1d99 = this.LIZLLL;
        if (c1d99 != null) {
            c1d99.LIZIZ();
        }
    }

    @Override // X.C1D95, X.C1D9D
    public final boolean LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return C1849430y7O.LIZJ(this.LJ, videoItemParams.getAweme());
    }

    public static int LJIIJJI(Aweme aweme) {
        if (aweme == null) {
            return 0;
        }
        int i = aweme.shareBtnRecallType;
        C968700bCr c968700bCr = C968710bCs.LIZ;
        if (ImDebugShareBtnSetting.LIZ() > 0) {
            return ImDebugShareBtnSetting.LIZ();
        }
        return i;
    }

    @Override // X.C1D95
    public final Map<String, String> LJII(Aweme aweme) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show_type", "recall_for_share"));
        mapMutableMapOf.put("recall_type", String.valueOf(LJIIJJI(aweme)));
        String value = this.LJI.getValue();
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
        if (C1849430y7O.LIZIZ(eventType) && IMFeedShareGuideBarExperiment.LIZ() && C968710bCs.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1D9D
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Aweme aweme;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return false;
        }
        if (!C1849430y7O.LIZJ(this.LJ, aweme)) {
            IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(" :not show: isGuideTypeEnable: ");
            sb.append(this.LJ);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        C968700bCr c968700bCr = C968710bCs.LIZ;
        if (ImDebugShareBtnSetting.LIZ() <= 0 && LJIIJJI(aweme) <= 0) {
            IMModuleTag iMModuleTag2 = IMModuleTag.QUICK_SHARE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ);
            sb2.append(" :not show: checkShareBtnRecallType");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ);
            sb3.append(": share_btn_all_type is not meet, type is ");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
            return false;
        }
        int iLJIIJJI = LJIIJJI(aweme);
        C968700bCr c968700bCr2 = C968710bCs.LIZ;
        List<Integer> listLIZJ = c968700bCr2.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listLIZJ.contains(Integer.valueOf(iLJIIJJI)) || C1D96.LIZIZ(aweme, C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time_v2", 0L), c968700bCr2.LIZLLL()) || LJIIJ()) {
            return true;
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.QUICK_SHARE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(' ');
        sb4.append(this.LIZ);
        sb4.append(" is not meet frequency, last show time is ");
        sb4.append(C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time_v2", 0L));
        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.LIZ);
        sb5.append(" :not show: isMeetFrequency");
        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb5));
        Object obj = FeedImShareGuideStatistics.LIZ;
        FeedImShareGuideStatistics.LIZ("frequency_control", aweme.getAid(), this.LJI.getValue(), null, null, FeedShareGuideBtnType12Logic.class.getSimpleName(), 24);
        return false;
    }

    @Override // X.C1D95, X.C1D9D
    public final void LIZIZ(QContext qContext, Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Aweme aweme;
        IFeedGuideShareDataFetcher c1849340y7F;
        IMShortcutShareInfo iMShortcutShareInfo;
        int i;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        VideoItemParams videoItemParamsLJIIIIZZ = LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ == null) {
            return;
        }
        VideoItemParams videoItemParamsLJIIIIZZ2 = LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ2 != null) {
            aweme = videoItemParamsLJIIIIZZ2.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null && (iMShortcutShareInfo = aweme.imShortcutShareInfo) != null && ((i = iMShortcutShareInfo.recGroupType) == 1 || i == 2)) {
            if (C1849350y7G.LIZ == null) {
                C1849350y7G.LIZ = new C1849350y7G();
            }
            c1849340y7F = C1849350y7G.LIZ;
        } else if (aweme != null && aweme.isImSharedUidRec == 1) {
            if (C1849360y7H.LIZ == null) {
                C1849360y7H.LIZ = new C1849360y7H();
            }
            c1849340y7F = C1849360y7H.LIZ;
        } else {
            c1849340y7F = new C1849340y7F();
            this.LJFF = c1849340y7F;
            ALambdaS623S0200000_48 aLambdaS623S0200000_48 = new ALambdaS623S0200000_48(this, videoItemParamsLJIIIIZZ, 2);
            AFLambdaS377S0000000_19 shouldShower = AFLambdaS377S0000000_19.get$arr$(376);
            Intrinsics.checkNotNullParameter(shouldShower, "shouldShower");
            C1D99 c1d99 = new C1D99(qContext, videoItemParamsLJIIIIZZ, aLambdaS623S0200000_48, shouldShower);
            this.LIZLLL = c1d99;
            c1d99.LIZJ(fragment, feedItemViewModel);
        }
        if (c1849340y7F == null) {
            c1849340y7F = new C1849340y7F();
        }
        this.LJFF = c1849340y7F;
        ALambdaS623S0200000_48 aLambdaS623S0200000_482 = new ALambdaS623S0200000_48(this, videoItemParamsLJIIIIZZ, 2);
        AFLambdaS377S0000000_19 shouldShower2 = AFLambdaS377S0000000_19.get$arr$(376);
        Intrinsics.checkNotNullParameter(shouldShower2, "shouldShower");
        C1D99 c1d992 = new C1D99(qContext, videoItemParamsLJIIIIZZ, aLambdaS623S0200000_482, shouldShower2);
        this.LIZLLL = c1d992;
        c1d992.LIZJ(fragment, feedItemViewModel);
    }
}
