package com.ss.android.ugc.aweme.feed.controller;

import X.AbstractC19892712le;
import X.C11KV;
import X.C19893712lo;
import X.C19893912lq;
import X.C19894012lr;
import Y.AObjectS750S0100000_40;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderConfigV2;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderExperimentV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.StringList;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS159S0400000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedPrerenderControl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(538));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(359));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(360));

    public static void LIZ(IBaseListFragmentPanel iBaseListFragmentPanel, Aweme aweme, Aweme aweme2, Function2 function2) {
        Aweme nextAweme;
        C19893712lo c19893712lo;
        if (iBaseListFragmentPanel != null) {
            nextAweme = iBaseListFragmentPanel.getNextAweme(aweme);
        } else {
            nextAweme = null;
        }
        if (!Intrinsics.areEqual(nextAweme, aweme2)) {
            return;
        }
        if (C19893712lo.LJI) {
            C19893712lo.LJI = false;
            c19893712lo = C19893912lq.LJII;
        } else {
            c19893712lo = C19894012lr.LJII;
        }
        function2.invoke(c19893712lo, Boolean.FALSE);
    }

    public static void LIZIZ(IBaseListFragmentPanel iBaseListFragmentPanel, Aweme aweme, Aweme aweme2, AObjectS750S0100000_40 action) {
        String groupId;
        Long[] dynamicCallBucket;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!((SmartPredictPrerenderConfigV2) LIZJ.getValue()).getEnable()) {
            return;
        }
        StringList smart_feed_video_prerender_scene_config = PlayerSettingCenter.INSTANCE.getSMART_FEED_VIDEO_PRERENDER_SCENE_CONFIG();
        if (smart_feed_video_prerender_scene_config != null && !smart_feed_video_prerender_scene_config.isEmpty()) {
            String enterFrom = iBaseListFragmentPanel.getEnterFrom(true);
            Iterator<String> it = smart_feed_video_prerender_scene_config.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                if (Intrinsics.areEqual("all", next) || (enterFrom != null && Intrinsics.areEqual(enterFrom, next))) {
                }
            }
            return;
        }
        if (!Intrinsics.areEqual("homepage_hot", iBaseListFragmentPanel.getEnterFrom(true))) {
            return;
        }
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_multi_task_client_feeds");
        if (service != null && service.enable()) {
            SmartOutputData smartOutputDataLJII = service.LJII();
            Integer numValueOf = null;
            if (smartOutputDataLJII != null) {
                if (aweme == null || (groupId = aweme.getGroupId()) == null) {
                    groupId = "";
                }
                SmartOutputData smartOutputDataLJFF = smartOutputDataLJII.LJFF("play_time_bucket", groupId);
                if (smartOutputDataLJFF != null && smartOutputDataLJFF.success()) {
                    String label = smartOutputDataLJFF.getLabel();
                    SmartPredictPrerenderExperimentV2 smartPredictPrerenderExperimentV2 = SmartPredictPrerenderExperimentV2.LIZ;
                    if (label != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(label));
                    }
                    smartPredictPrerenderExperimentV2.getClass();
                    if (numValueOf != null && (dynamicCallBucket = ((SmartPredictPrerenderConfigV2) SmartPredictPrerenderExperimentV2.LIZJ.getValue()).getDynamicCallBucket()) != null) {
                        long jLongValue = dynamicCallBucket[numValueOf.intValue()].longValue();
                        if (jLongValue > 0) {
                            MainThreadExecutor.INSTANCE.LIZ(jLongValue, new C11KV(new ALambdaS159S0400000_40(iBaseListFragmentPanel, (IBaseListFragmentPanel) aweme, aweme2, (Aweme) action, (Function2<? super AbstractC19892712le, ? super Boolean, Unit>) 0)));
                        }
                    }
                }
            }
        }
    }
}
