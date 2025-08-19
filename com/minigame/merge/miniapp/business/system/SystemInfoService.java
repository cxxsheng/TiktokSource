package com.minigame.merge.miniapp.business.system;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsGetSystemInfoSyncApiHandler;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SystemInfoService extends ContextService<BdpAppContext> {
    public final SandboxJsonObject getSystemInfo() {
        IBaseBundleVersionInfo versionInfo;
        boolean z;
        String externalVersionStr;
        String str;
        String updateVersionStr;
        int i;
        boolean z2;
        HostInfoService hostInfoService = (HostInfoService) getAppContext().getService(HostInfoService.class);
        DeviceInfoService deviceInfoService = (DeviceInfoService) getAppContext().getService(DeviceInfoService.class);
        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
        BaseBundleModel baseBundle = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null) {
            versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
        } else {
            versionInfo = null;
        }
        RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
        RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
        String osVersion = regularDeviceInfo.getOsVersion();
        if (!TextUtils.isEmpty(osVersion)) {
            int length = osVersion.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                if (!z3) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) osVersion.charAt(i), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            osVersion = osVersion.subSequence(i2, length + 1).toString();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = osVersion.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "android", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(regularDeviceInfo.getOsName());
                sb.append(' ');
                sb.append(osVersion);
                osVersion = StringBuilderCache.release(sb);
            }
        }
        RealtimeDeviceInfo.ScreenInfo screenInfo = realtimeDeviceInfo.getScreenInfo();
        RealtimeDeviceInfo.DeviceScore deviceScore = realtimeDeviceInfo.getDeviceScore();
        RealtimeDeviceInfo.ViewSafeArea safeArea = screenInfo.getSafeArea();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("cpu", Double.valueOf(deviceScore.getCpu()));
        sandboxJsonObject.put("gpu", Double.valueOf(deviceScore.getGpu()));
        sandboxJsonObject.put("memory", Double.valueOf(deviceScore.getMemory()));
        sandboxJsonObject.put("overall", Double.valueOf(deviceScore.getOverall()));
        if (deviceScore.getCpu() == 0.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sandboxJsonObject.put("cpu", -1);
        }
        if (deviceScore.getGpu() == 0.0d) {
            sandboxJsonObject.put("gpu", -1);
        }
        if (deviceScore.getMemory() == 0.0d) {
            sandboxJsonObject.put("memory", -1);
        }
        if (deviceScore.getOverall() == 0.0d) {
            sandboxJsonObject.put("overall", -1);
        }
        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
        sandboxJsonObject2.put("left", Integer.valueOf(safeArea.getLeft()));
        sandboxJsonObject2.put("right", Integer.valueOf(safeArea.getRight()));
        sandboxJsonObject2.put("top", Integer.valueOf(safeArea.getTop()));
        sandboxJsonObject2.put("bottom", Integer.valueOf(safeArea.getBottom()));
        sandboxJsonObject2.put("width", Integer.valueOf(safeArea.getWidth()));
        sandboxJsonObject2.put("height", Integer.valueOf(safeArea.getHeight()));
        JSONObject json = sandboxJsonObject2.toJson();
        AbsGetSystemInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetSystemInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.system(osVersion);
        callbackParamBuilderCreate.platform(regularDeviceInfo.getOsName());
        callbackParamBuilderCreate.brand(regularDeviceInfo.getBrand());
        callbackParamBuilderCreate.model(regularDeviceInfo.getModel());
        callbackParamBuilderCreate.version(regularHostAppInfo.getOfficialAppVersion());
        callbackParamBuilderCreate.appName(regularHostAppInfo.getAppName());
        callbackParamBuilderCreate.nativeSDKVersion(MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
        String str2 = "";
        if (versionInfo == null || (externalVersionStr = versionInfo.getExternalVersionStr()) == null) {
            externalVersionStr = "";
        }
        callbackParamBuilderCreate.SDKVersion(externalVersionStr);
        if (versionInfo != null && (updateVersionStr = versionInfo.getUpdateVersionStr()) != null) {
            str2 = updateVersionStr;
        }
        callbackParamBuilderCreate.SDKUpdateVersion(str2);
        callbackParamBuilderCreate.screenWidth(Integer.valueOf(screenInfo.getScreenWidth()));
        callbackParamBuilderCreate.screenHeight(Integer.valueOf(screenInfo.getScreenHeight()));
        callbackParamBuilderCreate.windowWidth(Integer.valueOf(screenInfo.getWindowWidth()));
        callbackParamBuilderCreate.windowHeight(Integer.valueOf(screenInfo.getWindowHeight()));
        callbackParamBuilderCreate.statusBarHeight(Integer.valueOf(screenInfo.getStatusBarHeight()));
        callbackParamBuilderCreate.safeArea(json);
        callbackParamBuilderCreate.pixelRatio(Float.valueOf(screenInfo.getPixelRatio()));
        callbackParamBuilderCreate.fontSizeSetting(Float.valueOf(screenInfo.getFontSizeSetting()));
        callbackParamBuilderCreate.battery(Integer.valueOf(realtimeDeviceInfo.getBattery()));
        callbackParamBuilderCreate.wifiSignal(Integer.valueOf(realtimeDeviceInfo.getWifiSignal()));
        callbackParamBuilderCreate.language(realtimeDeviceInfo.getLanguage());
        callbackParamBuilderCreate.deviceScore(sandboxJsonObject.toJson());
        if (getAppContext().getAppInfo().isLandScape()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        callbackParamBuilderCreate.deviceOrientation(str);
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create()\n            .sy…it\")\n            .build()");
        return sandboxJsonObjectBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemInfoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
