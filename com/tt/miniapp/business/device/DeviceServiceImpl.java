package com.tt.miniapp.business.device;

import android.app.Activity;
import android.media.AudioManager;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.device.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS11S0200001_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS92S0210000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceServiceImpl extends DeviceService {
    public final int DEFAULT_MAX_SCREEN_BRIGHTNESS;
    public final Lazy audioManager$delegate;
    public final DeviceServiceImpl$mScreenManager$1 mScreenManager;
    public final Lazy maxMusicStreamVolume$delegate;
    public final Lazy maxScreenBrightness$delegate;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final int getDEFAULT_MAX_SCREEN_BRIGHTNESS() {
        return this.DEFAULT_MAX_SCREEN_BRIGHTNESS;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public IScreenManager getScreenManager() {
        return this.mScreenManager;
    }

    private final Integer getMaxMusicStreamVolume() {
        return (Integer) this.maxMusicStreamVolume$delegate.getValue();
    }

    private final int getMaxScreenBrightness() {
        return ((Number) this.maxScreenBrightness$delegate.getValue()).intValue();
    }

    public final AudioManager getAudioManager() {
        return (AudioManager) this.audioManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public Float getScreenBrightness() {
        Float fValueOf;
        Window window;
        WindowManager.LayoutParams attributes;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            fValueOf = Float.valueOf(attributes.screenBrightness);
        } else {
            fValueOf = null;
        }
        if (fValueOf != null && fValueOf.floatValue() < 0.0f) {
            try {
                return Float.valueOf(Settings.System.getInt(getAppContext().getApplicationContext().getContentResolver(), "screen_brightness") / (getMaxScreenBrightness() * 1.0f));
            } catch (Settings.SettingNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.dev.dev16", "gscrbri", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                return Float.valueOf(1.0f);
            }
        }
        return fValueOf;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public DataFetchResult<Float> getSystemVolume() {
        if (getAudioManager() != null && getMaxMusicStreamVolume() != null) {
            Intrinsics.checkNotNull(getAudioManager());
            Intrinsics.checkNotNull(getMaxMusicStreamVolume());
            float fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r1, 3) * 1.0f) / r0.intValue();
            NumberFormat numberFormat = NumberFormat.getInstance();
            numberFormat.setMaximumFractionDigits(1);
            String str = numberFormat.format(Float.valueOf(fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume));
            Intrinsics.checkNotNullExpressionValue(str, "numberFormat.format(volume)");
            return DataFetchResult.Companion.createOK(Float.valueOf(MathUtils.clamp(Float.parseFloat(str), 0.0f, 1.0f)));
        }
        return DataFetchResult.Companion.createInternalError("Failed to get audio manager system service.");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public void scanCode(DeviceService.ScanCodeResultListener scanCodeResultListener) {
        Intrinsics.checkNotNullParameter(scanCodeResultListener, "scanCodeResultListener");
        BdpPool.runOnMain(new ALambdaS309S0300000_35((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class), this, scanCodeResultListener, 29));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tt.miniapp.business.device.DeviceServiceImpl$mScreenManager$1] */
    public DeviceServiceImpl(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.DEFAULT_MAX_SCREEN_BRIGHTNESS = 255;
        this.maxScreenBrightness$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 404));
        this.audioManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(appContext, 135));
        this.maxMusicStreamVolume$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 403));
        this.mScreenManager = new IScreenManager() { // from class: com.tt.miniapp.business.device.DeviceServiceImpl$mScreenManager$1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.IScreenManager
            public void setKeepScreenOnState(boolean z, SimpleOperateListener simpleOperateListener) {
                Intrinsics.checkNotNullParameter(simpleOperateListener, "simpleOperateListener");
                BdpPool.runOnMain(new ALambdaS92S0210000_35(appContext, z, simpleOperateListener, 4));
            }
        };
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public BaseOperateResult setSystemVolume(float f) {
        try {
            if (getAudioManager() != null && getMaxMusicStreamVolume() != null) {
                AudioManager audioManager = getAudioManager();
                Intrinsics.checkNotNull(audioManager);
                float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
                Intrinsics.checkNotNull(getMaxMusicStreamVolume());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager, 3, (int) (fClamp * r0.intValue()), 0);
                return BaseOperateResult.Companion.createOK();
            }
            return BaseOperateResult.Companion.createInternalError("Failed to get audio manager system service.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.dev.dev16", "sesysvo", "java/lang/Exception", ProfileManager.VERSION);
            return BaseOperateResult.Companion.createNativeException(e);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService
    public void setScreenBrightness(float f, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.runOnMain(new ALambdaS11S0200001_35(this, f, callback, 1));
    }
}
