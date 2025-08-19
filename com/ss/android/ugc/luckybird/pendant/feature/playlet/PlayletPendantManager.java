package com.ss.android.ugc.luckybird.pendant.feature.playlet;

import X.C0G8K;
import X.C1133690fUy;
import X.C1134350fW2;
import X.C1134720fWd;
import X.C1135780fYL;
import X.C1137170faa;
import X.C1697090u9g;
import X.C790710UtG;
import X.C963480b4R;
import X.InterfaceC1129310fNu;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.luckybird.pendant.service.NewPendantFeedComponent;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletPendantManager {
    public static volatile boolean LIZ;
    public static final IPlayletIncentiveNetApi LIZIZ;
    public static final String LIZJ;

    public interface IPlayletIncentiveNetApi {
        @Headers({"Content-Type:application/json; charset=utf-8"})
        @POST
        Observable<C963480b4R> getPlayletIncentivePendantInfo(@Url String str, @Body RequestBody requestBody);
    }

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZIZ = (IPlayletIncentiveNetApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(IPlayletIncentiveNetApi.class);
        LIZJ = "/aweme/ug/lite/mini_series/widget/process_bar";
    }

    public static boolean LJII() {
        String str;
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZLLL;
        if (c790710UtG != null) {
            str = c790710UtG.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual("task_page_scene", str)) {
            String str2 = C0G8K.LIZLLL;
            NewPendantFeedComponent.l.getClass();
            if (Intrinsics.areEqual(str2, LIZLLL(NewPendantFeedComponent.f14053m))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZIZ() {
        String str;
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        String bizParam = null;
        if ((currentActivity instanceof InterfaceC1129310fNu) && (interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity) != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
            bizParam = playletVideoParamM.getBizParam();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentTaskId:");
        sb.append(bizParam);
        sb.append(", activity");
        sb.append(currentActivity);
        C1137170faa.LIZ(4, "PlayletPendantManager", StringBuilderCache.release(sb));
        if (bizParam != null && StringExtKt.isNotNullOrEmpty(bizParam)) {
            Object objOpt = new JSONObject(bizParam).opt("task_id");
            if ((objOpt instanceof String) && (str = (String) objOpt) != null) {
                return str;
            }
        }
        return "600723";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ() {
        /*
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r6 = r0.getCurrentActivity()
            if (r6 != 0) goto Lc
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
        Lc:
            boolean r0 = r6 instanceof X.InterfaceC1129310fNu
            java.lang.String r7 = "playlet_task_page"
            r5 = 4
            java.lang.String r4 = "PlayletPendantManager"
            r3 = 0
            if (r0 == 0) goto L86
            r0 = r6
            X.0fNu r0 = (X.InterfaceC1129310fNu) r0
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r2 = r0.M()
            if (r2 == 0) goto L84
            java.lang.String r1 = r2.getPreviousPage()
        L25:
            r0 = r6
            X.0fNu r0 = (X.InterfaceC1129310fNu) r0
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r0 = r0.M()
            if (r0 == 0) goto L33
            r0.getBizParam()
        L33:
            java.lang.String r0 = "playlet_center_page_stream"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "task_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4f
            if (r2 == 0) goto L49
            java.lang.String r3 = r2.getBizParam()
        L49:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L86
        L4f:
            java.lang.String r0 = "IPlayletVideoPlayActivity, page = playlet_task_page"
            X.C1137170faa.LIZ(r5, r4, r0)
            r3 = r7
        L55:
            boolean r0 = r6 instanceof X.InterfaceC1135470fXq
            if (r0 == 0) goto L8a
            X.0fXq r6 = (X.InterfaceC1135470fXq) r6
            if (r6 == 0) goto L8a
            java.lang.String r2 = r6.getPreviousPage()
            java.lang.String r1 = r6.getEnterMethod()
            java.lang.String r0 = "incentive_task_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L89
            java.lang.String r0 = "playlet_task"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L7d
            java.lang.String r0 = "playlet_task_hide_pendant"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L89
        L7d:
            java.lang.String r0 = "IPlayletCenterActivity, page = playlet_task_page"
            X.C1137170faa.LIZ(r5, r4, r0)
            return r7
        L83:
            r2 = r3
        L84:
            r1 = r3
            goto L25
        L86:
            java.lang.String r3 = "playlet"
            goto L55
        L89:
            return r3
        L8a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.feature.playlet.PlayletPendantManager.LIZJ():java.lang.String");
    }

    public static JSONObject LIZ() throws JSONException, NumberFormatException {
        String str;
        String str2;
        int i;
        long totalEpisode;
        long watchedEpisode;
        long totalDuration;
        float f;
        int iLIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        String strOptString;
        SeriesStructV2 seriesStructV2;
        PlayletVideoParam playletVideoParamM;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct;
        PlayletVideoParam playletVideoParamM2;
        SeriesStructV2 seriesStructV23;
        SeriesStatsStruct seriesStatsStruct2;
        SeriesStructV2 seriesStructV24;
        NewPendantFeedComponent.l.getClass();
        Aweme aweme = NewPendantFeedComponent.f14053m;
        PlayletVideoParam playletVideoParamM3 = null;
        Map<String, String> mapLJII = C1697090u9g.LJII("playlet", "", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playlet_id", LIZLLL(aweme));
        Integer numValueOf = null;
        if (aweme != null && (seriesStructV24 = aweme.seriesInfo) != null) {
            str = seriesStructV24.seriesName;
        } else {
            str = null;
        }
        jSONObject.put("playlet_name", str);
        jSONObject.put("playlet_type", LJ(aweme));
        if (mapLJII != null) {
            str2 = mapLJII.get("episode_rank");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                Intrinsics.checkNotNull(str2);
                i = Integer.parseInt(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.fea.pla2.PlayletPendantManager", "gford", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            i = 1;
        }
        jSONObject.put("from_order", i);
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        ComponentCallbacks2 currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        long totalDuration2 = 0;
        if (aweme != null && (seriesStructV23 = aweme.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV23.stats) != null) {
            totalEpisode = seriesStatsStruct2.totalEpisode;
        } else {
            totalEpisode = 0;
        }
        if (totalEpisode <= 0 && (currentActivity instanceof InterfaceC1129310fNu)) {
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu != null) {
                playletVideoParamM2 = interfaceC1129310fNu.M();
            } else {
                playletVideoParamM2 = null;
            }
            if (playletVideoParamM2 != null) {
                totalEpisode = playletVideoParamM2.getTotalEpisode();
            } else {
                totalEpisode = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTotalEpisode:");
        sb.append(totalEpisode);
        C1137170faa.LIZ(3, "PlayletPendantManager", StringBuilderCache.release(sb));
        jSONObject.put("total_episode", totalEpisode);
        ComponentCallbacks2 currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 == null) {
            currentActivity2 = ActivityStack.getTopActivity();
        }
        if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
            watchedEpisode = seriesStatsStruct.currentEpisode;
        } else {
            watchedEpisode = 0;
        }
        if (watchedEpisode <= 0 && (currentActivity2 instanceof InterfaceC1129310fNu)) {
            InterfaceC1129310fNu interfaceC1129310fNu2 = (InterfaceC1129310fNu) currentActivity2;
            if (interfaceC1129310fNu2 != null) {
                playletVideoParamM = interfaceC1129310fNu2.M();
            } else {
                playletVideoParamM = null;
            }
            if (playletVideoParamM != null) {
                watchedEpisode = playletVideoParamM.getWatchedEpisode();
            } else {
                watchedEpisode = 0;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getWatchedEpisode:");
        sb2.append(watchedEpisode);
        C1137170faa.LIZ(3, "PlayletPendantManager", StringBuilderCache.release(sb2));
        jSONObject.put("watched_episode", watchedEpisode);
        ComponentCallbacks2 currentActivity3 = appMonitor.getCurrentActivity();
        if (currentActivity3 == null) {
            currentActivity3 = ActivityStack.getTopActivity();
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            totalDuration = seriesStructV2.getTotalDuration();
        } else {
            totalDuration = 0;
        }
        if (totalDuration <= 0 && (currentActivity3 instanceof InterfaceC1129310fNu)) {
            InterfaceC1129310fNu interfaceC1129310fNu3 = (InterfaceC1129310fNu) currentActivity3;
            if (interfaceC1129310fNu3 != null) {
                playletVideoParamM3 = interfaceC1129310fNu3.M();
            }
            if (playletVideoParamM3 != null) {
                totalDuration2 = playletVideoParamM3.getTotalDuration();
            }
            totalDuration = totalDuration2;
        }
        jSONObject.put("total_duration", totalDuration);
        IncentivePendantPresenter.LIZ.getClass();
        C1135780fYL c1135780fYL = IncentivePendantPresenter.LJII;
        if (c1135780fYL != null) {
            f = c1135780fYL.LJII;
        } else {
            f = 0.0f;
        }
        if (c1135780fYL != null) {
            iLIZ = c1135780fYL.LIZ();
        } else {
            iLIZ = 0;
        }
        C1135780fYL c1135780fYL2 = IncentivePendantPresenter.LJII;
        if (c1135780fYL2 != null) {
            numValueOf = Integer.valueOf(c1135780fYL2.LIZ());
        }
        jSONObject.put("old_circle_times", numValueOf);
        jSONObject.put("left_times", (int) ((1 - f) * iLIZ));
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            JSONObject logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
            if (logExtraJSONObject != null && (strOptString = logExtraJSONObject.optString("req_id", "")) != null) {
                jSONObject.put("req_id", strOptString);
            }
            Long creativeId = awemeRawAdLIZIZ.getCreativeId();
            if (creativeId != null) {
                jSONObject.put("creative_id", creativeId.longValue());
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getAwemeInfo:");
        sb3.append(jSONObject);
        C1137170faa.LIZ(3, "PlayletPendantManager", StringBuilderCache.release(sb3));
        return jSONObject;
    }

    public static String LIZLLL(Aweme aweme) {
        String str;
        PlayletVideoParam playletVideoParamM;
        String playletId;
        SeriesStructV2 seriesStructV2;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || (str = seriesStructV2.seriesId) == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(str) && (currentActivity instanceof InterfaceC1129310fNu)) {
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null || (playletId = playletVideoParamM.getPlayletId()) == null) {
                return "";
            }
            return playletId;
        }
        return str;
    }

    public static boolean LJI(C1133690fUy c1133690fUy) {
        String strLIZIZ;
        C1134350fW2 c1134350fW2LJ;
        if (c1133690fUy != null && (c1134350fW2LJ = c1133690fUy.LJ()) != null) {
            strLIZIZ = c1134350fW2LJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!Intrinsics.areEqual(strLIZIZ, "playlet_auto_award") && !Intrinsics.areEqual(strLIZIZ, "playlet_not_award") && !Intrinsics.areEqual(strLIZIZ, "playlet_hand_award")) {
            return false;
        }
        return true;
    }

    public static String LJ(Aweme aweme) {
        String str;
        String ugPendantPanyType;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        Map<String, String> mapLJII = C1697090u9g.LJII("playlet", "", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        String str2 = "";
        if (mapLJII == null || (str = mapLJII.get("ce_content_pany_type")) == null) {
            str = "";
        }
        if (currentActivity instanceof InterfaceC1129310fNu) {
            PlayletVideoParam playletVideoParamM = null;
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu != null) {
                playletVideoParamM = interfaceC1129310fNu.M();
            }
            if (StringsKt__StringsKt.isBlank(str)) {
                if (playletVideoParamM != null && (ugPendantPanyType = playletVideoParamM.getUgPendantPanyType()) != null) {
                    str2 = ugPendantPanyType;
                }
                str = str2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panyType:");
        sb.append(str);
        C1137170faa.LIZ(3, "PlayletPendantManager", StringBuilderCache.release(sb));
        return str;
    }

    public static void LJFF(Function1 callback) {
        String strLJII;
        PlayletVideoParam playletVideoParamM;
        Aweme aweme;
        C1133690fUy c1133690fUy;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ) {
            C1137170faa.LIZ(4, "PlayletPendantManager", "getPlayletIncentiveInfo is requesting");
            return;
        }
        boolean z = true;
        LIZ = true;
        JsonObject jsonObject = new JsonObject();
        IncentivePendantPresenter.LIZ.getClass();
        C1134720fWd c1134720fWdLJIIJ = IncentivePendantPresenter.LJIIJ();
        String bizParam = null;
        if (c1134720fWdLJIIJ != null && (c1133690fUy = c1134720fWdLJIIJ.LIZ) != null) {
            strLJII = c1133690fUy.LJII();
        } else {
            strLJII = null;
        }
        if (!Intrinsics.areEqual(strLJII, "unlogin") && !Intrinsics.areEqual(strLJII, "/2329/pendant_v2/pendant_v2_default/") && !Intrinsics.areEqual(strLJII, "update_newbie")) {
            strLJII = LiveAudienceAvatarConfig.DEFAULT;
        }
        jsonObject.addProperty("pendant_unique_key", strLJII);
        jsonObject.addProperty("local_scene", LIZJ());
        jsonObject.addProperty("forward_server", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ()));
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (currentActivity instanceof InterfaceC1129310fNu) {
            NewPendantFeedComponent.l.getClass();
            Aweme aweme2 = NewPendantFeedComponent.f14053m;
            if (aweme2 == null || !aweme2.isAd() || (aweme = NewPendantFeedComponent.f14053m) == null || aweme.isLive()) {
                z = false;
            }
            jsonObject.addProperty("playlet_ad", Boolean.valueOf(z));
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                bizParam = playletVideoParamM.getBizParam();
            }
            jsonObject.addProperty("biz_param", bizParam);
            if (LJII()) {
                jsonObject.addProperty("speed_status", Boolean.TRUE);
            }
        }
        IPlayletIncentiveNetApi iPlayletIncentiveNetApi = LIZIZ;
        String str = LIZJ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        iPlayletIncentiveNetApi.getPlayletIncentivePendantInfo(str, requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, (Function1<? super RemoteViews, Unit>) 277), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, (Function1<? super RemoteViews, Unit>) 278), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }
}
