package com.bytedance.bdp.app.miniapp.base.helper;

import Y.AObjectS493S0100000_11;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class MiniAppVersionHelper {
    public static HashMap<String, String> LIZ;
    public static final MiniAppVersionHelper INSTANCE = new MiniAppVersionHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS307S0000000_11.get$arr$(41));

    public final String getFullAppSdkVersion() {
        return "16.0.2.1";
    }

    public final String getMiniAppSdkVersion() {
        return (String) LIZIZ.getValue();
    }

    public final String LIZ() {
        String str = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SERVER).split(getFullAppSdkVersion(), 0).get(0);
        int size = new Regex("\\.").split(str, 0).size();
        if (size == 4) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        while (size < 4) {
            size++;
            sb.append(".0");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @Deprecated(message = "后续使用NPTH Service")
    public final Map<String, String> getBaseEventParam(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ == null) {
            HashMap<String, String> map = new HashMap<>();
            BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
            if (!TextUtils.isEmpty(hostInfo.getAppId())) {
                map.put("host_app_id", hostInfo.getAppId());
            }
            if (!TextUtils.isEmpty(hostInfo.getPluginVersion())) {
                map.put("tma_plugin_version", hostInfo.getPluginVersion());
            }
            String fullAppSdkVersion = INSTANCE.getFullAppSdkVersion();
            if (!TextUtils.isEmpty(fullAppSdkVersion)) {
                map.put("tma_sdk_version", fullAppSdkVersion);
            }
            LIZ = map;
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(SchemaInfo schemaInfo, AObjectS493S0100000_11 aObjectS493S0100000_11) {
        HashMap<String, String> map;
        String launchFrom;
        String location;
        if (schemaInfo != null && (map = LIZ) != 0) {
            String scene = "empty";
            if (TextUtils.isEmpty(schemaInfo.getLaunchFrom())) {
                launchFrom = "empty";
            } else {
                launchFrom = schemaInfo.getLaunchFrom();
            }
            map.put("bdp_launch_from", launchFrom);
            if (TextUtils.isEmpty(schemaInfo.getLocation())) {
                location = "empty";
            } else {
                location = schemaInfo.getLocation();
            }
            map.put("bdp_location", location);
            if (!TextUtils.isEmpty(schemaInfo.getScene())) {
                scene = schemaInfo.getScene();
            }
            map.put("bdp_scene", scene);
            map.put("tma_app_id", schemaInfo.getAppId());
            map.put("_param_for_special", "micro_app");
            String updateVersionStr = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
            Intrinsics.checkNotNullExpressionValue(updateVersionStr, "MiniAppBaseBundleManager…onInfo().updateVersionStr");
            if (!TextUtils.isEmpty(updateVersionStr)) {
                map.put("tma_jssdk_version", updateVersionStr);
            }
            MiniAppVersionHelper miniAppVersionHelper = INSTANCE;
            map.put("tma_version", miniAppVersionHelper.getMiniAppSdkVersion());
            map.put("tma_sdk_version", miniAppVersionHelper.getMiniAppSdkVersion());
            if (aObjectS493S0100000_11 != null) {
                for (Map.Entry entry : ((Map) aObjectS493S0100000_11.invoke()).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        BdpNpthService bdpNpthService = (BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class);
        bdpNpthService.addTags(LIZ);
        bdpNpthService.addAttachUserData(LIZ);
    }
}
