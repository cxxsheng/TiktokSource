package com.tt.miniapp.jsworker;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WorkerPrefetchSetting {
    public static HashSet<String> imageDisableAppIds;
    public static Boolean imageEnable;
    public static Boolean isWorkerEnable;
    public static Boolean notCreateAtStartup;
    public static Boolean preloadWorkerEnable;
    public static HashSet<String> requestDisableAppIds;
    public static Boolean requestEnable;
    public static final WorkerPrefetchSetting INSTANCE = new WorkerPrefetchSetting();
    public static final Lazy settings$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$settings$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$settings$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            String string = Settings.BDP_WORKER_PREFETCH.toString();
            Intrinsics.checkNotNullExpressionValue(string, "BDP_WORKER_PREFETCH.toString()");
            return MiniAppSettingsHelper.getSettings(string);
        }
    });
    public static final Lazy libra$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$libra$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$libra$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_WORKER_PREFETCH.toString());
            if (settingJson != null && settingJson.has("workerEnable")) {
                return settingJson;
            }
            if (DebugUtil.DEBUG && BdpLocalAB.WorkerEnable.getValue()) {
                return new JSONObject().put("workerEnable", true).put("requestEnable", true).put("imageEnable", true).put("preloadWorkerEnable", false).put("notCreateAtStartup", true).put("imageCacheSizeKb", 22528);
            }
            return null;
        }
    });
    public static final Lazy lcpImageLibra$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$lcpImageLibra$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$lcpImageLibra$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_lcp_image_config");
            if (settingJson != null && settingJson.has("enable")) {
                return settingJson;
            }
            if (DebugUtil.DEBUG && BdpLocalAB.BdpLcpImageEnable.getValue()) {
                return new JSONObject().put("enable", true).put("startup_threshold_ratio", Float.valueOf(0.0f)).put("preload_threshold_ratio", Float.valueOf(0.5f)).put("meta_upgrade_limit_s", 1382400);
            }
            return null;
        }
    });
    public static final Lazy lcpImageEnable$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$lcpImageEnable$2) new Function0<Boolean>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$lcpImageEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject lcpImageLibra = WorkerPrefetchSetting.getLcpImageLibra();
            boolean zOptBoolean = true;
            if (lcpImageLibra != null) {
                zOptBoolean = lcpImageLibra.optBoolean("enable", true);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy lcpImageStartUpThresholdRatio$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$lcpImageStartUpThresholdRatio$2) new Function0<Double>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$lcpImageStartUpThresholdRatio$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Double invoke() {
            JSONObject lcpImageLibra = WorkerPrefetchSetting.getLcpImageLibra();
            double dOptDouble = 0.1d;
            if (lcpImageLibra != null) {
                dOptDouble = lcpImageLibra.optDouble("startup_threshold_ratio", 0.1d);
            }
            return Double.valueOf(dOptDouble);
        }
    });
    public static final Lazy lcpImagePreloadThresholdRatio$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$lcpImagePreloadThresholdRatio$2) new Function0<Double>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$lcpImagePreloadThresholdRatio$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Double invoke() {
            JSONObject lcpImageLibra = WorkerPrefetchSetting.getLcpImageLibra();
            double dOptDouble = 1.0d;
            if (lcpImageLibra != null) {
                dOptDouble = lcpImageLibra.optDouble("preload_threshold_ratio", 1.0d);
            }
            return Double.valueOf(dOptDouble);
        }
    });
    public static final Lazy focusImgCacheMaxStaleSeconds$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$focusImgCacheMaxStaleSeconds$2) new Function0<Integer>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$focusImgCacheMaxStaleSeconds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iOptInt;
            JSONObject lcpImageLibra = WorkerPrefetchSetting.getLcpImageLibra();
            if (lcpImageLibra != null) {
                iOptInt = lcpImageLibra.optInt("img_max_stale_seconds", UserPublishActiveness.INVALID_VALUE);
            } else {
                iOptInt = UserPublishActiveness.INVALID_VALUE;
            }
            return Integer.valueOf(Math.min(UserPublishActiveness.INVALID_VALUE, Math.max(0, iOptInt)));
        }
    });
    public static final Lazy imgCacheIgnoreQuery$delegate = LazyKt__LazyJVMKt.lazy((WorkerPrefetchSetting$imgCacheIgnoreQuery$2) new Function0<Boolean>() { // from class: com.tt.miniapp.jsworker.WorkerPrefetchSetting$imgCacheIgnoreQuery$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject lcpImageLibra = WorkerPrefetchSetting.getLcpImageLibra();
            boolean zOptBoolean = false;
            if (lcpImageLibra != null) {
                zOptBoolean = lcpImageLibra.optBoolean("img_cache_ignore_query", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    @JvmStatic
    public static /* synthetic */ void getFocusImgCacheMaxStaleSeconds$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getImageDisableAppIds$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getImageEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getImgCacheIgnoreQuery$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLcpImageEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLcpImageLibra$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLcpImagePreloadThresholdRatio$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLcpImageStartUpThresholdRatio$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibra$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getNotCreateAtStartup$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreloadWorkerEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getRequestDisableAppIds$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getRequestEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSettings$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isWorkerEnable$annotations() {
    }

    @JvmStatic
    public static final JSONObject getConfig() {
        JSONObject libra = getLibra();
        if (libra == null) {
            return getSettings();
        }
        return libra;
    }

    public static final int getFocusImgCacheMaxStaleSeconds() {
        return ((Number) focusImgCacheMaxStaleSeconds$delegate.getValue()).intValue();
    }

    public static final boolean getImgCacheIgnoreQuery() {
        return ((Boolean) imgCacheIgnoreQuery$delegate.getValue()).booleanValue();
    }

    public static final boolean getLcpImageEnable() {
        return ((Boolean) lcpImageEnable$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getLcpImageLibra() {
        return (JSONObject) lcpImageLibra$delegate.getValue();
    }

    public static final double getLcpImagePreloadThresholdRatio() {
        return ((Number) lcpImagePreloadThresholdRatio$delegate.getValue()).doubleValue();
    }

    public static final double getLcpImageStartUpThresholdRatio() {
        return ((Number) lcpImageStartUpThresholdRatio$delegate.getValue()).doubleValue();
    }

    public static final JSONObject getLibra() {
        return (JSONObject) libra$delegate.getValue();
    }

    public static final JSONObject getSettings() {
        return (JSONObject) settings$delegate.getValue();
    }

    @JvmStatic
    public static final long imageCacheSize() {
        JSONObject config = getConfig();
        int iOptInt = 22528;
        if (config != null) {
            iOptInt = config.optInt("imageCacheSizeKb", 22528);
        }
        return Math.max(2048, iOptInt) * 1024;
    }

    @JvmStatic
    public static final boolean isWorkerEnable() {
        Boolean bool = isWorkerEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject config = getConfig();
        boolean zOptBoolean = true;
        if (config != null) {
            zOptBoolean = config.optBoolean("workerEnable", true);
        }
        isWorkerEnable = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @JvmStatic
    public static final boolean isImageEnable() {
        if (!isWorkerEnable()) {
            return false;
        }
        Boolean bool = imageEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject config = getConfig();
        boolean zOptBoolean = true;
        if (config != null) {
            zOptBoolean = config.optBoolean("imageEnable", true);
        }
        imageEnable = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @JvmStatic
    public static final boolean isNotCreateAtStartup() {
        boolean zOptBoolean = true;
        if (!isWorkerEnable()) {
            return true;
        }
        Boolean bool = notCreateAtStartup;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject config = getConfig();
        if (config != null) {
            zOptBoolean = config.optBoolean("notCreateAtStartup", true);
        }
        notCreateAtStartup = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @JvmStatic
    public static final boolean isPreloadWorkerEnable() {
        boolean zOptBoolean = false;
        if (!isWorkerEnable()) {
            return false;
        }
        Boolean bool = preloadWorkerEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject config = getConfig();
        if (config != null) {
            zOptBoolean = config.optBoolean("preloadWorkerEnable", false);
        }
        preloadWorkerEnable = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @JvmStatic
    public static final boolean isRequestEnable() {
        if (!isWorkerEnable()) {
            return false;
        }
        Boolean bool = requestEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject config = getConfig();
        boolean zOptBoolean = true;
        if (config != null) {
            zOptBoolean = config.optBoolean("requestEnable", true);
        }
        requestEnable = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @JvmStatic
    public static final boolean isImageEnable(String appId) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!isImageEnable()) {
            return false;
        }
        if (imageDisableAppIds != null) {
            return !r0.contains(appId);
        }
        HashSet<String> hashSet = new HashSet<>();
        JSONObject config = getConfig();
        if (config != null && (jSONArrayOptJSONArray = config.optJSONArray("imageDisableAppIds")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null) {
                    hashSet.add(strOptString);
                }
            }
        }
        imageDisableAppIds = hashSet;
        return !hashSet.contains(appId);
    }

    @JvmStatic
    public static final boolean isRequestEnable(String appId) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!isRequestEnable()) {
            return false;
        }
        if (requestDisableAppIds != null) {
            return !r0.contains(appId);
        }
        HashSet<String> hashSet = new HashSet<>();
        JSONObject config = getConfig();
        if (config != null && (jSONArrayOptJSONArray = config.optJSONArray("requestDisableAppIds")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null) {
                    hashSet.add(strOptString);
                }
            }
        }
        requestDisableAppIds = hashSet;
        return !hashSet.contains(appId);
    }
}
