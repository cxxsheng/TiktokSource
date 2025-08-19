package com.ss.android.excitingvideo.monitor;

import X.C0ION;
import X.C0IP9;
import X.C21452118qa;
import X.C21453018qj;
import X.C21475418uL;
import X.C21475518uM;
import X.C21477118uc;
import X.C283570AxE;
import X.C444430HOc;
import Y.ARunnableS0S0100200_44;
import Y.ARunnableS0S1202000_44;
import Y.ARunnableS17S2100000_44;
import Y.ARunnableS2S0111000_44;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS42S0201000_44;
import Y.ARunnableS43S1000000_44;
import Y.ARunnableS47S0101000_44;
import Y.ARunnableS54S1100000_44;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.settings.DeviceModelScoreSettingsHolder;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.network.BaseRequest;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ExcitingSdkMonitorUtils {
    public static double deviceOverallScore = -1.0d;
    public static String processName;

    public static int mapTempDataSourceToCacheSource(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            return i != 4 ? -1 : 2;
        }
        return 3;
    }

    public static int mapTempDataSourceToEnterFrom(int i) {
        if (i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                if (i != 5) {
                    return -i;
                }
                return 3;
            }
        }
        return i2;
    }

    public static String getProcessName() {
        if (processName == null) {
            processName = processNameFromLinuxFile(Process.myPid());
        }
        return processName;
    }

    public static double getDeviceOverallScore() {
        JsonObject jsonObject;
        if (deviceOverallScore == -1.0d && (jsonObject = DeviceModelScoreSettingsHolder.INSTANCE.get()) != null && jsonObject.has("overall_score")) {
            deviceOverallScore = jsonObject.get("overall_score").getAsDouble();
        }
        return deviceOverallScore;
    }

    public static C21477118uc createEventParams() throws JSONException {
        C21477118uc c21477118uc = new C21477118uc();
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class);
        if (iAppContextDepend != null) {
            c21477118uc.LIZ.putOpt(Constants.APP_ID, iAppContextDepend.getAppId());
            c21477118uc.LIZ.putOpt("app_name", iAppContextDepend.getAppName());
        }
        c21477118uc.LIZ.put("processName", getProcessName());
        c21477118uc.LIZ.put("sdk_version", "3.8.3");
        c21477118uc.LIZ.put("enable_thread_opt", BDARExecutors.INSTANCE.getEnableThreadOpt());
        c21477118uc.LIZIZ.put("device_overall_score", getDeviceOverallScore());
        return c21477118uc;
    }

    public static JSONObject addEventV3AdParams(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.putOpt("has_v3", ProfileManager.VERSION);
            jSONObject.putOpt("params_for_special", "unify_ad_sdk");
            jSONObject.remove("ad_info");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "aev3adp", "org/json/JSONException", ProfileManager.VERSION);
            RewardLogUtils.debug("addEventV3AdParams e:" + e);
            return jSONObject;
        }
    }

    public static C21477118uc createEventParams(ExcitingAdParamsModel excitingAdParamsModel) throws JSONException {
        if (excitingAdParamsModel == null) {
            return createEventParams();
        }
        C21477118uc c21477118ucCreateEventParams = createEventParams();
        c21477118ucCreateEventParams.LIZ.put("ad_from", excitingAdParamsModel.getAdFrom());
        c21477118ucCreateEventParams.LIZ.put("creator_id", excitingAdParamsModel.getCreatorId());
        return c21477118ucCreateEventParams;
    }

    public static int getDefaultVideoResolutionType(VideoAd videoAd) {
        int i = C0IP9.LIZ[C21475518uM.LIZ(videoAd).ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 3;
            }
            if (i != 5) {
                return 6;
            }
            return 8;
        }
        return 0;
    }

    public static String getVideoSourceType(VideoAd videoAd) {
        VideoPlayModel videoPlayModelFrom = VideoPlayModel.from(videoAd);
        if (videoPlayModelFrom != null) {
            if (!TextUtils.isEmpty(videoPlayModelFrom.getVideoModel())) {
                return "video_model";
            }
            if (!TextUtils.isEmpty(videoPlayModelFrom.getVideoId())) {
                return "video_id";
            }
            return "unknown";
        }
        return "unknown";
    }

    public static void monitorSDKCallbackError(String str) {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS43S1000000_44(str, 0));
        } else {
            monitorSDKCallbackError(str, InnerVideoAd.inst().getVideoAd(null, null));
        }
    }

    public static void monitorAdLifecycleTimestamp(VideoAd videoAd) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS380S0100000_44(videoAd, 81));
            return;
        }
        if (videoAd == null || videoAd.getAdParamsModel() == null) {
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
            MonitorParams monitorParams = videoAd.getMonitorParams();
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_request_begin", monitorParams.getRequestBeginTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_request_end", monitorParams.getRequestEndTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_parser", monitorParams.getAdParserEndTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_create_page", monitorParams.getStartExcitingVideoCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_load_template_begin", monitorParams.getDynamicTempLoadBeginCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_load_template_end", monitorParams.getDynamicTempLoadSuccCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_render_begin", monitorParams.getDynamicRenderBeginCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_render_end", monitorParams.getDynamicRenderSuccessCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_video_first_frame", monitorParams.getVideoFirstFrameCurTime());
            c21477118ucCreateEventParams.LIZIZ.put("timestamp_ad_close", System.currentTimeMillis());
            executeMonitor("bdar_ad_lifecycle_timestamp", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moadlif1tim3", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("monitor ad lifecycle error", e);
        }
    }

    public static String processNameFromLinuxFile(int i) throws Throwable {
        BufferedReader bufferedReader;
        if (i != 0) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/proc/");
                    sb.append(i);
                    sb.append("/cmdline");
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i2 = bufferedReader.read();
                    if (i2 > 0) {
                        sb2.append((char) i2);
                    } else {
                        sb2.trimToSize();
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.exc.mon.exc1", "prnaflin3fi", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return string;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader2 = bufferedReader;
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "prnaflin3fi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        return "";
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.exc.mon.exc1", "prnaflin3fi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        return "";
                    }
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th;
                    } catch (IOException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.exc.mon.exc1", "prnaflin3fi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        throw th;
                    }
                }
                throw th;
            }
        } else {
            return "";
        }
    }

    public static C21477118uc createEventParams(BaseAd baseAd) throws JSONException {
        if (baseAd == null) {
            return createEventParams();
        }
        C21477118uc c21477118ucCreateEventParams = createEventParams();
        MonitorParams monitorParams = baseAd.getMonitorParams();
        c21477118ucCreateEventParams.LIZ.put("ad_from", monitorParams.getAdFrom());
        c21477118ucCreateEventParams.LIZ.put("creator_id", monitorParams.getCreatorId());
        c21477118ucCreateEventParams.LIZ.put("creator_scene", monitorParams.getCreatorScene());
        if (monitorParams.getLynxTemplateLoadData() != null) {
            c21477118ucCreateEventParams.LIZ.put("container_type", monitorParams.getLynxTemplateLoadData().LIZ.getDesc());
            c21477118ucCreateEventParams.LIZ.put("container_id", monitorParams.getLynxTemplateLoadData().LIZLLL);
            c21477118ucCreateEventParams.LIZ.put("render_mode", monitorParams.getLynxTemplateLoadData().LIZIZ.getDesc());
            c21477118ucCreateEventParams.LIZIZ.put("inspire_time_max", monitorParams.getLynxTemplateLoadData().LIZJ);
        }
        c21477118ucCreateEventParams.LIZ.put("rit", baseAd.getRit());
        c21477118ucCreateEventParams.LIZ.put("ad_index", baseAd.getAdIndex());
        c21477118ucCreateEventParams.LIZ.put("ad_count", baseAd.getAdCount());
        c21477118ucCreateEventParams.LIZ.put("is_preload", monitorParams.isPreload() ? 1 : 0);
        c21477118ucCreateEventParams.LIZJ.putOpt("creative_id", String.valueOf(baseAd.getId()));
        c21477118ucCreateEventParams.LIZJ.put("ad_id", String.valueOf(baseAd.getAdId()));
        c21477118ucCreateEventParams.LIZJ.putOpt("request_id", baseAd.getRequestId());
        if (baseAd instanceof VideoAd) {
            c21477118ucCreateEventParams.LIZJ.put("video_id", ((VideoAd) baseAd).getVideoId());
        }
        if (baseAd.getAdMeta() != null && baseAd.getAdMeta().getStyleInfo() != null) {
            c21477118ucCreateEventParams.LIZJ.put("template_url", baseAd.getAdMeta().getStyleInfo().getTemplateUrl());
            c21477118ucCreateEventParams.LIZJ.put("style_id", baseAd.getAdMeta().getStyleInfo().getStyleId());
        }
        c21477118ucCreateEventParams.LIZIZ.put("ad_times", monitorParams.getAdTimes());
        c21477118ucCreateEventParams.LIZIZ.put("ad_times_without_change", monitorParams.getAdTimesWithoutChange());
        return c21477118ucCreateEventParams;
    }

    public static void executeMonitor(String str, C21477118uc c21477118uc) throws JSONException {
        AdLog.Log log = AdLog.get();
        log.event(str);
        c21477118uc.getClass();
        JSONObject jSONObject = new JSONObject();
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject, c21477118uc.LIZ);
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject, c21477118uc.LIZIZ);
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject, c21477118uc.LIZJ);
        addEventV3AdParams(jSONObject);
        log.param(jSONObject);
        log.sendV3(null, false);
        C21453018qj c21453018qj = C21453018qj.LIZJ;
        JSONObject jSONObject2 = c21477118uc.LIZ;
        JSONObject jSONObject3 = c21477118uc.LIZIZ;
        JSONObject jSONObject4 = c21477118uc.LIZJ;
        SDKMonitor sDKMonitor = c21453018qj.LIZIZ;
        if (sDKMonitor != null) {
            sDKMonitor.monitorEvent(str, jSONObject2, jSONObject3, jSONObject4);
        }
    }

    public static void addResolution(JSONObject jSONObject, VideoAd videoAd) throws JSONException {
        String resolution;
        int i;
        SdkAbTestParams sdkAbTestParams;
        C283570AxE<Boolean> c283570AxELJIL;
        MonitorParams monitorParams;
        try {
            jSONObject.put("default_resolution", getDefaultVideoResolutionType(videoAd));
            if (videoAd != null && (monitorParams = videoAd.getMonitorParams()) != null) {
                resolution = monitorParams.getResolution();
            } else {
                resolution = null;
            }
            jSONObject.put("resolution", resolution);
            int i2 = 0;
            if (C21475418uL.LIZ(videoAd)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("bit_rate_open", i);
            if (videoAd != null && (sdkAbTestParams = videoAd.getSdkAbTestParams()) != null && (c283570AxELJIL = sdkAbTestParams.LJIL()) != null && Intrinsics.areEqual(com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.getValue(c283570AxELJIL, videoAd), Boolean.TRUE)) {
                i2 = 1;
            }
            jSONObject.put("video_pre_render", i2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "ares10", "org/json/JSONException", ProfileManager.VERSION);
            RewardLogUtils.debug("$TAG addResolution() called with: category = [" + jSONObject + "], videoAd = [" + videoAd + "]");
        }
    }

    public static void monitorLynxRenderTime(BaseAd baseAd, int i) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS47S0101000_44(baseAd, i, 4));
            return;
        }
        if (baseAd == null) {
            return;
        }
        MonitorParams monitorParams = baseAd.getMonitorParams();
        long dynamicRenderSuccessCurTime = monitorParams.getDynamicRenderSuccessCurTime() - monitorParams.getDynamicStartCurTime();
        monitorParams.setDurationViewRender(dynamicRenderSuccessCurTime);
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i);
            c21477118ucCreateEventParams.LIZIZ.put("duration", dynamicRenderSuccessCurTime);
            executeMonitor("bdar_lynx_render_time", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "molyrenti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void monitorSDKCallbackError(String str, BaseAd baseAd) {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS54S1100000_44(baseAd, str, 4));
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str);
            C21453018qj c21453018qj = C21453018qj.LIZJ;
            JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
            JSONObject jSONObject2 = c21477118ucCreateEventParams.LIZIZ;
            JSONObject jSONObject3 = new JSONObject();
            com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject3, c21477118ucCreateEventParams.LIZ);
            com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject3, c21477118ucCreateEventParams.LIZIZ);
            com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObject3, c21477118ucCreateEventParams.LIZJ);
            SDKMonitor sDKMonitor = c21453018qj.LIZIZ;
            if (sDKMonitor != null) {
                sDKMonitor.monitorEvent("bdar_sdk_callback_error", jSONObject, jSONObject2, jSONObject3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "mosdkcal1er", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorCallbackError() called with: eventName = [bdar_sdk_callback_error] e ");
            sb.append(Log.getStackTraceString(e));
            RewardLogUtils.debug(StringBuilderCache.release(sb));
        }
    }

    public static void monitorAdCacheExpired(BaseAd baseAd, long j, long j2) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS0S0100200_44(baseAd, j, j2, 1));
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                c21477118ucCreateEventParams.LIZIZ.put("cache_duration_ms", j);
                c21477118ucCreateEventParams.LIZIZ.put("expired_duration_ms", j2);
                executeMonitor("bdar_ad_cache_expired", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "monitorAdCacheExpired", "java/lang/Exception", ProfileManager.VERSION);
                RewardLogUtils.error(e.toString());
            }
        }
    }

    public static void monitorInvaildAdModel(final String str, final String str2, final String str3) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18us
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorInvaildAdModel(str, str2, str3);
                }
            });
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "error";
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams();
            c21477118ucCreateEventParams.LIZ.put("ad_from", str);
            c21477118ucCreateEventParams.LIZ.put("creator_id", str2);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str3);
            executeMonitor("bdar_invaild_ad_model", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moinv17admod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void monitorNextRewardOpen(final VideoAd videoAd, final long j, final int i) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uo
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorNextRewardOpen(videoAd, j, i);
                }
            });
            return;
        }
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
                c21477118ucCreateEventParams.LIZIZ.put("duration", j);
                c21477118ucCreateEventParams.LIZ.put("preload_type", i);
                executeMonitor("bdar_next_reward_open", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "monexrewop", "java/lang/Exception", ProfileManager.VERSION);
                RewardLogUtils.error(e.toString());
            }
        }
    }

    public static void monitorLynxTemplateLoadTime(BaseAd baseAd, boolean z, int i) throws JSONException {
        int i2;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS2S0111000_44(baseAd, z, i, 1));
            return;
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            MonitorParams monitorParams = baseAd.getMonitorParams();
            long dynamicTempLoadSuccCurTime = monitorParams.getDynamicTempLoadSuccCurTime() - monitorParams.getDynamicStartCurTime();
            monitorParams.setDurationTemplateLoad(dynamicTempLoadSuccCurTime);
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_success", i2);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i);
                c21477118ucCreateEventParams.LIZIZ.put("duration", dynamicTempLoadSuccCurTime);
                if (!z && baseAd.getAdMeta() != null && baseAd.getAdMeta().getStyleInfo() != null) {
                    c21477118ucCreateEventParams.LIZJ.put("style_info", baseAd.getAdMeta().getStyleInfo());
                }
                executeMonitor("bdar_lynx_template_load_time", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "molytemloti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorVideoBitRateSelect(VideoAd videoAd, Map<String, String> map, int i) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS42S0201000_44(videoAd, map, i, 2));
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
            if (videoAd != null) {
                c21477118ucCreateEventParams.LIZ.put("vid", videoAd.getVideoId());
            }
            addResolution(c21477118ucCreateEventParams.LIZ, videoAd);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i);
            if (map != null && !map.isEmpty()) {
                for (String str : C0ION.LIZ) {
                    if (map.containsKey(str)) {
                        try {
                            c21477118ucCreateEventParams.LIZ.put(str, Long.parseLong(map.get(str)));
                        } catch (NumberFormatException | JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "movibit2ratsel", "org/json/JSONException", ProfileManager.VERSION);
                            RewardLogUtils.debug("$TAG monitorVideoBitRateSelect() called with: e = [" + e + "]");
                        }
                    }
                }
                if (map.containsKey("error_desc")) {
                    c21477118ucCreateEventParams.LIZ.put("error_msg", map.get("error_desc"));
                }
                c21477118ucCreateEventParams.LIZJ.put("result_extra", map.toString());
            }
            executeMonitor("bdar_bit_rate_select", c21477118ucCreateEventParams);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.exc.mon.exc1", "movibit2ratsel", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.debug("$TAG monitorVideoBitRateSelect() called with: ad = [" + videoAd + "], result = [" + map + "], rewardAdType = [" + i + "], e = [" + e2 + "]");
        }
    }

    public static void monitorFirstFrame(VideoAd videoAd, boolean z, int i) throws JSONException {
        long validDuration;
        int i2;
        int i3;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS2S0111000_44(videoAd, z, i, 2));
            return;
        }
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            MonitorParams monitorParams = videoAd.getMonitorParams();
            if (z) {
                monitorParams.setDurationLaunch(monitorParams.getDynamicStartCurTime() - monitorParams.getStartExcitingVideoCurTime());
                monitorParams.setDurationTemplateLoad(monitorParams.getDynamicTempLoadSuccCurTime() - monitorParams.getDynamicStartCurTime());
                monitorParams.setDurationViewRender(monitorParams.getDynamicRenderSuccessCurTime() - monitorParams.getDynamicTempLoadSuccCurTime());
                monitorParams.setDurationCacheData(monitorParams.getDynamicStartCurTime() - monitorParams.getDataReceivedCurTime());
            } else {
                if (monitorParams.getStartFallbackCurTime() > 0) {
                    monitorParams.setDurationLaunch(monitorParams.getDynamicStartCurTime() - monitorParams.getStartExcitingVideoCurTime());
                    monitorParams.setDurationReBack(monitorParams.getNativeStartCurTime() - monitorParams.getDynamicStartCurTime());
                } else {
                    monitorParams.setDurationLaunch(monitorParams.getNativeStartCurTime() - monitorParams.getStartExcitingVideoCurTime());
                }
                monitorParams.setDurationViewRender(monitorParams.getNaRenderSuccessCurTime() - monitorParams.getNativeStartCurTime());
                monitorParams.setDurationCacheData(monitorParams.getNativeStartCurTime() - monitorParams.getDataReceivedCurTime());
            }
            long durationNetRequest = monitorParams.getDurationNetRequest();
            long durationLaunch = monitorParams.getDurationLaunch();
            long durationReBack = monitorParams.getDurationReBack();
            long durationTemplateLoad = monitorParams.getDurationTemplateLoad();
            long durationViewRender = monitorParams.getDurationViewRender();
            long durationPlayerRender = monitorParams.getDurationPlayerRender();
            long durationCacheData = monitorParams.getDurationCacheData();
            if (monitorParams.getStartExcitingVideoCurTime() > 0) {
                validDuration = MonitorParams.getValidDuration(monitorParams.getVideoFirstFrameCurTime() - monitorParams.getStartExcitingVideoCurTime());
            } else {
                validDuration = durationLaunch + durationReBack + durationTemplateLoad + durationViewRender + durationPlayerRender;
            }
            long j = validDuration + durationNetRequest;
            monitorParams.setDuration(j);
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
                addResolution(c21477118ucCreateEventParams.LIZ, videoAd);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (durationReBack > 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_reback", i2);
                JSONObject jSONObject2 = c21477118ucCreateEventParams.LIZ;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject2.put("is_lynx", i3);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i);
                c21477118ucCreateEventParams.LIZ.put("enter_from", monitorParams.getTemplateDataEnterFrom());
                c21477118ucCreateEventParams.LIZIZ.put("duration", j);
                c21477118ucCreateEventParams.LIZIZ.put("duration_render", validDuration);
                c21477118ucCreateEventParams.LIZIZ.put("duration_launch", durationLaunch);
                c21477118ucCreateEventParams.LIZIZ.put("duration_net_request", durationNetRequest);
                c21477118ucCreateEventParams.LIZIZ.put("duration_view_render", durationViewRender);
                c21477118ucCreateEventParams.LIZIZ.put("duration_fallback", durationReBack);
                c21477118ucCreateEventParams.LIZIZ.put("duration_player_render", durationPlayerRender);
                c21477118ucCreateEventParams.LIZIZ.put("duration_lynx_template_load", durationTemplateLoad);
                c21477118ucCreateEventParams.LIZIZ.put("duration_cache_data", durationCacheData);
                executeMonitor("bdar_first_frame", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "mofirfra", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorUserIndicator(VideoAd videoAd, String str, String str2) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS17S2100000_44(videoAd, str, str2, 1));
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
            if (videoAd != null && videoAd.getMonitorParams() != null) {
                c21477118ucCreateEventParams.LIZ.put("play_status", videoAd.getMonitorParams().getPlayStatus());
                c21477118ucCreateEventParams.LIZ.put("play_duration_status", videoAd.getMonitorParams().getPlayDurationStatus());
                c21477118ucCreateEventParams.LIZ.put("lynx_status", videoAd.getMonitorParams().getLynxStatus());
                c21477118ucCreateEventParams.LIZ.put("has_show_again_panel", videoAd.getMonitorParams().hasShowAgainPanel);
                c21477118ucCreateEventParams.LIZ.put("has_click_again_panel", videoAd.getMonitorParams().hasClickAgainPanel);
                c21477118ucCreateEventParams.LIZIZ.put("player_first_frame", videoAd.getMonitorParams().getDurationPlayerRender());
                c21477118ucCreateEventParams.LIZIZ.put("first_frame", videoAd.getMonitorParams().getDuration());
                c21477118ucCreateEventParams.LIZIZ.put("stay_duration", videoAd.getMonitorParams().getStayDuration(System.currentTimeMillis()));
                c21477118ucCreateEventParams.LIZIZ.put("play_duration", videoAd.getMonitorParams().getPlayDuration());
            }
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", 1);
            c21477118ucCreateEventParams.LIZ.put("net_status", 3);
            addResolution(c21477118ucCreateEventParams.LIZ, videoAd);
            c21477118ucCreateEventParams.LIZ.put("refer", str2);
            c21477118ucCreateEventParams.LIZJ.put("timestamp", String.valueOf(System.currentTimeMillis()));
            executeMonitor(str, c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "mousind1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorUserIndicator() called with: eventName = [");
            sb.append(str);
            sb.append("] e ");
            sb.append(Log.getStackTraceString(e));
            RewardLogUtils.debug(StringBuilderCache.release(sb));
        }
    }

    public static void monitorLoadingDialog(final ExcitingAdParamsModel excitingAdParamsModel, final String str, final int i, final long j) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18up
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorLoadingDialog(excitingAdParamsModel, str, i, j);
                }
            });
            return;
        }
        if (excitingAdParamsModel != null && !TextUtils.isEmpty(str)) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(excitingAdParamsModel);
                c21477118ucCreateEventParams.LIZ.put("loading_style", i);
                if (j > 0) {
                    c21477118ucCreateEventParams.LIZIZ.put("duration", j);
                }
                executeMonitor(str, c21477118ucCreateEventParams);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moloadi", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("$TAG monitorLoadingDialog() called with: eventName = [");
                sb.append(str);
                sb.append("], e = [");
                sb.append(e);
                sb.append("]");
                RewardLogUtils.debug(StringBuilderCache.release(sb));
            }
        }
    }

    public static void monitorLynxRenderError(final BaseAd baseAd, final int i, final String str, final int i2) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ud
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorLynxRenderError(baseAd, i, str, i2);
                }
            });
            return;
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
                executeMonitor("bdar_lynx_render_error", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "molyrener", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorVideoFirstFrame(final VideoAd videoAd, final int i, final int i2, final boolean z) throws JSONException {
        int i3;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18un
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorVideoFirstFrame(videoAd, i, i2, z);
                }
            });
            return;
        }
        if (videoAd == null) {
            return;
        }
        MonitorParams monitorParams = videoAd.getMonitorParams();
        monitorParams.setDurationPlayerRender(i);
        monitorParams.setVideoFirstFrameCurTime(System.currentTimeMillis());
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
            String videoSourceType = getVideoSourceType(videoAd);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
            JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("is_lynx", i3);
            c21477118ucCreateEventParams.LIZ.put("video_source_type", videoSourceType);
            addResolution(c21477118ucCreateEventParams.LIZ, videoAd);
            c21477118ucCreateEventParams.LIZ.put("enable_sr_type", monitorParams.getEnableSrType());
            if (monitorParams.getAdVideoBmfSrConfig() != null) {
                c21477118ucCreateEventParams.LIZ.put("sr_alg_type", monitorParams.getAdVideoBmfSrConfig().LIZJ());
                c21477118ucCreateEventParams.LIZ.put("sr_scale_type", monitorParams.getAdVideoBmfSrConfig().LJFF());
            }
            if (monitorParams.getVideoABRStrategyConfig() != null) {
                c21477118ucCreateEventParams.LIZ.put("video_abr_strategy_version", monitorParams.getVideoABRStrategyConfig().LIZLLL());
                c21477118ucCreateEventParams.LIZ.put("video_abr_strategy_max_bitrate", monitorParams.getVideoABRStrategyConfig().LIZIZ());
            }
            c21477118ucCreateEventParams.LIZIZ.put("duration", i);
            if (monitorParams.getAdVideoBmfSrConfig() != null) {
                c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_width", monitorParams.getAdVideoBmfSrConfig().LJ());
                c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_height", monitorParams.getAdVideoBmfSrConfig().LIZLLL());
            }
            if (monitorParams.getAdVideoFormatInfo() != null) {
                c21477118ucCreateEventParams.LIZIZ.put("video_bitrate", monitorParams.getAdVideoFormatInfo().LIZIZ);
                c21477118ucCreateEventParams.LIZIZ.put("video_fps", monitorParams.getAdVideoFormatInfo().LJII);
            }
            c21477118ucCreateEventParams.LIZJ.put("vid", videoAd.getVideoId());
            executeMonitor("bdar_video_first_frame", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "movifirfra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void monitorDynamicFallback(final BaseAd baseAd, final boolean z, final int i, final String str, final int i2) throws JSONException {
        int i3;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uk
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorDynamicFallback(baseAd, z, i, str, i2);
                }
            });
            return;
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            MonitorParams monitorParams = baseAd.getMonitorParams();
            if (!z) {
                monitorParams.setStartFallbackCurTime(System.currentTimeMillis());
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - monitorParams.getDynamicStartCurTime();
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("is_success", i3);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
                c21477118ucCreateEventParams.LIZIZ.put("duration", jCurrentTimeMillis);
                executeMonitor("bdar_lynx_fallback", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "modyfal", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorFetchTemplateData(final BaseAd baseAd, final boolean z, final int i, final int i2, final boolean z2) throws JSONException {
        int i3;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ui
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorFetchTemplateData(baseAd, z, i, i2, z2);
                }
            });
            return;
        }
        if (baseAd != null) {
            try {
                if (baseAd.getMonitorParams() != null) {
                    baseAd.getMonitorParams().setTemplateDataEnterFrom(i);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "mofettemd", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorFetchTemplateData() called with: eventName = [bdar_fetch_template_data] e ");
                sb.append(Log.getStackTraceString(e));
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                return;
            }
        }
        C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
        JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
        int i4 = 1;
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        jSONObject.put("is_success", i3);
        c21477118ucCreateEventParams.LIZ.put("enter_from", i);
        c21477118ucCreateEventParams.LIZ.put("cache_from", i2);
        JSONObject jSONObject2 = c21477118ucCreateEventParams.LIZ;
        if (!z2) {
            i4 = 0;
        }
        jSONObject2.put("gecko_ready", i4);
        executeMonitor("bdar_fetch_template_data", c21477118ucCreateEventParams);
    }

    public static void monitorLoadTemplateError(final BaseAd baseAd, final int i, final int i2, final String str, final int i3) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ug
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorLoadTemplateError(baseAd, i, i2, str, i3);
                }
            });
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
            c21477118ucCreateEventParams.LIZ.put("enter_from", mapTempDataSourceToEnterFrom(i));
            c21477118ucCreateEventParams.LIZ.put("error_code", i2);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i3);
            executeMonitor("bdar_load_template_error", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "molotemer", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorLoadTemplateError() called with: eventName = [bdar_load_template_error] e ");
            sb.append(Log.getStackTraceString(e));
            RewardLogUtils.debug(StringBuilderCache.release(sb));
        }
    }

    public static void monitorLogInfo(BaseAd baseAd, int i, String str, Throwable th, int i2) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS0S1202000_44(baseAd, i, str, th, i2, 1));
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
            String stackTraceString = Log.getStackTraceString(th);
            c21477118ucCreateEventParams.LIZ.put("error_code", i);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str);
            c21477118ucCreateEventParams.LIZ.put("stackTrace", stackTraceString);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
            executeMonitor("bdar_log_info", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void monitorLynxJsBridgeError(BaseAd baseAd, int i, String str, Throwable th, int i2) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS0S1202000_44(baseAd, i, str, th, i2, 0));
            return;
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            baseAd.getMonitorParams().setHasMonitorJsbError(true);
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                String stackTraceString = Log.getStackTraceString(th);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZ.put("stackTrace", stackTraceString);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
                executeMonitor("bdar_lynx_jsb_error", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "molyjsbrer", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorReceiveAward(final VideoAd videoAd, final int i, final int i2, final int i3, final JSONObject jSONObject) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uZ
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorReceiveAward(videoAd, i, i2, i3, jSONObject);
                }
            });
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", 1);
            c21477118ucCreateEventParams.LIZ.put("rewarded_times", i3);
            c21477118ucCreateEventParams.LIZIZ.put("watched_time", i);
            c21477118ucCreateEventParams.LIZIZ.put("inspire_time", i2);
            c21477118ucCreateEventParams.LIZJ.put("extraInfo", jSONObject);
            executeMonitor("bdar_receive_award", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "morec1awa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("$TAG monitorReceiveAward() called with: ad = [");
            sb.append(videoAd);
            sb.append("], e = [");
            sb.append(e);
            sb.append("]");
            RewardLogUtils.debug(StringBuilderCache.release(sb));
        }
    }

    public static void monitorAdSend(final BaseAd baseAd, final long j, final int i, final int i2, final String str, final int i3) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18um
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorAdSend(baseAd, j, i, i2, str, i3);
                }
            });
            return;
        }
        if (baseAd == null || baseAd.getAdParamsModel() == null) {
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
            c21477118ucCreateEventParams.LIZ.put("is_success", i);
            c21477118ucCreateEventParams.LIZ.put("error_code", i2);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i3);
            c21477118ucCreateEventParams.LIZ.put("request_id", baseAd.getRequestId());
            c21477118ucCreateEventParams.LIZ.put("duration", j);
            executeMonitor("bdar_ad_send", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moadsen", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("monitor ad send error", e);
        }
    }

    public static void monitorAdWebLoad(final BaseAd baseAd, final boolean z, final int i, final String str, final int i2, final long j) throws JSONException {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uf
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorAdWebLoad(baseAd, z, i, str, i2, j);
                }
            });
            return;
        }
        if (baseAd != null && baseAd.getMonitorParams() != null) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                c21477118ucCreateEventParams.LIZ.put("is_success", z);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZIZ.put("duration", i2);
                c21477118ucCreateEventParams.LIZJ.put("logid", j);
                executeMonitor("bdar_web_load", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moadwelo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorAdRequestError(final BaseRequest baseRequest, final int i, final String str, final JSONObject jSONObject, final int i2, final boolean z) throws JSONException {
        int httpCode;
        String adFrom;
        String creatorId;
        int i3;
        Object requestId;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ua
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorAdRequestError(baseRequest, i, str, jSONObject, i2, z);
                }
            });
            return;
        }
        if (baseRequest == null) {
            return;
        }
        try {
            C21477118uc c21477118ucCreateEventParams = createEventParams();
            BaseRequestModel rewardRequestModel = baseRequest.getRewardRequestModel();
            c21477118ucCreateEventParams.LIZ.put("is_success", 0);
            JSONObject jSONObject2 = c21477118ucCreateEventParams.LIZ;
            if (baseRequest.getResponse() != null) {
                httpCode = baseRequest.getResponse().getHttpCode();
            } else {
                httpCode = 0;
            }
            jSONObject2.put("http_code", httpCode);
            JSONObject jSONObject3 = c21477118ucCreateEventParams.LIZ;
            String strLIZIZ = null;
            if (rewardRequestModel.getAdParamsModel() != null) {
                adFrom = rewardRequestModel.getAdParamsModel().getAdFrom();
            } else {
                adFrom = null;
            }
            jSONObject3.put("ad_from", adFrom);
            JSONObject jSONObject4 = c21477118ucCreateEventParams.LIZ;
            if (rewardRequestModel.getAdParamsModel() != null) {
                creatorId = rewardRequestModel.getAdParamsModel().getCreatorId();
            } else {
                creatorId = null;
            }
            jSONObject4.put("creator_id", creatorId);
            c21477118ucCreateEventParams.LIZ.put("error_code", i);
            c21477118ucCreateEventParams.LIZ.put("error_msg", str);
            c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
            c21477118ucCreateEventParams.LIZ.put("is_lynx", 0);
            JSONObject jSONObject5 = c21477118ucCreateEventParams.LIZ;
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject5.put("is_preload", i3);
            c21477118ucCreateEventParams.LIZ.put("ad_count", 0);
            JSONObject jSONObject6 = c21477118ucCreateEventParams.LIZ;
            if (baseRequest.getResponse() != null) {
                requestId = baseRequest.getResponse().getRequestId();
            } else {
                requestId = 0;
            }
            jSONObject6.put("request_id", requestId);
            if (jSONObject != null) {
                c21477118ucCreateEventParams.LIZ.put("business_code", jSONObject.optInt("business_code"));
            }
            c21477118ucCreateEventParams.LIZIZ.put("ad_times", rewardRequestModel.LIZIZ);
            c21477118ucCreateEventParams.LIZIZ.put("ad_times_without_change", rewardRequestModel.LIZJ);
            c21477118ucCreateEventParams.LIZIZ.put("duration", baseRequest.getRequestDuration());
            c21477118ucCreateEventParams.LIZJ.put("url", baseRequest.getFinalRequestUrl());
            c21477118ucCreateEventParams.LIZJ.put("start_time", baseRequest.getRequestStartTime());
            BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
            if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJIJJ()) {
                JSONObject jSONObject7 = c21477118ucCreateEventParams.LIZJ;
                if (baseRequest.getResponse() != null) {
                    Pattern pattern = C444430HOc.LIZ;
                    strLIZIZ = C444430HOc.LIZIZ(baseRequest.getResponse().getHttpBody());
                }
                jSONObject7.put("ad_info", strLIZIZ);
            }
            executeMonitor("bdar_ad_request", c21477118ucCreateEventParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moadreer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void monitorVideoLoadError(final VideoAd videoAd, final int i, final String str, final int i2, final int i3, final boolean z) throws JSONException {
        int i4;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ue
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorVideoLoadError(videoAd, i, str, i2, i3, z);
                }
            });
            return;
        }
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            MonitorParams monitorParams = videoAd.getMonitorParams();
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
                String videoSourceType = getVideoSourceType(videoAd);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i3);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (z) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                jSONObject.put("is_lynx", i4);
                c21477118ucCreateEventParams.LIZ.put("video_source_type", videoSourceType);
                c21477118ucCreateEventParams.LIZ.put("enable_sr_type", monitorParams.getEnableSrType());
                if (monitorParams.getAdVideoBmfSrConfig() != null) {
                    c21477118ucCreateEventParams.LIZ.put("sr_alg_type", monitorParams.getAdVideoBmfSrConfig().LIZJ());
                    c21477118ucCreateEventParams.LIZ.put("sr_scale_type", monitorParams.getAdVideoBmfSrConfig().LJFF());
                }
                if (monitorParams.getVideoABRStrategyConfig() != null) {
                    c21477118ucCreateEventParams.LIZ.put("video_abr_strategy_version", monitorParams.getVideoABRStrategyConfig().LIZLLL());
                    c21477118ucCreateEventParams.LIZ.put("video_abr_strategy_max_bitrate", monitorParams.getVideoABRStrategyConfig().LIZIZ());
                }
                c21477118ucCreateEventParams.LIZIZ.put("duration", i2);
                if (monitorParams.getAdVideoBmfSrConfig() != null) {
                    c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_width", monitorParams.getAdVideoBmfSrConfig().LJ());
                    c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_height", monitorParams.getAdVideoBmfSrConfig().LIZLLL());
                }
                if (monitorParams.getAdVideoFormatInfo() != null) {
                    c21477118ucCreateEventParams.LIZIZ.put("video_bitrate", monitorParams.getAdVideoFormatInfo().LIZIZ);
                    c21477118ucCreateEventParams.LIZIZ.put("video_fps", monitorParams.getAdVideoFormatInfo().LJII);
                }
                c21477118ucCreateEventParams.LIZJ.put("vid", videoAd.getVideoId());
                executeMonitor("bdar_video_load_error", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moviloer", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorVideoPlayEffective(final VideoAd videoAd, final boolean z, final boolean z2, final int i, final int i2, final boolean z3) throws JSONException {
        int i3;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uj
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorVideoPlayEffective(videoAd, z, z2, i, i2, z3);
                }
            });
            return;
        }
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            MonitorParams monitorParams = videoAd.getMonitorParams();
            int i4 = i * 1000;
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
                int duration = videoAd.getDuration() * 1000;
                int inspireTime = videoAd.getInspireTime() * 1000;
                int i5 = 1;
                if (z) {
                    if (z2) {
                        i3 = 3;
                    } else if (i4 >= inspireTime) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                } else {
                    i3 = 0;
                }
                c21477118ucCreateEventParams.LIZ.put("status", i3);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i2);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (!z3) {
                    i5 = 0;
                }
                jSONObject.put("is_lynx", i5);
                c21477118ucCreateEventParams.LIZ.put("effective_time", inspireTime);
                c21477118ucCreateEventParams.LIZ.put("enable_sr_type", monitorParams.getEnableSrType());
                c21477118ucCreateEventParams.LIZ.put("video_play_used_sr", monitorParams.isVideoPlayUsedSR());
                c21477118ucCreateEventParams.LIZ.put("video_sr_failed_reason_code", monitorParams.getVideoSRFailedReasonCode());
                if (monitorParams.getAdVideoBmfSrConfig() != null) {
                    c21477118ucCreateEventParams.LIZ.put("sr_alg_type", monitorParams.getAdVideoBmfSrConfig().LIZJ());
                    c21477118ucCreateEventParams.LIZ.put("sr_scale_type", monitorParams.getAdVideoBmfSrConfig().LJFF());
                }
                c21477118ucCreateEventParams.LIZIZ.put("duration", i4);
                c21477118ucCreateEventParams.LIZIZ.put("total_duration", duration);
                c21477118ucCreateEventParams.LIZIZ.put("effective_time", inspireTime);
                c21477118ucCreateEventParams.LIZIZ.put("video_source_volume_loudness", monitorParams.getSourceVolumeLoudness());
                c21477118ucCreateEventParams.LIZIZ.put("video_target_volume_loudness", monitorParams.getTargetVolumeLoudness());
                if (duration != 0) {
                    c21477118ucCreateEventParams.LIZIZ.put("play_progress", (i4 * 1.0f) / duration);
                }
                if (monitorParams.getAdVideoBmfSrConfig() != null) {
                    c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_width", monitorParams.getAdVideoBmfSrConfig().LJ());
                    c21477118ucCreateEventParams.LIZIZ.put("sr_max_texture_height", monitorParams.getAdVideoBmfSrConfig().LIZLLL());
                }
                executeMonitor("bdar_video_play_effective", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "movipleff4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void monitorPTYInference(final VideoAd videoAd, final String str, final boolean z, final long j, final String str2, final int i, final String str3) throws JSONException {
        int i2;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18uh
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorPTYInference(videoAd, str, z, j, str2, i, str3);
                }
            });
            return;
        }
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            try {
                C21477118uc c21477118ucCreateEventParams = createEventParams(videoAd);
                c21477118ucCreateEventParams.LIZ.put("name", str);
                c21477118ucCreateEventParams.LIZIZ.put("duration", j);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_success", i2);
                c21477118ucCreateEventParams.LIZ.put("error_code", i);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str3);
                c21477118ucCreateEventParams.LIZ.put("result", str2);
                executeMonitor("bdar_pitaya_inference", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moptyinf9", "java/lang/Exception", ProfileManager.VERSION);
                RewardLogUtils.error(e.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void monitorVideoBuffer(final com.ss.android.excitingvideo.model.VideoAd r5, final int r6, final int r7, final int r8, final int r9, final int r10, final int r11) throws org.json.JSONException {
        /*
            boolean r0 = com.bytedance.android.ad.sdk.utils.ExtensionsKt.isMainThread()
            if (r0 == 0) goto L15
            com.bytedance.android.ad.rewarded.utils.BDARExecutors r0 = com.bytedance.android.ad.rewarded.utils.BDARExecutors.INSTANCE
            java.util.concurrent.Executor r0 = r0.background()
            X.18ul r4 = new X.18ul
            r4.<init>()
            r0.execute(r4)
            return
        L15:
            X.18uc r2 = createEventParams(r5)     // Catch: java.lang.Exception -> L86
            java.lang.String r3 = getVideoSourceType(r5)     // Catch: java.lang.Exception -> L86
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "status"
            r1.put(r0, r6)     // Catch: java.lang.Exception -> L86
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "video_source_type"
            r1.put(r0, r3)     // Catch: java.lang.Exception -> L86
            org.json.JSONObject r0 = r2.LIZ     // Catch: java.lang.Exception -> L86
            addResolution(r0, r5)     // Catch: java.lang.Exception -> L86
            r4 = 2
            if (r5 == 0) goto L47
            org.json.JSONObject r3 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "vid"
            java.lang.String r0 = r5.getVideoId()     // Catch: java.lang.Exception -> L86
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L86
            com.ss.android.excitingvideo.monitor.MonitorParams r0 = r5.getMonitorParams()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L47
            if (r6 != r4) goto L47
            goto L4d
        L47:
            r0 = 1
            if (r6 == r0) goto L64
            if (r6 == r4) goto L5c
            goto L79
        L4d:
            org.json.JSONObject r4 = r2.LIZIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r3 = "duration"
            com.ss.android.excitingvideo.monitor.MonitorParams r0 = r5.getMonitorParams()     // Catch: java.lang.Exception -> L86
            long r0 = r0.getVideoBufferDuration()     // Catch: java.lang.Exception -> L86
            r4.put(r3, r0)     // Catch: java.lang.Exception -> L86
        L5c:
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "buffer_code"
            r1.put(r0, r10)     // Catch: java.lang.Exception -> L86
            goto L79
        L64:
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "buffer_reason"
            r1.put(r0, r7)     // Catch: java.lang.Exception -> L86
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "buffer_after_first_frame"
            r1.put(r0, r8)     // Catch: java.lang.Exception -> L86
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "buffer_action"
            r1.put(r0, r9)     // Catch: java.lang.Exception -> L86
        L79:
            org.json.JSONObject r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "reward_ad_type"
            r1.put(r0, r11)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "bdar_video_buffer_status"
            executeMonitor(r0, r2)     // Catch: java.lang.Exception -> L86
            return
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.exc.mon.exc1"
            java.lang.String r0 = "movibuf"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "monitorVideoBuffer() called with: eventName = [bdar_video_buffer_status] e "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils.monitorVideoBuffer(com.ss.android.excitingvideo.model.VideoAd, int, int, int, int, int, int):void");
    }

    public static void monitorAdRequest(final BaseRequest baseRequest, final int i, final int i2, final String str, final BaseAd baseAd, final int i3, final int i4, final boolean z) throws JSONException {
        String adFrom;
        String creatorId;
        String creatorScene;
        int httpCode;
        int i5;
        int i6;
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.18ub
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ExcitingSdkMonitorUtils.monitorAdRequest(baseRequest, i, i2, str, baseAd, i3, i4, z);
                }
            });
            return;
        }
        if (baseRequest != null && baseAd != null) {
            try {
                MonitorParams monitorParams = baseAd.getMonitorParams();
                BaseRequestModel rewardRequestModel = baseRequest.getRewardRequestModel();
                String strLIZIZ = null;
                if (rewardRequestModel.getAdParamsModel() != null) {
                    adFrom = rewardRequestModel.getAdParamsModel().getAdFrom();
                } else {
                    adFrom = null;
                }
                monitorParams.setAdFrom(adFrom);
                if (rewardRequestModel.getAdParamsModel() != null) {
                    creatorId = rewardRequestModel.getAdParamsModel().getCreatorId();
                } else {
                    creatorId = null;
                }
                monitorParams.setCreatorId(creatorId);
                monitorParams.setDurationNetRequest(baseRequest.getRequestDuration());
                monitorParams.setAdCount(i3);
                monitorParams.setIsPreload(z);
                if (rewardRequestModel.getAdParamsModel() != null) {
                    creatorScene = rewardRequestModel.getAdParamsModel().getCreatorScene();
                } else {
                    creatorScene = null;
                }
                monitorParams.setCreatorScene(creatorScene);
                monitorParams.setAdTimes(rewardRequestModel.LIZIZ);
                monitorParams.setAdTimesWithoutChange(rewardRequestModel.LIZJ);
                baseAd.setMonitorParams(monitorParams);
                C21477118uc c21477118ucCreateEventParams = createEventParams(baseAd);
                c21477118ucCreateEventParams.LIZ.put("is_success", i);
                JSONObject jSONObject = c21477118ucCreateEventParams.LIZ;
                boolean z2 = false;
                if (baseRequest.getResponse() != null) {
                    httpCode = baseRequest.getResponse().getHttpCode();
                } else {
                    httpCode = 0;
                }
                jSONObject.put("http_code", httpCode);
                c21477118ucCreateEventParams.LIZ.put("error_code", i2);
                c21477118ucCreateEventParams.LIZ.put("error_msg", str);
                c21477118ucCreateEventParams.LIZ.put("reward_ad_type", i4);
                JSONObject jSONObject2 = c21477118ucCreateEventParams.LIZ;
                if (baseAd.isDynamicAd()) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                jSONObject2.put("is_lynx", i5);
                c21477118ucCreateEventParams.LIZ.put("ad_count", i3);
                c21477118ucCreateEventParams.LIZ.put("ad_channel", baseAd.getAdChannel());
                JSONObject jSONObject3 = c21477118ucCreateEventParams.LIZ;
                if (baseRequest instanceof C21452118qa) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                jSONObject3.put("is_draw", i6);
                c21477118ucCreateEventParams.LIZIZ.put("duration", baseRequest.getRequestDuration());
                c21477118ucCreateEventParams.LIZJ.put("url", baseRequest.getFinalRequestUrl());
                c21477118ucCreateEventParams.LIZJ.put("start_time", baseRequest.getRequestStartTime());
                BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
                if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJIJJ()) {
                    z2 = true;
                }
                if (!"union".equals(baseAd.getAdChannel()) && z2) {
                    JSONObject jSONObject4 = c21477118ucCreateEventParams.LIZJ;
                    if (baseRequest.getResponse() != null) {
                        Pattern pattern = C444430HOc.LIZ;
                        strLIZIZ = C444430HOc.LIZIZ(baseRequest.getResponse().getHttpBody());
                    }
                    jSONObject4.put("ad_info", strLIZIZ);
                }
                executeMonitor("bdar_ad_request", c21477118ucCreateEventParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.exc1", "moadre", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
