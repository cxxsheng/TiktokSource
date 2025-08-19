package com.tt.miniapp.trust;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpDynamicContainerSettingsHelper {
    public static BdpDynamicAutoReleaseConfig autoReleaseConfig;
    public static JSONObject bdpDynamicContainerConfig;
    public static String closeOpt;
    public static String delayLCP;
    public static String enable;
    public static String enableAppendMpId;
    public static ArrayList<String> enableEvents;
    public static ArrayList<String> enableJsbs;
    public static String frontGetStrategosResponse;
    public static Set<BdpDynamicPreloadModel> preloadConfigs;
    public static String preloadInMainProcess;
    public static String strategosResponseDelay2LCP;
    public static Set<GetStrategosResponseForceRequestModel> strategosResponseForceRequest;
    public static String useV2;
    public static final BdpDynamicContainerSettingsHelper INSTANCE = new BdpDynamicContainerSettingsHelper();
    public static String EVENT_MP_DYNAMIC_CONTAINER_ERROR = "mp_dynamic_container_error";
    public static final Lazy ctx$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(819));
    public static final Lazy enableLynxInitAgain$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(138));
    public static final Lazy enableLynxMonitorInitAgain$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(139));

    public final String getEVENT_MP_DYNAMIC_CONTAINER_ERROR() {
        return EVENT_MP_DYNAMIC_CONTAINER_ERROR;
    }

    private final Application getCtx() {
        return (Application) ctx$delegate.getValue();
    }

    public final BdpDynamicAutoReleaseConfig getAutoReleaseConfigs() {
        BdpDynamicAutoReleaseConfig bdpDynamicAutoReleaseConfig = autoReleaseConfig;
        if (bdpDynamicAutoReleaseConfig == null) {
            return initAutoReleaseConfigs();
        }
        return bdpDynamicAutoReleaseConfig;
    }

    public final JSONObject getBdpDynamicContainerConfig() {
        JSONObject jSONObject = bdpDynamicContainerConfig;
        if (jSONObject == null) {
            return initBdpDynamicContainerConfig();
        }
        return jSONObject;
    }

    public final ArrayList<String> getEnableEvents() {
        ArrayList<String> arrayList = enableEvents;
        if (arrayList == null) {
            return initEnableEvents();
        }
        return arrayList;
    }

    public final ArrayList<String> getEnableJsbs() {
        ArrayList<String> arrayList = enableJsbs;
        if (arrayList == null) {
            return initEnableJsbs();
        }
        return arrayList;
    }

    public final int getEnableLynxInitAgain() {
        return ((Number) enableLynxInitAgain$delegate.getValue()).intValue();
    }

    public final int getEnableLynxMonitorInitAgain() {
        return ((Number) enableLynxMonitorInitAgain$delegate.getValue()).intValue();
    }

    public final Set<BdpDynamicPreloadModel> getPreloadConfigs() {
        Set<BdpDynamicPreloadModel> set = preloadConfigs;
        if (set == null) {
            return initPreloadConfigs();
        }
        return set;
    }

    public final Set<GetStrategosResponseForceRequestModel> getStrategosResponseForceRequest() {
        Set<GetStrategosResponseForceRequestModel> set = strategosResponseForceRequest;
        if (set == null) {
            return initGetStrategosResponseForceRequest();
        }
        return set;
    }

    private final JSONObject initBdpDynamicContainerConfig() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(getCtx(), Settings.BDP_DYNAMIC_CONTAINER_CONFIG);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(ctx, Setti…DYNAMIC_CONTAINER_CONFIG)");
        bdpDynamicContainerConfig = jSONObject;
        return jSONObject;
    }

    private final String initCloseOpt() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("closeOpt", true)) {
            str = "true";
        } else {
            str = "false";
        }
        closeOpt = str;
        return str;
    }

    private final String initDelayLCP() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("delay2LCP", true)) {
            str = "true";
        } else {
            str = "false";
        }
        delayLCP = str;
        return str;
    }

    private final String initEnable() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("enable", true)) {
            str = "true";
        } else {
            str = "false";
        }
        enable = str;
        return str;
    }

    private final String initEnableAppendMpId() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("enableAppendMpId", true)) {
            str = "true";
        } else {
            str = "false";
        }
        enableAppendMpId = str;
        return str;
    }

    private final String initFrontStrategosResponse() {
        String str;
        if (getBdpDynamicContainerConfig().optInt("front_get_strategos_response") == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        frontGetStrategosResponse = str;
        return str;
    }

    private final String initPreloadInMainProcess() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("preload_in_main_process", true)) {
            str = "true";
        } else {
            str = "false";
        }
        preloadInMainProcess = str;
        return str;
    }

    private final String initStrategosResponseDelay2LCP() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("getStrategosResponseDelay2LCP", true)) {
            str = "true";
        } else {
            str = "false";
        }
        strategosResponseDelay2LCP = str;
        return str;
    }

    private final String initUseV2() {
        String str;
        if (getBdpDynamicContainerConfig().optBoolean("use_v2", true)) {
            str = "true";
        } else {
            str = "false";
        }
        useV2 = str;
        return str;
    }

    public final boolean enableFrontStrategosResponse() {
        String str = frontGetStrategosResponse;
        if (str == null) {
            return Intrinsics.areEqual(initFrontStrategosResponse(), ProfileManager.VERSION);
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public final boolean getCloseOpt() {
        String str = closeOpt;
        if (str == null) {
            return Intrinsics.areEqual(initCloseOpt(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getDelayLCP() {
        String str = delayLCP;
        if (str == null) {
            return Intrinsics.areEqual(initDelayLCP(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getEnable() {
        String str = enable;
        if (str == null) {
            return Intrinsics.areEqual(initEnable(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getEnableAppendMpId() {
        String str = enableAppendMpId;
        if (str == null) {
            return Intrinsics.areEqual(initEnableAppendMpId(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getPreloadInMainProcess() {
        String str = preloadInMainProcess;
        if (str == null) {
            return Intrinsics.areEqual(initPreloadInMainProcess(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getStrategosResponseDelay2LCP() {
        String str = strategosResponseDelay2LCP;
        if (str == null) {
            return Intrinsics.areEqual(initStrategosResponseDelay2LCP(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    public final boolean getUseV2() {
        String str = useV2;
        if (str == null) {
            return Intrinsics.areEqual(initUseV2(), "true");
        }
        return Intrinsics.areEqual(str, "true");
    }

    private final BdpDynamicAutoReleaseConfig initAutoReleaseConfigs() {
        try {
            BdpDynamicAutoReleaseConfig bdpDynamicAutoReleaseConfig = (BdpDynamicAutoReleaseConfig) GsonUtil.INSTANCE.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getBdpDynamicContainerConfig().optJSONObject("auto_release_config")), (Type) BdpDynamicAutoReleaseConfig.class);
            if (bdpDynamicAutoReleaseConfig != null) {
                return bdpDynamicAutoReleaseConfig;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp16", "inautrelcon21", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new BdpDynamicAutoReleaseConfig();
    }

    private final ArrayList<String> initEnableJsbs() {
        enableJsbs = new ArrayList<>();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpDynamicContainerConfig().optJSONArray("enable_jsbs");
            if (jSONArrayOptJSONArray != null) {
                ArrayList<String> arrayList = enableJsbs;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enableJsbs");
                    arrayList = null;
                }
                arrayList.addAll((Collection) gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<List<? extends String>>() { // from class: com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper$initEnableJsbs$1$1
                }.getType()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp16", "inenajsb1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEnableJsbs:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpDynamicContainerSettingsHelper", StringBuilderCache.release(sb));
        }
        ArrayList<String> arrayList2 = enableJsbs;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableJsbs");
            return null;
        }
        return arrayList2;
    }

    private final Set<GetStrategosResponseForceRequestModel> initGetStrategosResponseForceRequest() {
        HashSet hashSet = new HashSet();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpDynamicContainerConfig().optJSONArray("get_strategos_response_force_request");
            if (jSONArrayOptJSONArray != null) {
                hashSet.addAll((Collection) gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<Set<? extends GetStrategosResponseForceRequestModel>>() { // from class: com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper$initGetStrategosResponseForceRequest$1$1
                }.getType()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp16", "ingstr24res1for2re", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadConfigs:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigHelper", StringBuilderCache.release(sb));
        }
        strategosResponseForceRequest = hashSet;
        return hashSet;
    }

    private final Set<BdpDynamicPreloadModel> initPreloadConfigs() {
        HashSet hashSet = new HashSet();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpDynamicContainerConfig().optJSONArray("preloadConfigs");
            if (jSONArrayOptJSONArray != null) {
                hashSet.addAll((Collection) gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<Set<? extends BdpDynamicPreloadModel>>() { // from class: com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper$initPreloadConfigs$1$1
                }.getType()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp16", "inprecon21", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadConfigs:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigHelper", StringBuilderCache.release(sb));
        }
        preloadConfigs = hashSet;
        return hashSet;
    }

    private final ArrayList<String> initEnableEvents() {
        enableEvents = new ArrayList<>();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpDynamicContainerConfig().optJSONArray("enable_events");
            if (jSONArrayOptJSONArray != null) {
                ArrayList<String> arrayList = enableEvents;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enableEvents");
                    arrayList = null;
                }
                arrayList.addAll((Collection) gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<List<? extends String>>() { // from class: com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper$initEnableEvents$1$1
                }.getType()));
            } else {
                ArrayList<String> arrayList2 = enableEvents;
                if (arrayList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enableEvents");
                    arrayList2 = null;
                }
                arrayList2.add("ma_on_page_resize");
                ArrayList<String> arrayList3 = enableEvents;
                if (arrayList3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enableEvents");
                    arrayList3 = null;
                }
                arrayList3.add("ma_containers_info_change");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp16", "inenaeve1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEnableEvents:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpDynamicContainerSettingsHelper", StringBuilderCache.release(sb));
        }
        ArrayList<String> arrayList4 = enableEvents;
        if (arrayList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableEvents");
            return null;
        }
        return arrayList4;
    }

    public final void setEVENT_MP_DYNAMIC_CONTAINER_ERROR(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        EVENT_MP_DYNAMIC_CONTAINER_ERROR = str;
    }

    public final void setBdpDynamicContainerConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (bdpDynamicContainerConfig != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config);
            JSONObject jSONObject = bdpDynamicContainerConfig;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdpDynamicContainerConfig");
                jSONObject = null;
            }
            if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                bdpDynamicContainerConfig = config;
                initBdpDynamicContainerConfig();
                initEnable();
                initEnableJsbs();
                initEnableEvents();
                initEnableAppendMpId();
                initDelayLCP();
                initAutoReleaseConfigs();
                initUseV2();
                BdpLogger.i("BdpDynamicContainerSettingsHelper", "setBdpDynamicContainerConfig", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config));
            }
        }
    }

    public final void mpDynamicContainerError(BdpAppContext bdpAppContext, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Event.Builder builder = Event.builder(EVENT_MP_DYNAMIC_CONTAINER_ERROR, bdpAppContext, null, null);
        builder.kv("msg", msg);
        builder.flush();
    }
}
