package com.ss.android.downloadlib;

import X.InterfaceC19567611aJ;
import X.InterfaceC19585311dA;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.download.api.runtime.IAdEventProvider;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdImageProvider;
import com.ss.android.download.api.runtime.IAdLogProvider;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.download.api.runtime.IAdPermissionProvider;
import com.ss.android.download.api.runtime.IAdSDKMonitorProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.runtime.impl.AdALogProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdDownloadActionProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdDownloadCheckerProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdEventProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdHostUIProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdImageProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdNetworkProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdPermissionProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdSDKMonitorProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdSDKSettingsProviderImpl;
import com.ss.android.downloadlib.runtime.impl.AdUserInfoProviderImpl;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadAdRuntimeInitializer {
    public static final DownloadAdRuntimeInitializer INSTANCE = new DownloadAdRuntimeInitializer();
    public static final String TAG = "DownloadAdRuntimeInitializer";
    public static final AtomicBoolean initialized = new AtomicBoolean();
    public static final AtomicBoolean enableRuntimeForAdEvent = new AtomicBoolean();
    public static final AtomicBoolean enableRuntimeForSlardarEvent = new AtomicBoolean();
    public static final AtomicBoolean enableRuntimeForUserEvent = new AtomicBoolean();

    public final AtomicBoolean getEnableRuntimeForAdEvent() {
        return enableRuntimeForAdEvent;
    }

    public final AtomicBoolean getEnableRuntimeForSlardarEvent() {
        return enableRuntimeForSlardarEvent;
    }

    public final AtomicBoolean getEnableRuntimeForUserEvent() {
        return enableRuntimeForUserEvent;
    }

    public final AtomicBoolean getInitialized() {
        return initialized;
    }

    public final void innerInit(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        InterfaceC19585311dA interfaceC19585311dALIZ;
        JSONObject settings;
        AtomicBoolean atomicBoolean = initialized;
        if (atomicBoolean.get()) {
            return;
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "innerInit", "Runtime替换逻辑初始化完成");
        boolean z = false;
        if (jSONObject.optInt("enable_download_ad_runtime_switch", 0) == 1) {
            z = true;
        } else {
            tTDownloaderLogger.innerLogD(str, "innerInit", "未下发使用Runtime能力的开关, 不使用runtime能力");
        }
        JSONObject jSONObjectOptJSONObject2 = null;
        InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) BDASdkServiceManager.Companion.getService(InterfaceC19567611aJ.class, null);
        if (interfaceC19567611aJ != null && (interfaceC19585311dALIZ = interfaceC19567611aJ.LIZ()) != null && (settings = interfaceC19585311dALIZ.getSettings()) != null) {
            jSONObjectOptJSONObject = settings.optJSONObject("bda_download_settings_android");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("download_ad_runtime_upgrade_list");
            }
        } else {
            jSONObjectOptJSONObject = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取到的控制Runtime的settings结构为:");
        sb.append(jSONObjectOptJSONObject2);
        tTDownloaderLogger.innerLogD(str, "innerInit", StringBuilderCache.release(sb));
        DownloadAdRuntimeProvider.registerInnerService(IAdSDKSettingsProvider.class, new AdSDKSettingsProviderImpl(z, jSONObjectOptJSONObject));
        DownloadAdRuntimeProvider.registerInnerService(IAdEventProvider.class, innerGetAdEventProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdLogProvider.class, innerGetALogProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdHostUIProvider.class, innerGetAdHostUIProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdImageProvider.class, innerGetAdImageProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdNetworkProvider.class, innerGetAdNetworkProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdPermissionProvider.class, innerGetAdPermissionProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdSDKMonitorProvider.class, innerGetAdSDKMonitorProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdUserInfoProvider.class, innerGetAdUserInfoProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdDownloadCheckerProvider.class, innerGetAdDownloadCheckerProvider(jSONObjectOptJSONObject2, z));
        DownloadAdRuntimeProvider.registerInnerService(IAdDownloadActionProvider.class, new AdDownloadActionProviderImpl());
        atomicBoolean.set(true);
        GlobalInfo.getDownloadBusinessInterceptor().onInitFinish();
    }

    private final AdALogProviderImpl innerGetALogProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdALogProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adLog", "enable_runtime"), DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adLog", "enable_send_alog"));
        }
        return new AdALogProviderImpl(false, false);
    }

    private final AdDownloadCheckerProviderImpl innerGetAdDownloadCheckerProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdDownloadCheckerProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adChecker", "enable_inner_default_impl"));
        }
        return new AdDownloadCheckerProviderImpl(false);
    }

    private final AdImageProviderImpl innerGetAdImageProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdImageProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adImage", "enable_runtime"));
        }
        return new AdImageProviderImpl(false);
    }

    private final AdPermissionProviderImpl innerGetAdPermissionProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdPermissionProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adPermission", "enable_runtime"));
        }
        return new AdPermissionProviderImpl(false);
    }

    private final AdSDKMonitorProviderImpl innerGetAdSDKMonitorProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            boolean zEnableRuntimeAbility = DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adSdkMonitor", "enable_runtime");
            enableRuntimeForSlardarEvent.set(zEnableRuntimeAbility);
            return new AdSDKMonitorProviderImpl(zEnableRuntimeAbility);
        }
        return new AdSDKMonitorProviderImpl(false);
    }

    private final AdUserInfoProviderImpl innerGetAdUserInfoProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdUserInfoProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adUserInfo", "enable_runtime"));
        }
        return new AdUserInfoProviderImpl(false);
    }

    private final AdEventProviderImpl innerGetAdEventProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            boolean zEnableRuntimeAbility = DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adEvent", "enable_runtime_for_user_event");
            boolean zEnableRuntimeAbility2 = DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adEvent", "enable_runtime_for_ad_event");
            enableRuntimeForAdEvent.set(zEnableRuntimeAbility2);
            enableRuntimeForUserEvent.set(zEnableRuntimeAbility);
            return new AdEventProviderImpl(zEnableRuntimeAbility, zEnableRuntimeAbility2);
        }
        return new AdEventProviderImpl(false, false);
    }

    private final AdHostUIProviderImpl innerGetAdHostUIProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdHostUIProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adUiStyle", "enable_runtime_dialog"), DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adUiStyle", "enable_runtime_toast"), DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adUiStyle", "enable_runtime"));
        }
        return new AdHostUIProviderImpl(false, false, false);
    }

    private final AdNetworkProviderImpl innerGetAdNetworkProvider(JSONObject jSONObject, boolean z) {
        if (z && jSONObject != null) {
            return new AdNetworkProviderImpl(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adNetwork", "enable_runtime"), Boolean.valueOf(DownloadSettingUtils.enableRuntimeAbility(jSONObject, "adNetwork", "enable_runtime_opt_network_execute")));
        }
        return new AdNetworkProviderImpl(false, null);
    }
}
