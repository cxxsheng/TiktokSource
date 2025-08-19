package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C484220Is5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsGetHostInfoSyncApiHandler;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SystemModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    @UNBridgeMethod(sync = true)
    public final String getHostInfoSync() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getHostInfo());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "getHostInfo().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject getHostInfo() {
        HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
        DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
        HostAppUserInfo hostAppUserInfo = hostInfoService.getHostAppUserInfo();
        RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
        RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
        AbsGetHostInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetHostInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.aid(regularHostAppInfo.getAppId());
        callbackParamBuilderCreate.channel(regularHostAppInfo.getChannel());
        callbackParamBuilderCreate.version(regularHostAppInfo.getVersionCode());
        callbackParamBuilderCreate.updateVersion(regularHostAppInfo.getUpdateVersionCode());
        callbackParamBuilderCreate.uid(hostAppUserInfo.getUserId());
        callbackParamBuilderCreate.isLogin(Boolean.valueOf(hostAppUserInfo.isLogin()));
        callbackParamBuilderCreate.did(realtimeDeviceInfo.getDeviceId());
        callbackParamBuilderCreate.osVersion(regularDeviceInfo.getOsVersion());
        String sessionId = hostAppUserInfo.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        callbackParamBuilderCreate.hostSession(sessionId);
        callbackParamBuilderCreate.devicePlatform(regularDeviceInfo.getOsName());
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(callbackParamBuilderCreate.build().toJson(), "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "create()\n            .ai…   .getJSONObject(\"data\")");
        return jSONObject;
    }

    @UNBridgeMethod(sync = true)
    public final String getSystemInfoSync() throws JSONException {
        IBaseBundleVersionInfo versionInfo;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String externalVersionStr;
        C484220Is5 c484220Is5;
        String updateVersionStr;
        int i;
        boolean z5;
        BdpLogger.i(this.LIZIZ, "getSystemInfo be call");
        HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
        DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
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
            boolean z6 = false;
            while (i2 <= length) {
                if (!z6) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) osVersion.charAt(i), 32) <= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z6) {
                    if (!z5) {
                        z6 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z5) {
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
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            sandboxJsonObject.put("gpu", -1);
        }
        if (deviceScore.getMemory() == 0.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            sandboxJsonObject.put("memory", -1);
        }
        if (deviceScore.getOverall() == 0.0d) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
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
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = jSONObject.put("system", osVersion).put("platform", regularDeviceInfo.getOsName()).put(Constants.PHONE_BRAND, regularDeviceInfo.getBrand()).put("model", regularDeviceInfo.getModel()).put("version", regularHostAppInfo.getOfficialAppVersion()).put("appName", regularHostAppInfo.getAppName()).put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
        String str = "";
        if (versionInfo == null || (externalVersionStr = versionInfo.getExternalVersionStr()) == null) {
            externalVersionStr = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("SDKVersion", externalVersionStr);
        if (versionInfo != null && (updateVersionStr = versionInfo.getUpdateVersionStr()) != null) {
            str = updateVersionStr;
        }
        jSONObjectPut2.put("SDKUpdateVersion", str).put("screenWidth", screenInfo.getScreenWidth()).put("screenHeight", screenInfo.getScreenHeight()).put("windowWidth", screenInfo.getWindowWidth()).put("windowHeight", screenInfo.getWindowHeight()).put("statusBarHeight", screenInfo.getStatusBarHeight()).put("safeArea", json).put("pixelRatio", Float.valueOf(screenInfo.getPixelRatio())).put("fontSizeSetting", Float.valueOf(screenInfo.getFontSizeSetting())).put("battery", realtimeDeviceInfo.getBattery()).put("wifiSignal", realtimeDeviceInfo.getWifiSignal()).put("language", realtimeDeviceInfo.getLanguage()).put("deviceScore", sandboxJsonObject.toJson());
        synchronized (C484220Is5.LJ) {
            c484220Is5 = C484220Is5.LJFF;
        }
        if (c484220Is5 != null) {
            jSONObject.put("appName", c484220Is5.LIZIZ);
            jSONObject.put("version", c484220Is5.LIZLLL);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public SystemModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "SystemModule";
    }
}
