package com.bytedance.minigame.merge.app.miniapp.base.helper;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class MiniAppVersionHelper {
    public static HashMap<String, String> baseParam;
    public static final MiniAppVersionHelper INSTANCE = new MiniAppVersionHelper();
    public static String jsSdkVersion = "";

    public final String getFullAppSdkVersion() {
        return "16.0.2.1";
    }

    public final int getMiniAppSdkVersionCode() {
        return 16000201;
    }

    public final String getDoraVersion() {
        return "";
    }

    public final String getMiniAppSdkVersion() {
        return new Regex("(\\d+)\\.(\\d+)\\.(\\d+).*").replace("16.0.2.1", "$1.$2.$3");
    }

    private final UnisusBaseBundleBizPair[] getBizLibVersion(BdpAppContext bdpAppContext) {
        UnisusBaseBundleBizPair[] bizVersionList = null;
        if (bdpAppContext == null) {
            MiniAppBaseBundleManager.INSTANCE.getClass();
            synchronized (MiniAppBaseBundleManager.LIZLLL) {
                BaseBundleModel baseBundleModel = MiniAppBaseBundleManager.LIZJ;
                if (baseBundleModel == null) {
                    return null;
                }
                bizVersionList = baseBundleModel.getBizVersionList();
            }
        } else {
            BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
            if (baseBundle != null) {
                return baseBundle.getBizVersionList();
            }
        }
        return bizVersionList;
    }

    public final Map<String, String> getBaseEventParam(Context context) {
        if (baseParam == null) {
            HashMap<String, String> map = new HashMap<>();
            String updateVersionStr = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
            Intrinsics.checkNotNullExpressionValue(updateVersionStr, "MiniAppBaseBundleManager…onInfo().updateVersionStr");
            jsSdkVersion = updateVersionStr;
            if (!TextUtils.isEmpty(updateVersionStr)) {
                map.put("tma_jssdk_version", jsSdkVersion);
            }
            BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
            if (!TextUtils.isEmpty(hostInfo.getAppId())) {
                map.put("host_app_id", hostInfo.getAppId());
            }
            if (!TextUtils.isEmpty(hostInfo.getPluginVersion())) {
                map.put("tma_plugin_version", hostInfo.getPluginVersion());
            }
            MiniAppVersionHelper miniAppVersionHelper = INSTANCE;
            String miniAppSdkVersion = miniAppVersionHelper.getMiniAppSdkVersion();
            if (!TextUtils.isEmpty(miniAppSdkVersion)) {
                map.put("tma_sdk_version", miniAppSdkVersion);
            }
            String doraVersion = miniAppVersionHelper.getDoraVersion();
            if (!TextUtils.isEmpty(doraVersion)) {
                map.put("tma_dora_version", doraVersion);
            }
            baseParam = map;
        }
        return baseParam;
    }

    public final void updateCrashParams(SchemaInfo schemaInfo, BdpAppContext bdpAppContext) {
        String launchFrom;
        String location;
        if (schemaInfo != null) {
            HashMap<String, String> map = baseParam;
            if (map != null) {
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
                map.put("_param_for_special", "micro_game");
                UnisusBaseBundleBizPair[] bizLibVersion = INSTANCE.getBizLibVersion(bdpAppContext);
                if (bizLibVersion != null) {
                    for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : bizLibVersion) {
                        String strComponent1 = unisusBaseBundleBizPair.component1();
                        String strComponent2 = unisusBaseBundleBizPair.component2();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("na_");
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = strComponent1.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        sb.append(lowerCase);
                        sb.append("_version");
                        map.put(StringBuilderCache.release(sb), strComponent2);
                    }
                }
            }
            BdpNpthService bdpNpthService = (BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class);
            bdpNpthService.addTags(baseParam);
            bdpNpthService.addAttachUserData(baseParam);
        }
    }
}
