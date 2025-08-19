package com.bytedance.ott.sourceui.api.log;

import android.app.Application;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.utils.context.SettingContext;
import com.bytedance.ott.cast.utils.net.CastNetUtils;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUIProcessUtils;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSourceUIApiAppLogEvent {
    public static int castNum;
    public static String castStage;
    public static CastSourceUIConfig config;
    public static int enterCastSessionCount;
    public static long enterCastTimestamp;
    public static int fetchUrlNum;
    public static boolean hasEnterCast;
    public static String lastScreenCastType;
    public static String screencastSessionId;
    public static int searchEntryNum;
    public static JSONObject sourceFeatureConfig;
    public static Boolean xsgOnly;
    public static final CastSourceUIApiAppLogEvent INSTANCE = new CastSourceUIApiAppLogEvent();
    public static int connectStatus = -1;
    public static String resolution = "";
    public static String screencastType = "main";

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LiveScreenMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LiveScreenMode.PORTRAIT_SCREEN.ordinal()] = 1;
            iArr[LiveScreenMode.LANDSCAPE_SCREEN.ordinal()] = 2;
            iArr[LiveScreenMode.FULL_SCREEN.ordinal()] = 3;
        }
    }

    public final int getCastNum() {
        return castNum;
    }

    public final String getCastStage() {
        return castStage;
    }

    public final CastSourceUIConfig getConfig() {
        return config;
    }

    public final int getConnectStatus() {
        return connectStatus;
    }

    public final int getEnterCastSessionCount() {
        return enterCastSessionCount;
    }

    public final long getEnterCastTimestamp() {
        return enterCastTimestamp;
    }

    public final int getFetchUrlNum() {
        return fetchUrlNum;
    }

    public final boolean getHasEnterCast() {
        return hasEnterCast;
    }

    public final String getLastScreenCastType() {
        return lastScreenCastType;
    }

    public final String getResolution() {
        return resolution;
    }

    public final String getScreencastSessionId() {
        return screencastSessionId;
    }

    public final String getScreencastType() {
        return screencastType;
    }

    public final int getSearchEntryNum() {
        return searchEntryNum;
    }

    public final Boolean getXsgOnly() {
        return xsgOnly;
    }

    public final void clickResizeTipView() throws JSONException {
        onEventV3("castsdk_mobile_topspeedcast_tip_click", new JSONObject(), true);
    }

    public final void sendPluginDownloadStart() throws JSONException {
        onEventV3("castsdk_mobile_plugin_download_start", new JSONObject(), true);
    }

    public final void sendPluginLoadStart() throws JSONException {
        onEventV3("castsdk_mobile_plugin_load_start", new JSONObject(), true);
    }

    public final void showResizePopupWindow() throws JSONException {
        onEventV3("castsdk_mobile_topspeedcast_popover_show", new JSONObject(), true);
    }

    public final void showResizeTipView() throws JSONException {
        onEventV3("castsdk_mobile_topspeedcast_tip_show", new JSONObject(), true);
    }

    public final void exit() {
        hasEnterCast = false;
        if (!getCastFeatureSettings().optBoolean("cast_pre_search_enable", false)) {
            CastSourceUIManager.INSTANCE.stopSearchDevice();
        }
    }

    public final JSONObject getCastFeatureSettings() {
        CastSourceUIConfig castSourceUIConfig;
        ICastSourceUIGlobalDepend depend;
        String castSettings;
        if (sourceFeatureConfig == null && (castSourceUIConfig = config) != null && (depend = castSourceUIConfig.getDepend()) != null && (castSettings = depend.getCastSettings()) != null) {
            try {
                sourceFeatureConfig = new JSONObject(castSettings).optJSONObject("source_feature_config");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.log.CastSourceUIApiAppLogEvent", "gcasfeaset1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        JSONObject jSONObject = sourceFeatureConfig;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final String createScreencastSessionId() {
        String strRelease;
        ICastSourceUIGlobalDepend depend;
        String deviceId;
        Object obj;
        String str;
        Map<Integer, Object> options;
        ICastSourceUIGlobalDepend depend2;
        String deviceId2;
        String str2 = "empty";
        if (hasEnterCast) {
            strRelease = screencastSessionId;
            if (strRelease == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("did[");
                CastSourceUIConfig castSourceUIConfig = config;
                if (castSourceUIConfig != null && (depend2 = castSourceUIConfig.getDepend()) != null && (deviceId2 = depend2.getDeviceId()) != null) {
                    str2 = deviceId2;
                }
                sb.append(str2);
                sb.append("]t[");
                sb.append(System.currentTimeMillis());
                sb.append(']');
                strRelease = StringBuilderCache.release(sb);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("did[");
            CastSourceUIConfig castSourceUIConfig2 = config;
            if (castSourceUIConfig2 != null && (depend = castSourceUIConfig2.getDepend()) != null && (deviceId = depend.getDeviceId()) != null) {
                str2 = deviceId;
            }
            sb2.append(str2);
            sb2.append("]t[");
            sb2.append(System.currentTimeMillis());
            sb2.append(']');
            strRelease = StringBuilderCache.release(sb2);
        }
        screencastSessionId = strRelease;
        lastScreenCastType = null;
        ICastSourceUIDepend castingDepend = CastSourceUIManager.INSTANCE.getCastingDepend();
        if (castingDepend != null && (options = castingDepend.getOptions()) != null) {
            obj = options.get(100006);
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            str = "switch_video";
        } else {
            str = "main";
        }
        screencastType = str;
        enterCastTimestamp = SystemClock.uptimeMillis();
        searchEntryNum = 0;
        fetchUrlNum = 0;
        castStage = null;
        castNum = 0;
        hasEnterCast = true;
        return strRelease;
    }

    public final void setCastNum(int i) {
        castNum = i;
    }

    public final void setCastStage(String str) {
        castStage = str;
    }

    public final void setConfig(CastSourceUIConfig castSourceUIConfig) {
        config = castSourceUIConfig;
    }

    public final void setConnectStatus(int i) {
        connectStatus = i;
    }

    public final void setEnterCastSessionCount(int i) {
        enterCastSessionCount = i;
    }

    public final void setFetchUrlNum(int i) {
        fetchUrlNum = i;
    }

    public final void setResolution(String str) {
        resolution = str;
    }

    public final void setSearchEntryNum(int i) {
        searchEntryNum = i;
    }

    public final void setXsgOnly(Boolean bool) {
        xsgOnly = bool;
    }

    public final void logScreenCastEnter(Function1<? super JSONObject, Unit> function1) throws JSONException {
        createScreencastSessionId();
        JSONObject jSONObject = new JSONObject();
        int i = enterCastSessionCount + 1;
        enterCastSessionCount = i;
        jSONObject.put("enter_cast_session_count", i);
        function1.invoke(jSONObject);
        onEventV3("castsdk_mobile_screen_cast_enter", jSONObject, true);
    }

    public final String switchScreencastType(String str) {
        if (lastScreenCastType == null) {
            lastScreenCastType = screencastType;
        }
        if (!Intrinsics.areEqual(screencastType, str)) {
            lastScreenCastType = screencastType;
            screencastType = str;
        }
        return screencastType;
    }

    public final void init(CastSourceUIConfig castSourceUIConfig) {
        String pluginVersion;
        config = castSourceUIConfig;
        CastSourceUIProcessUtils castSourceUIProcessUtils = CastSourceUIProcessUtils.INSTANCE;
        if (!castSourceUIProcessUtils.getHasInit()) {
            castSourceUIProcessUtils.init(castSourceUIConfig.getApplication());
        }
        HashMap<String, String> map = new HashMap<>();
        ICastSourceUIPluginDepend pluginDepend = castSourceUIConfig.getPluginDepend();
        if (pluginDepend == null || (pluginVersion = pluginDepend.getPluginVersion()) == null) {
            pluginVersion = "";
        }
        map.put("ott_cast_plugin_version", pluginVersion);
        castSourceUIConfig.getDepend().addNpthTags(map);
    }

    public final void safeRun(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.log.CastSourceUIApiAppLogEvent", "safru", "java/lang/Throwable", ProfileManager.VERSION);
            CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
            String name = function0.getClass().getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "block.javaClass.name");
            castSourceUILog.e(name, th.toString());
        }
    }

    private final void putDependParams(ICastSourceUIDepend iCastSourceUIDepend, JSONObject jSONObject) throws JSONException {
        int sceneId;
        String videoId;
        String albumId;
        if (iCastSourceUIDepend != null) {
            sceneId = iCastSourceUIDepend.getSceneId();
        } else {
            sceneId = 0;
        }
        jSONObject.put("scene_id", sceneId);
        String str = "";
        if (iCastSourceUIDepend == null || (videoId = iCastSourceUIDepend.getVideoId()) == null) {
            videoId = "";
        }
        jSONObject.put("video_id", videoId);
        if (iCastSourceUIDepend != null && (albumId = iCastSourceUIDepend.getAlbumId()) != null) {
            str = albumId;
        }
        jSONObject.put("album_id", str);
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.appendLogExtra(jSONObject);
        }
    }

    public final void sendPluginPageShow(ICastSourceUIDepend iCastSourceUIDepend, boolean z) throws JSONException {
        String str;
        if (!hasEnterCast) {
            createScreencastSessionId();
        }
        JSONObject jSONObject = new JSONObject();
        putDependParams(iCastSourceUIDepend, jSONObject);
        if (z) {
            str = "half";
        } else {
            str = "full";
        }
        jSONObject.put("page_type", str);
        onEventV3("castsdk_mobile_plugin_load_show", jSONObject, true);
    }

    private final void addCommonParams(JSONObject jSONObject, boolean z) throws JSONException {
        Integer numValueOf;
        String appName;
        String deviceId;
        Object obj;
        Application application;
        String pluginVersion;
        LiveScreenMode liveScreenMode;
        String str;
        HashMap<String, Object> extras;
        Object obj2;
        ICastSourceUIPluginDepend pluginDepend;
        Application application2;
        ICastSourceUIGlobalDepend depend;
        ICastSourceUIGlobalDepend depend2;
        ICastSourceUIGlobalDepend depend3;
        jSONObject.put("cast_type", "__ott_cast__");
        jSONObject.put("screencast_sdk", "ott_cast");
        CastSourceUIConfig castSourceUIConfig = config;
        Application application3 = null;
        if (castSourceUIConfig != null && (depend3 = castSourceUIConfig.getDepend()) != null) {
            numValueOf = Integer.valueOf(depend3.getAppId());
        } else {
            numValueOf = null;
        }
        jSONObject.put(Constants.APP_ID, numValueOf);
        CastSourceUIConfig castSourceUIConfig2 = config;
        if (castSourceUIConfig2 != null && (depend2 = castSourceUIConfig2.getDepend()) != null) {
            appName = depend2.getAppName();
        } else {
            appName = null;
        }
        jSONObject.put("app_name", appName);
        CastSourceUIConfig castSourceUIConfig3 = config;
        if (castSourceUIConfig3 != null && (depend = castSourceUIConfig3.getDepend()) != null) {
            deviceId = depend.getDeviceId();
        } else {
            deviceId = null;
        }
        jSONObject.put("did", deviceId);
        jSONObject.put("main_process", CastSourceUIProcessUtils.INSTANCE.isMainProcess());
        if (z) {
            if (!jSONObject.has("screencast_session_id")) {
                jSONObject.put("screencast_session_id", screencastSessionId);
            }
            jSONObject.put("screencast_type", screencastType);
        }
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        boolean zIsCasting = castSourceUIManager.isCasting();
        String str2 = ProfileManager.VERSION;
        if (!zIsCasting) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_screencast", obj);
        CastNetUtils castNetUtils = CastNetUtils.INSTANCE;
        CastSourceUIConfig castSourceUIConfig4 = config;
        if (castSourceUIConfig4 != null) {
            application = castSourceUIConfig4.getApplication();
        } else {
            application = null;
        }
        jSONObject.put("network_type", castNetUtils.getNetworkEventType(application));
        if (SettingContext.INSTANCE.enableCastJudgeHotspot()) {
            CastSourceUIConfig castSourceUIConfig5 = config;
            if (castSourceUIConfig5 != null) {
                application2 = castSourceUIConfig5.getApplication();
            } else {
                application2 = null;
            }
            if (!castNetUtils.isWifiAp(application2)) {
                str2 = "0";
            }
            jSONObject.put("net_hotspot_status", str2);
        }
        jSONObject.put("sdk_version_code", 1100);
        jSONObject.put("aar_version", "6.4.2.13-douyin");
        jSONObject.put("aar_version_code", 604021390);
        jSONObject.put("byte_cast_version", "6.72.0.17");
        CastSourceUIConfig castSourceUIConfig6 = config;
        Object obj3 = "";
        if (castSourceUIConfig6 == null || (pluginDepend = castSourceUIConfig6.getPluginDepend()) == null || (pluginVersion = pluginDepend.getPluginVersion()) == null) {
            pluginVersion = "";
        }
        jSONObject.put("plugin_version", pluginVersion);
        String str3 = resolution;
        Locale locale = Locale.ROOT;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
        if (str3 != null) {
            String upperCase = str3.toUpperCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            jSONObject.put("mobile_clarity", upperCase);
            jSONObject.put("lelink_version", "6.72.0.17");
            jSONObject.put("use_cast_proxy", castSourceUIManager.isQuickCastOpen() ? 1 : 0);
            PlayInfo castingPlayInfo = castSourceUIManager.getCastingPlayInfo();
            if (castingPlayInfo != null && (extras = castingPlayInfo.getExtras()) != null && (obj2 = extras.get("url_codec")) != null) {
                obj3 = obj2;
            }
            jSONObject.put("coder_set", obj3);
            CastSourceUIConfig castSourceUIConfig7 = config;
            if (castSourceUIConfig7 != null && castSourceUIConfig7.getApplication() != null) {
                CastSourceUIConfig castSourceUIConfig8 = config;
                if (castSourceUIConfig8 != null) {
                    application3 = castSourceUIConfig8.getApplication();
                }
                jSONObject.put("access", castNetUtils.getNetworkEventType(application3));
            }
            ICastSourceUIDepend castingDepend = castSourceUIManager.getCastingDepend();
            if (castingDepend != null && (liveScreenMode = castingDepend.getLiveScreenMode()) != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[liveScreenMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            str = "全屏流";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "横屏";
                    }
                } else {
                    str = "竖屏";
                }
                jSONObject.put("cast_screen_type", str);
            }
            HashSet hashSet = new HashSet();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "params.keys()");
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
            String str4 = castStage;
            if (str4 != null) {
                jSONObject.put("cast_stage", str4);
            }
            safeRun(new ALambdaS879S0100000_48(jSONObject, 26));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public final void logScreenCastClick(Integer num, String str, String str2) throws JSONException {
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("scene_id", iIntValue);
        jSONObject.put("video_id", str);
        jSONObject.put("position_name", str2);
        onEventV3("castsdk_mobile_screen_cast_click", jSONObject, true);
    }

    public final void logScreenCastShow(Integer num, String str, String str2) throws JSONException {
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("scene_id", iIntValue);
        jSONObject.put("video_id", str);
        jSONObject.put("position_name", str2);
        onEventV3("castsdk_mobile_screen_cast_show", jSONObject, true);
    }

    public final void onEventV3(String str, JSONObject jSONObject, boolean z) throws JSONException {
        ICastSourceUIGlobalDepend depend;
        addCommonParams(jSONObject, z);
        CastSourceUIConfig castSourceUIConfig = config;
        if (castSourceUIConfig != null && (depend = castSourceUIConfig.getDepend()) != null) {
            depend.onEventV3(str, jSONObject);
        }
        CastSourceUIConfig castSourceUIConfig2 = config;
        if (castSourceUIConfig2 != null && castSourceUIConfig2.getDebugMode()) {
            CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName=");
            sb.append(str);
            sb.append(", params=");
            sb.append(jSONObject);
            castSourceUILog.d("CastSourceUIApiAppLogEvent", StringBuilderCache.release(sb));
        }
    }

    public final void sendPluginDownloadResult(long j, boolean z, int i, String str) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        jSONObject.put("result", str2);
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        onEventV3("castsdk_mobile_plugin_download_result", jSONObject, true);
    }

    public final void sendPluginLoadResult(long j, boolean z, int i, String str) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        jSONObject.put("result", str2);
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        onEventV3("castsdk_mobile_plugin_load_result_v2", jSONObject, true);
    }

    public final void sendPluginPageClose(ICastSourceUIDepend iCastSourceUIDepend, int i, int i2, int i3, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        putDependParams(iCastSourceUIDepend, jSONObject);
        jSONObject.put("has_sdk_init", i);
        jSONObject.put("plugin_loaded", i2);
        jSONObject.put("stay_duration", j);
        jSONObject.put("view_height", i3);
        onEventV3("castsdk_mobile_plugin_load_close", jSONObject, true);
    }

    public final void sendPluginLoadResult(ICastSourceUIDepend iCastSourceUIDepend, long j, boolean z, int i, String str, String str2) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        putDependParams(iCastSourceUIDepend, jSONObject);
        jSONObject.put("duration", j);
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        jSONObject.put("result", str3);
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        jSONObject.put("load_from", str2);
        onEventV3("castsdk_mobile_plugin_load_result", jSONObject, true);
    }
}
