package com.tt.miniapp.settings.unisus;

import android.os.Build;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.settings.expose.BdpABManager;
import com.bytedance.bdp.bdpbase.core.BdpSDKInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.settings.UnisusSettings;
import com.bytedance.unisus.uniservice.settings.UnisusSettingsService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS187S0400000_11;
import kotlin.jvm.internal.ALambdaS229S1100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusSettingsProviderImpl implements UnisusSettingsProvider {
    public static final Companion Companion = new Companion();
    public static Function0<Unit> dependInit;
    public final String TAG = "UnisusSettingsProviderImpl";
    public volatile boolean hasRgisterPrams;

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getDependInit$annotations() {
        }

        public final void injectDependInit(Function0<Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            UnisusSettingsProviderImpl.dependInit = block;
        }
    }

    @Override // com.tt.miniapp.settings.unisus.UnisusSettingsProvider
    public void clearMockSettings(String bdpAppId) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        UnisusSettings settings = getSettings(bdpAppId);
        if (settings != null) {
            settings.clearMockSettings();
        }
    }

    public final UnisusSettings getSettings(String str) {
        UnisusSettings unisusSettings;
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusSettingsService.class);
        if (!(iUnisusService instanceof Object)) {
            iUnisusService = null;
        }
        UnisusSettingsService unisusSettingsService = (UnisusSettingsService) iUnisusService;
        if (unisusSettingsService != null && (unisusSettings = unisusSettingsService.get(str)) != null) {
            Function0<Unit> function0 = dependInit;
            if (function0 != null) {
                function0.invoke();
            }
            return unisusSettings;
        }
        BdpLogger.e(this.TAG, "getSettings failed");
        return null;
    }

    public final synchronized void registerCommonParams(UnisusSettings unisusSettings) {
        if (this.hasRgisterPrams) {
            return;
        }
        this.hasRgisterPrams = true;
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        BdpSDKInfo sDKInfo = BdpManager.getInst().getSDKInfo();
        unisusSettings.setParams("call_name", "iron_man");
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "hostInfo.appId");
        unisusSettings.setParams(Constants.APP_ID, appId);
        String appName = hostInfo.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "hostInfo.appName");
        unisusSettings.setParams("app_name", appName);
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "hostInfo.versionCode");
        unisusSettings.setParams("version_code", versionCode);
        String devicePlatform = hostInfo.getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "hostInfo.devicePlatform");
        unisusSettings.setParams("device_platform", devicePlatform);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        unisusSettings.setParams("device_type", MODEL);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        unisusSettings.setParams("device_brand", BRAND);
        String deviceId = hostInfo.getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "hostInfo.getDeviceId(\"\")");
        unisusSettings.setParams("device_id", deviceId);
        unisusSettings.setParams("bdp_version_code", String.valueOf(sDKInfo.getBdpSDKVersionCode()));
        String pluginVersion = hostInfo.getPluginVersion();
        Intrinsics.checkNotNullExpressionValue(pluginVersion, "hostInfo.pluginVersion");
        unisusSettings.setParams("plugin_version", pluginVersion);
        String osVersion = hostInfo.getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "hostInfo.osVersion");
        unisusSettings.setParams("os_version", osVersion);
        unisusSettings.setParams("os_api", String.valueOf(Build.VERSION.SDK_INT));
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "hostInfo.channel");
        unisusSettings.setParams("channel", channel);
        String updateVersionCode = hostInfo.getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "hostInfo.updateVersionCode");
        unisusSettings.setParams("update_version_code", updateVersionCode);
        String versionName = hostInfo.getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "hostInfo.versionName");
        unisusSettings.setParams("version_name", versionName);
        MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
        unisusSettings.setParams("tma_version", miniAppVersionHelper.getMiniAppSdkVersion());
        unisusSettings.setParams("tma_full_version", miniAppVersionHelper.LIZ());
    }

    @Override // com.tt.miniapp.settings.unisus.UnisusSettingsProvider
    public void exposeVid(String bdpAppId, long j) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        BdpABManager.INSTANCE.markExpose(bdpAppId, String.valueOf(j));
    }

    @Override // com.tt.miniapp.settings.unisus.UnisusSettingsProvider
    public void updateVidInfo(String bdpAppId, String str) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        BdpABManager.INSTANCE.updateVidInfo(bdpAppId, JsonUtils.Companion.safeToJsonObj(str));
    }

    @Override // com.tt.miniapp.settings.unisus.UnisusSettingsProvider
    public void setMockSettings(String bdpAppId, String str, JSONObject jSONObject) {
        UnisusSettings settings;
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        if (str != null && (settings = getSettings(bdpAppId)) != null) {
            settings.setMockSettings(str, jSONObject);
        }
    }

    @Override // com.tt.miniapp.settings.unisus.UnisusSettingsProvider
    public void updateSettings(final String bdpAppId, final boolean z, final String from, final boolean z2, @Callback IpcBaseCallback<Boolean> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        Intrinsics.checkNotNullParameter(from, "from");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.map(new Function2<Flow, Object, Boolean>() { // from class: com.tt.miniapp.settings.unisus.UnisusSettingsProviderImpl.updateSettings.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.unisus.uniservice.settings.UnisusSettings] */
            /* JADX WARN: Type inference failed for: r3v0, types: [T, kotlin.jvm.functions.Function2, kotlin.jvm.internal.ALambdaS229S1100000_10] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                PuppetValue puppetValueSuspendChain = map.suspendChain();
                ?? aLambdaS229S1100000_10 = new ALambdaS229S1100000_10(from, (String) puppetValueSuspendChain, (PuppetValue<Boolean>) 3);
                objectRef.element = aLambdaS229S1100000_10;
                objectRef2.element = this.getSettings(bdpAppId);
                UnisusSettings unisusSettings = objectRef2.element;
                if (unisusSettings != 0) {
                    unisusSettings.registerListener(aLambdaS229S1100000_10);
                }
                UnisusSettings unisusSettings2 = objectRef2.element;
                if (unisusSettings2 != null) {
                    this.registerCommonParams(unisusSettings2);
                }
                UnisusSettings unisusSettings3 = objectRef2.element;
                if (unisusSettings3 != null) {
                    unisusSettings3.request(from, z, z2);
                }
                return (Boolean) puppetValueSuspendChain.suspend(5L, TimeUnit.SECONDS);
            }
        }).certain(new ALambdaS187S0400000_11(this, (UnisusSettingsProviderImpl) objectRef, (Ref.ObjectRef<Function2<String, String, Unit>>) ipcBaseCallback, (IpcBaseCallback<Boolean>) objectRef2, (Ref.ObjectRef<UnisusSettings>) 3)).start();
    }
}
