package com.ss.android.ugc.aweme.video.simkit;

import X.C00FY;
import X.C20048913Pw;
import X.C2397761Imx;
import X.C357401Kf;
import X.C358401Kp;
import X.C385001Uv;
import X.C687002fR;
import X.InterfaceC20089313cG;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.ProxyOkhttpClientLancet;
import com.ss.android.ugc.aweme.player.ab.abs.TeenPlayerEnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PlayerGlobalConfigImpl implements PlayerGlobalConfig {
    public static volatile boolean autoAudioFocus = true;
    public static int isEnableSurfaceLifeCycleExpCachedVal = -1;
    public static boolean sForceHttps;
    public Boolean isHuaweiDevice;

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ String getPredictLabelResult() {
        return PlayerGlobalConfig.CC.$default$getPredictLabelResult(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isPowerModeHandlerEnable() {
        return PlayerGlobalConfig.CC.$default$isPowerModeHandlerEnable(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isPrepareAhead() {
        return PlayerGlobalConfig.CC.$default$isPrepareAhead(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean getAutoAudioFocus() {
        return autoAudioFocus;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getBitrateSelectMode() {
        return C00FY.LIZ;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public Context context() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPlayerBackgroundSleepStrategy() {
        C357401Kf.LIZ.getClass();
        return C357401Kf.LIZIZ;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPreloadType() {
        return C687002fR.LIZIZ();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public InterfaceC20089313cG prepareConfig() {
        return PrepareConfig.getNormalConfig();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean forceHttps() {
        if (!ProxyOkhttpClientLancet.sForceHttps && !sForceHttps) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPlayerFramesWait() {
        return ABManager.getInstance().getIntValue(true, "player_framews_wait", 31744, 1);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getRenderType() {
        return ABManager.getInstance().getIntValue(true, "ttplayer_render_type", 31744, 0);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isAsyncInit() {
        return ABManager.getInstance().getBooleanValue(true, "is_ttplayer_async_init", 31744, true);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isCallbackCompletionFix() {
        return ABManager.getInstance().getBooleanValue(true, "player_callback_completion_fix_experiment", 31744, true);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableBytevc1() {
        return ABManager.getInstance().getBooleanValue(true, "enable_h265", 31744, true);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableBytevc1BlackList() {
        return ABManager.getInstance().getBooleanValue(true, "enable_h265_black_list", 31744, false);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnablePlayerLogV2() {
        return ABManager.getInstance().getBooleanValue(true, "player_event_log_v2_open", 31744, true);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isMultiPlayer() {
        return ABManager.getInstance().getBooleanValue(true, "enable_multi_player", 31744, false);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isPrerenderSurfaceSlowSetFix() {
        return ABManager.getInstance().getBooleanValue(true, "player_prerender_surface_slow_set_fix", 31744, false);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseVideoTextureRenderer() {
        return ABManager.getInstance().getBooleanValue(true, "player_use_video_texture_renderer", 31744, false);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean shouldForceToKeepSurfaceBelowKITKAT() {
        return ABManager.getInstance().getBooleanValue(true, "should_force_to_keep_surface_below_kitkat", 31744, false);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public double getBitrateModelThreshold() {
        return ABManager.getInstance().getDoubleValue(true, "video_auto_model_threshold", 31744, -1.0d);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isDynamicBitrateEnable() {
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        videoBitRateABManager.getClass();
        if (C687002fR.LIZJ() && videoBitRateABManager.c) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableSurfaceLifeCycleNotification() {
        if (-1 == isEnableSurfaceLifeCycleExpCachedVal) {
            isEnableSurfaceLifeCycleExpCachedVal = ABManager.getInstance().getIntValue(false, "surface_lifecycle_notification_enabled", 31744, 0);
        }
        if (1 != isEnableSurfaceLifeCycleExpCachedVal) {
            return false;
        }
        return true;
    }

    public boolean isSurfaceControlClearSurface() {
        if (ABManager.getInstance().getIntValue(true, "player_enable_surfacecontrol_clearsurface", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public PlayerConfig.Type getPlayerType() {
        if (C20048913Pw.LIZ() != null) {
            return PlayerConfig.Type.TT;
        }
        if (ABManager.getInstance().getIntValue(true, "player_type", 31744, 0) == 6) {
            return PlayerConfig.Type.TT_HARDWARE;
        }
        return PlayerConfig.Type.TT;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseSurfaceControl() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || Build.VERSION.SDK_INT < 29 || ABManager.getInstance().getIntValue(true, "player_enable_surfacecontrol_surfaceview", 31744, 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseSurfaceView() {
        if (C358401Kp.LIZ()) {
            return false;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return TeenPlayerEnableSurfaceViewExp.LIZ();
        }
        if (Build.VERSION.SDK_INT < 24 || C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "player_enable_surface_surfaceview", "com/ss/android/ugc/aweme/player/ab/abs/PlayerAbEnableSurfaceViewExp", "ExpGroup1") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public void setForceHttps(boolean z) {
        sForceHttps = z;
    }

    private String getStackTrace(String str) {
        RuntimeException runtimeException = new RuntimeException("PlayerGlobalConfigImpl");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n\t");
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement);
            sb.append("\n\t");
        }
        return sb.toString();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public EffectInfo getVideoEffectInfo(String str) {
        boolean z;
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_EFFECT_DEGRADE() && !Cbof.LJI) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!Cbof.LJI && PlayerSettingCenter.isDisableColdBootEffect().booleanValue()) {
            SimRadar.keyScan("SimplifyPlayerImpl", "prepare: getVideoEffectInfo -> null by PlayerSettingCenter.isDisableColdBootEffect()", new Object[0]);
        } else {
            EffectInfo colorEffectSettings = C2397761Imx.LIZIZ.getColorEffectSettings();
            if (colorEffectSettings != null) {
                return colorEffectSettings;
            }
        }
        return SplashAdServices.LIZIZ().LIZJ(str);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isLongVideo(String str) {
        IAwemeService iAwemeServiceLJIJI;
        Aweme awemeById;
        if (TextUtils.isEmpty(str) || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null || (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) == null) {
            return false;
        }
        int awemeType = awemeById.getAwemeType();
        if (awemeType != 127 && awemeType != 128) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public void setAutoAudioFocus(boolean z) {
        autoAudioFocus = z;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAutoAudioFocus ");
            sb.append(z);
            PlayerLog.LIZIZ("setAutoAudioFocus", getStackTrace(StringBuilderCache.release(sb)));
        }
    }
}
