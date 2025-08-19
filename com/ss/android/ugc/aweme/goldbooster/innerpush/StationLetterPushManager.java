package com.ss.android.ugc.aweme.goldbooster.innerpush;

import X.C1740710vI2;
import X.C440180H7t;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget;
import com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterViewContent;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.StationLetterViewContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StationLetterPushManager implements IInnerPushHandler {
    public static final StationLetterPushManager INSTANCE = new StationLetterPushManager();
    public static final IInnerPushService innerPushService = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    public final QueryResult isEnableToDisplayPush() {
        CheckResult checkResultCheckCanShowNotification = checkCanShowNotification();
        if (checkResultCheckCanShowNotification.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultCheckCanShowNotification.getReason());
    }

    private final CheckResult checkCanShowNotification() {
        IExternalInnerPushService innerPushService2;
        if (!C440180H7t.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(C440180H7t.LIZIZ());
            IMLog.i("StationLetterPush", StringBuilderCache.release(sb));
            return new CheckResult(false, "main_process");
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return new CheckResult(false, "error");
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        Boolean boolValueOf = null;
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (innerPushService2 = iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService()) != null) {
            boolValueOf = Boolean.valueOf(innerPushService2.LJJIJ(activityLJ));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return new CheckResult(false, "live_playing");
        }
        return new CheckResult(true, "");
    }

    private final BannerWindowConfig getLongLinkStationLetterConfig(LongLinkStationLetterViewContent longLinkStationLetterViewContent) {
        int iLongValue;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new LongLinkStationLetterViewWidget(), longLinkStationLetterViewContent, "station_letter_id");
        Long duration = longLinkStationLetterViewContent.getDuration();
        if (duration == null || (iLongValue = (int) duration.longValue()) == 0) {
            iLongValue = 5000;
        }
        bannerWindowConfig.setShowDuration(iLongValue);
        return bannerWindowConfig;
    }

    private final BannerWindowConfig getStationLetterBannerConfig(StationLetterViewContent stationLetterViewContent) {
        int iLongValue;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new StationLetterViewWidget(), stationLetterViewContent, "station_letter_id");
        Long duration = stationLetterViewContent.getDuration();
        if (duration == null || (iLongValue = (int) duration.longValue()) == 0) {
            iLongValue = 5000;
        }
        bannerWindowConfig.setShowDuration(iLongValue);
        return bannerWindowConfig;
    }

    @JvmStatic
    public static final void showStationLetterPushInner(StationLetterViewContent stationLetterViewContent) {
        Intrinsics.checkNotNullParameter(stationLetterViewContent, "stationLetterViewContent");
        ALog.i("StationLetterPush", "showStationLetterPushInner ");
        StationLetterPushManager stationLetterPushManager = INSTANCE;
        String strAddInnerPushRequest = innerPushService.addInnerPushRequest(new InnerPushRequest("station_letter_id", InnerPushPriority.PriorityMin, stationLetterPushManager.getStationLetterBannerConfig(stationLetterViewContent), KickInnerPushPolicy.None, null, AFLambdaS346S0000000_48.get$arr$(188)), stationLetterPushManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBannerRequest ");
        sb.append(strAddInnerPushRequest);
        ALog.i("StationLetterPush", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void showLongLinkStationLetter(LongLinkStationLetterViewContent longLinkStationLetterViewContent) {
        Intrinsics.checkNotNullParameter(longLinkStationLetterViewContent, "longLinkStationLetterViewContent");
        ALog.i("StationLetterPush", "showLongLinkStationLetter ");
        StationLetterPushManager stationLetterPushManager = INSTANCE;
        String strAddInnerPushRequest = innerPushService.addInnerPushRequest(new InnerPushRequest("station_letter_id", InnerPushPriority.PriorityMin, stationLetterPushManager.getLongLinkStationLetterConfig(longLinkStationLetterViewContent), KickInnerPushPolicy.None, null, AFLambdaS346S0000000_48.get$arr$(187)), stationLetterPushManager);
        String str = "";
        if (Intrinsics.areEqual(strAddInnerPushRequest, "")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg_type", 0);
            eventMapBuilderNewBuilder.appendParam("sync_type", longLinkStationLetterViewContent.getSyncType());
            eventMapBuilderNewBuilder.appendParam("use_psort_params", longLinkStationLetterViewContent.getUserPsortParams() ? 1 : 0);
            String activityName = longLinkStationLetterViewContent.getActivityName();
            if (activityName != null) {
                str = activityName;
            }
            eventMapBuilderNewBuilder.appendParam("activity_name", str);
            eventMapBuilderNewBuilder.appendParam("fail_reason", "common condition not valid");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_inner_push_show_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushManager", "com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushManager", "showLongLinkStationLetter", "(Lcom/ss/android/ugc/aweme/goldbooster_api/innerpush/model/LongLinkStationLetterViewContent;)V", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBannerRequest ");
        sb.append(strAddInnerPushRequest);
        ALog.i("StationLetterPush", StringBuilderCache.release(sb));
    }
}
