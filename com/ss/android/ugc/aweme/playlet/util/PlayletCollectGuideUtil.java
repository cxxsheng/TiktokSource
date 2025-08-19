package com.ss.android.ugc.aweme.playlet.util;

import X.C1BTA;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectJumpPathExperiment;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletCollectGuideUtil {
    public static final PlayletCollectGuideUtil INSTANCE = new PlayletCollectGuideUtil();

    private final void jumpNewMixCollect(Context context) {
        String curSecUserId = AccountService.LIZLLL().userService().getCurSecUserId();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile");
        smartRouteBuildRoute.withParam("sec_uid", curSecUserId);
        smartRouteBuildRoute.withParam("tab_type", 16);
        smartRouteBuildRoute.withParam("collection_to_sub_tab", true);
        smartRouteBuildRoute.withParam("collection_sub_tab_id", 1);
        smartRouteBuildRoute.open();
    }

    private final void processJumpWhenOnDyLiteOrHuoShan(Context context, String str, String str2, Function0<Unit> function0) {
        String str3;
        if (!SeriesCollectJumpPathExperiment.LIZ()) {
            function0.invoke();
            return;
        }
        if (!C1BTA.LIZIZ.LJIJJ("homepage_playlet_stream")) {
            String curSecUserId = AccountService.LIZLLL().userService().getCurSecUserId();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile");
            smartRouteBuildRoute.withParam("sec_uid", curSecUserId);
            smartRouteBuildRoute.withParam("tab_type", 16);
            smartRouteBuildRoute.withParam("collection_to_sub_tab", true);
            smartRouteBuildRoute.withParam("collection_sub_tab_id", 9);
            smartRouteBuildRoute.open();
            return;
        }
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            str3 = (String) mapLIZIZ.get("first_page");
        } else {
            str3 = null;
        }
        if (!TextUtils.equals(str3, "homepage_playlet_stream") && !TextUtils.equals(str3, "playlet_center_page_stream")) {
            PlayletTabLogger.LJII.postValue(Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://land_tab?tabid=homepage_playlet_stream&from=notice_favourite_playlet&guide_series_id_list=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
            return;
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "sslocal://webcast_redirect?entry=playlet_my_record&active_tab=fav");
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute2.withParam("previous_page", str);
        smartRouteBuildRoute2.open();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public final void jumpCollect(Context context, String str, String str2, int i, Function0<Unit> originLogic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originLogic, "originLogic");
        if (i > 0) {
            jumpNewMixCollect(context);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!SeriesCollectJumpPathExperiment.LIZ()) {
                originLogic.invoke();
            } else {
                String curSecUserId = AccountService.LIZLLL().userService().getCurSecUserId();
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile");
                smartRouteBuildRoute.withParam("sec_uid", curSecUserId);
                smartRouteBuildRoute.withParam("tab_type", 16);
                smartRouteBuildRoute.withParam("collection_to_sub_tab", true);
                smartRouteBuildRoute.withParam("collection_sub_tab_id", 9);
                smartRouteBuildRoute.open();
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
