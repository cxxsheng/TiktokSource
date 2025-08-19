package com.tt.miniapp.video.precreate;

import X.C483300Iqb;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.prerender.TTVideoPrerenderConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class TTVideoPreCreateSurface {
    public static final TTVideoPreCreateSurface INSTANCE = new TTVideoPreCreateSurface();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(142));
    public static final Lazy isEnableOptBind$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(143));
    public static final Lazy isEnableOptPreCreatePluginDestroy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(144));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }

    public final boolean isEnableOptBind() {
        return ((Boolean) isEnableOptBind$delegate.getValue()).booleanValue();
    }

    public final boolean isEnableOptPreCreatePluginDestroy() {
        return ((Boolean) isEnableOptPreCreatePluginDestroy$delegate.getValue()).booleanValue();
    }

    public final boolean isSkipWaitSurface() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
        if (settingJson == null) {
            return false;
        }
        return settingJson.optBoolean("isSkipWaitSurface", false);
    }

    public final boolean isSupport() {
        return ((BdpTTWebSupportService) BdpManager.getInst().getService(BdpTTWebSupportService.class)).isFeatureSupport(9);
    }

    public final boolean isMatchDeviceScoreLimit() {
        if (MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_DEVICE_SCORES}).optDouble("overall", -1.0d) >= TTVideoPrerenderConfig.INSTANCE.getBean().getMinSurfaceCreationDeviceScore()) {
            return true;
        }
        return false;
    }

    public final boolean isTurnOn() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTurnOn, config = ");
        sb.append(settingJson);
        BdpLogger.i("TTVideoPreCreateSurface", StringBuilderCache.release(sb));
        if (settingJson == null) {
            return false;
        }
        return settingJson.optBoolean("enable_pre_create_surface", false);
    }

    public final boolean isBlackScreenIssueResolved() {
        long updateVersionInt = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt();
        long jOptLong = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optLong("min_black_screen_issue_resolved_version", 3440000L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBlackScreenIssueResolved, baseBundleVersionInt = ");
        sb.append(updateVersionInt);
        sb.append(", config = ");
        sb.append(jOptLong);
        BdpLogger.i("TTVideoPreCreateSurface", StringBuilderCache.release(sb));
        if (updateVersionInt >= jOptLong) {
            return true;
        }
        return false;
    }

    public final boolean isSupportSoVersion() {
        try {
            String loadSoVersionCode = C483300Iqb.b.getLoadSoVersionCode();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(loadSoVersionCode);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                long j = 1000;
                long j2 = (jLongValue % 10000000) / j;
                long j3 = jLongValue % j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isSupportSoVersion, ");
                sb.append(loadSoVersionCode);
                sb.append(", ");
                sb.append(jLongValue);
                sb.append(", ");
                sb.append(j2);
                sb.append(", ");
                sb.append(j3);
                BdpLogger.d("TTVideoPreCreateSurface", StringBuilderCache.release(sb));
                if (j2 == 64) {
                    if (j3 >= 404) {
                        return true;
                    }
                } else if (j2 > 64) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.vi.pre49.ttv22", "issupsove", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.d("TTVideoPreCreateSurface", "isSupportSoVersion, error", th);
            return false;
        }
    }

    public final boolean isPluginId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return StringsKt__StringsJVMKt.startsWith$default(id, "pre_create_surface_id_", false, 2, null);
    }

    public final String getPluginId(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre_create_surface_id_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final Integer getRequestId(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (!StringsKt__StringsJVMKt.startsWith$default(pluginId, "pre_create_surface_id_", false, 2, null)) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.removePrefix(pluginId, (CharSequence) "pre_create_surface_id_"));
    }
}
