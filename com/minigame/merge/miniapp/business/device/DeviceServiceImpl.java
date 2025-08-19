package com.minigame.merge.miniapp.business.device;

import android.app.Activity;
import android.media.AudioManager;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
    public final int a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final DeviceServiceImpl$mScreenManager$1 e;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final int getDEFAULT_MAX_SCREEN_BRIGHTNESS() {
        return this.a;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
    public IScreenManager getScreenManager() {
        return this.e;
    }

    public final AudioManager getAudioManager() {
        return (AudioManager) this.c.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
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
                return Float.valueOf(Settings.System.getInt(getAppContext().getApplicationContext().getContentResolver(), "screen_brightness") / (((Number) this.b.getValue()).intValue() * 1.0f));
            } catch (Settings.SettingNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.dev.dev16", "gscrbri", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                return Float.valueOf(1.0f);
            }
        }
        return fValueOf;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
    public DataFetchResult<Float> getSystemVolume() {
        if (getAudioManager() != null && this.d.getValue() != null) {
            Intrinsics.checkNotNull(getAudioManager());
            float fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r1, 3) * 1.0f;
            Intrinsics.checkNotNull((Integer) this.d.getValue());
            return DataFetchResult.Companion.createOK(Float.valueOf(MathUtils.clamp(fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume / r0.intValue(), 0.0f, 1.0f)));
        }
        return DataFetchResult.Companion.createInternalError("Failed to get audio manager system service.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.minigame.merge.miniapp.business.device.DeviceServiceImpl$mScreenManager$1] */
    public DeviceServiceImpl(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = 255;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 207));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(appContext, 109));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 206));
        this.e = new IScreenManager() { // from class: com.minigame.merge.miniapp.business.device.DeviceServiceImpl$mScreenManager$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IScreenManager
            public final void setKeepScreenOnState(boolean z, SimpleOperateListener simpleOperateListener) {
                Intrinsics.checkNotNullParameter(simpleOperateListener, "simpleOperateListener");
                if (appContext.getAppInfo().isGame()) {
                    Activity currentActivity = this.getAppContext().getCurrentActivity();
                    if (currentActivity == null) {
                        simpleOperateListener.onCompleted(BaseOperateResult.Companion.createInternalError("activity is null"));
                        return;
                    } else {
                        BdpPool.runOnMain(new ALambdaS92S0210000_35(z, currentActivity, simpleOperateListener, 1));
                        return;
                    }
                }
                BdpPool.runOnMain(new ALambdaS92S0210000_35(appContext, z, simpleOperateListener, 2));
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
    public void scanCode(DeviceService.ScanCodeResultListener scanCodeResultListener) {
        Intrinsics.checkNotNullParameter(scanCodeResultListener, "scanCodeResultListener");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            scanCodeResultListener.onScanCancel();
        } else {
            BdpPool.runOnMain(new ALambdaS309S0300000_35((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class), currentActivity, scanCodeResultListener, 11));
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
    public BaseOperateResult setSystemVolume(float f) {
        try {
            if (getAudioManager() != null && ((Integer) this.d.getValue()) != null) {
                AudioManager audioManager = getAudioManager();
                Intrinsics.checkNotNull(audioManager);
                float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
                Intrinsics.checkNotNull((Integer) this.d.getValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager, 3, (int) (fClamp * r0.intValue()), 0);
                return BaseOperateResult.Companion.createOK();
            }
            return BaseOperateResult.Companion.createInternalError("Failed to get audio manager system service.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.dev.dev16", "sesysvo", "java/lang/Exception", ProfileManager.VERSION);
            return BaseOperateResult.Companion.createNativeException(e);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService
    public void setScreenBrightness(float f, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.runOnMain(new ALambdaS11S0200001_35(this, f, callback, 0));
    }
}
