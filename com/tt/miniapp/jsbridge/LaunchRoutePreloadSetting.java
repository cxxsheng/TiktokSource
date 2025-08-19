package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LaunchRoutePreloadSetting {
    public static final LaunchRoutePreloadSetting INSTANCE = new LaunchRoutePreloadSetting();
    public static final Lazy libra$delegate = LazyKt__LazyJVMKt.lazy((LaunchRoutePreloadSetting$libra$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting$libra$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_launch_route_preload");
            if (settingJson != null && settingJson.has("enable")) {
                return settingJson;
            }
            if (DebugUtil.DEBUG && BdpLocalAB.LaunchRoutePreload.getValue()) {
                return new JSONObject().put("enable", true).put("threshold_ratio", 0.3d).put("preload_first", false).put("cache_web_count", 5);
            }
            return null;
        }
    });
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((LaunchRoutePreloadSetting$enable$2) new Function0<Boolean>() { // from class: com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject libra = LaunchRoutePreloadSetting.getLibra();
            boolean zOptBoolean = true;
            if (libra != null) {
                zOptBoolean = libra.optBoolean("enable", true);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy thresholdRatio$delegate = LazyKt__LazyJVMKt.lazy((LaunchRoutePreloadSetting$thresholdRatio$2) new Function0<Double>() { // from class: com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting$thresholdRatio$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Double invoke() {
            JSONObject libra = LaunchRoutePreloadSetting.getLibra();
            double dOptDouble = 0.3d;
            if (libra != null) {
                dOptDouble = libra.optDouble("threshold_ratio", 0.3d);
            }
            return Double.valueOf(dOptDouble);
        }
    });
    public static final Lazy preloadFirst$delegate = LazyKt__LazyJVMKt.lazy((LaunchRoutePreloadSetting$preloadFirst$2) new Function0<Boolean>() { // from class: com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting$preloadFirst$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject libra = LaunchRoutePreloadSetting.getLibra();
            boolean zOptBoolean = false;
            if (libra != null) {
                zOptBoolean = libra.optBoolean("preload_first", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy cacheWebCount$delegate = LazyKt__LazyJVMKt.lazy((LaunchRoutePreloadSetting$cacheWebCount$2) new Function0<Integer>() { // from class: com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting$cacheWebCount$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject libra = LaunchRoutePreloadSetting.getLibra();
            if (libra != null) {
                return Integer.valueOf(libra.optInt("cache_web_count", 3));
            }
            return null;
        }
    });

    @JvmStatic
    public static /* synthetic */ void getCacheWebCount$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibra$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreloadFirst$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getThresholdRatio$annotations() {
    }

    public static final Integer getCacheWebCount() {
        return (Integer) cacheWebCount$delegate.getValue();
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getLibra() {
        return (JSONObject) libra$delegate.getValue();
    }

    public static final boolean getPreloadFirst() {
        return ((Boolean) preloadFirst$delegate.getValue()).booleanValue();
    }

    public static final double getThresholdRatio() {
        return ((Number) thresholdRatio$delegate.getValue()).doubleValue();
    }
}
