package com.bytedance.bdp.app.miniapp.business.unisus;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.unisus.proto.env.EnvParams;
import com.bytedance.unisus.proto.env.SettingFlags;
import com.bytedance.unisus.uniservice.env.UnisusEnvService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusEnvServiceImpl extends UnisusEnvService {
    public final Context LIZ;

    @Override // com.bytedance.unisus.uniservice.env.UnisusEnvService
    public String getBdpDeviceID() {
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(\"\")");
        return deviceId;
    }

    @Override // com.bytedance.unisus.uniservice.env.UnisusEnvService
    public EnvParams loadEnvParams() {
        String str;
        int i;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        EnvParams envParams = new EnvParams();
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "hostInfo.versionCode");
        envParams.hostVersion = versionCode;
        envParams.sdkVersion = new Regex("(\\d+)\\.(\\d+)\\.(\\d+).*").replace("16.0.2.1", "$1.$2.$3");
        envParams.devicePlatform = "Android";
        String osVersion = hostInfo.getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "hostInfo.osVersion");
        envParams.osVersion = osVersion;
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "hostInfo.appId");
        envParams.aid = appId;
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "hostInfo.channel");
        envParams.channel = channel;
        String hostAbi = hostInfo.getHostAbi();
        Intrinsics.checkNotNullExpressionValue(hostAbi, "hostInfo.hostAbi");
        envParams.hostAbi = hostAbi;
        envParams.sdkVersionCode = 160002;
        envParams.fullSdkVersionCode = 16000201;
        boolean zOptBoolean3 = false;
        if (DebugUtil.DEBUG && ProcessUtil.isMainProcess(this.LIZ) && KevaSpAopHook.getSharedPreferences(this.LIZ, "stark_debug_settings", 0).getBoolean("debug.stark.enable", false)) {
            str = "on";
        } else {
            str = "off";
        }
        envParams.hdtDebugOption = str;
        SettingFlags settingFlags = envParams.settingFlags;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_unisus_worker_config");
        if (settings != null) {
            i = JSONObjectProtectorUtils.getInt(settings, "worker_stack_size");
        } else {
            i = 0;
        }
        settingFlags.workerStackSize = i;
        SettingFlags settingFlags2 = envParams.settingFlags;
        IBdpService service = BdpManager.getInst().getService(BdpHostSettingService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…ttingService::class.java)");
        JSONObject settingJson = ((BdpHostSettingService) service).getSettingJson("bdp_unisus_ab");
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("EnableBackgroundMessages", false);
        } else {
            zOptBoolean = false;
        }
        settingFlags2.enableBackgroundMessage = zOptBoolean;
        SettingFlags settingFlags3 = envParams.settingFlags;
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath());
        sb.append("/com.he.loader.js_cache");
        settingFlags3.codeCacheDir = StringBuilderCache.release(sb);
        BdpHostSettingService loadEnvParams$lambda$1$lambda$0 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        SettingFlags settingFlags4 = envParams.settingFlags;
        Intrinsics.checkNotNullExpressionValue(loadEnvParams$lambda$1$lambda$0, "loadEnvParams$lambda$1$lambda$0");
        JSONObject settingJson2 = loadEnvParams$lambda$1$lambda$0.getSettingJson("unity_jscore_codecache");
        if (settingJson2 != null) {
            zOptBoolean2 = settingJson2.optBoolean("enable", false);
        } else {
            zOptBoolean2 = false;
        }
        settingFlags4.enableUnityJsCoreCodeCache = zOptBoolean2;
        SettingFlags settingFlags5 = envParams.settingFlags;
        JSONObject settingJson3 = loadEnvParams$lambda$1$lambda$0.getSettingJson("mgl_jssdk_codecache");
        if (settingJson3 != null) {
            zOptBoolean3 = settingJson3.optBoolean("enable", false);
        }
        settingFlags5.enableTmgCoreCodeCache = zOptBoolean3;
        SettingFlags settingFlags6 = envParams.settingFlags;
        JSONObject settingJson4 = loadEnvParams$lambda$1$lambda$0.getSettingJson("bdp_unisus_ab");
        int iOptInt = 32768;
        if (settingJson4 != null) {
            iOptInt = settingJson4.optInt("CodeCacheSize", 32768);
        }
        settingFlags6.codeCacheSize = iOptInt;
        SettingFlags settingFlags7 = envParams.settingFlags;
        JSONObject settingJson5 = loadEnvParams$lambda$1$lambda$0.getSettingJson("bdp_unisus_ab");
        int iOptInt2 = 256;
        if (settingJson5 != null) {
            iOptInt2 = settingJson5.optInt("CodeCacheCount", 256);
        }
        settingFlags7.codeCacheCount = iOptInt2;
        return envParams;
    }

    public UnisusEnvServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
