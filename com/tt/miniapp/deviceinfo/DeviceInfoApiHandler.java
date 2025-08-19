package com.tt.miniapp.deviceinfo;

import X.C1C2Y;
import X.C1C2Z;
import android.app.ActivityManager;
import android.os.Build;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class DeviceInfoApiHandler extends C1C2Y {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        String strValueOf;
        String str = "arm64-v8a";
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            C1C2Z c1c2z = new C1C2Z();
            String hostAbi = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getHostAbi();
            String[] devicesABIs = Build.SUPPORTED_ABIS;
            ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(devicesABIs, 719);
            if (devicesABIs != null && devicesABIs.length != 0) {
                Intrinsics.checkNotNullExpressionValue(devicesABIs, "devicesABIs");
                if (!ArraysKt___ArraysKt.contains(devicesABIs, "arm64-v8a")) {
                    str = devicesABIs[0];
                }
            } else {
                str = "";
            }
            JSONObject jSONObject = SettingsDAO.getJSONObject(getContext().getApplicationContext(), Settings.BDP_DEVICE_SCORES);
            double dOptDouble = -1.0d;
            if (jSONObject != null) {
                dOptDouble = jSONObject.optDouble("overall", -1.0d);
                if (dOptDouble >= 0.0d) {
                    dOptDouble *= 3;
                }
            }
            int i = (int) dOptDouble;
            RegularDeviceInfo regularDeviceInfo = ((DeviceInfoService) getContext().getService(DeviceInfoService.class)).getRegularDeviceInfo();
            String brand = regularDeviceInfo.getBrand();
            String model = regularDeviceInfo.getModel();
            String osVersion = regularDeviceInfo.getOsVersion();
            String osName = regularDeviceInfo.getOsName();
            String str2 = Build.HARDWARE;
            Object systemService = getContext().getApplicationContext().getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                long j = memoryInfo.totalMem;
                long j2 = 1024;
                strValueOf = String.valueOf((j / j2) / j2);
            } else {
                strValueOf = "0";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleApi: abi=");
            sb.append(hostAbi);
            sb.append(", deviceABIs=");
            sb.append((String) aLambdaS835S0100000_4.invoke());
            sb.append(", deviceABI=");
            sb.append(str);
            sb.append(", deviceScore=");
            sb.append(i);
            sb.append(", brand=");
            sb.append(brand);
            sb.append(", model=");
            sb.append(model);
            sb.append(", system=");
            sb.append(osVersion);
            sb.append(", platform=");
            sb.append(osName);
            sb.append(", cpuType=");
            sb.append(str2);
            sb.append(", memorySize=");
            sb.append(strValueOf);
            BdpLogger.i("DeviceInfoApiHandler", StringBuilderCache.release(sb));
            c1c2z.LIZ.put("abi", hostAbi);
            c1c2z.LIZ.put("deviceAbi", str);
            c1c2z.LIZ.put("benchmarkLevel", Integer.valueOf(i));
            c1c2z.LIZ.put(Constants.PHONE_BRAND, brand);
            c1c2z.LIZ.put("model", model);
            c1c2z.LIZ.put("system", osVersion);
            c1c2z.LIZ.put("platform", osName);
            c1c2z.LIZ.put("CPUType", str2);
            c1c2z.LIZ.put("memorySize", strValueOf);
            return buildOkResult(c1c2z.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.dev32.dev33", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleApi: ");
            sb2.append(stackTraceString);
            BdpLogger.e("DeviceInfoApiHandler", StringBuilderCache.release(sb2));
            return buildInternalError(stackTraceString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
