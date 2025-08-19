package com.ss.android.ugc.aweme.performance.brightness;

import X.C1571000qsJ;
import X.C200006137h;
import X.C459720Htf;
import X.C704300RdB;
import android.app.Application;
import android.content.ContentResolver;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.tools.monitor.battery.AVBatteryManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class BrightnessEnhance {
    public static String LIZ;
    public static float LIZIZ = -1.0f;
    public static float LIZJ = -1.0f;
    public static C1571000qsJ LIZLLL;

    public static C200006137h LIZ(int i, String str) throws Settings.SettingNotFoundException {
        int i2;
        ContentResolver contentResolver;
        float f;
        C200006137h c200006137h = new C200006137h();
        c200006137h.LIZ(BrightnessKt.LJ(), "screen_max_brightness");
        c200006137h.LIZ(i / BrightnessKt.LJ(), "brightness_ratio");
        c200006137h.LIZ(LIZJ, "sensor_brightness");
        Application context = C704300RdB.LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int i3 = Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode");
            i2 = 1;
            if (i3 != 1) {
                i2 = 0;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.pe.bri8", "gautbri", "java/lang/Throwable", ProfileManager.VERSION);
            i2 = -1;
        }
        c200006137h.LIZIZ("is_auto_brightness", i2);
        Application applicationLIZIZ = C704300RdB.LIZIZ();
        if (applicationLIZIZ == null) {
            contentResolver = null;
        } else {
            try {
                contentResolver = applicationLIZIZ.getContentResolver();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.pe.bri8", "getScreenBrightnessFloat", "java/lang/Exception", ProfileManager.VERSION);
                f = -1.0f;
            }
        }
        f = Settings.System.getFloat(contentResolver, "screen_brightness_float");
        c200006137h.LIZ(f, "brightness_float");
        c200006137h.LIZIZ("is_night_mode", TiktokSkinHelper.isNightMode() ? 1 : 0);
        if (str != null) {
            c200006137h.LIZJ(Scene.SCENE_SERVICE, str);
        }
        C459720Htf c459720HtfLIZ = new AVBatteryManager(C704300RdB.LIZIZ()).LIZ();
        c200006137h.LIZIZ("battery", c459720HtfLIZ.LIZIZ);
        c200006137h.LIZ((float) c459720HtfLIZ.LIZ, "battery_temp");
        c200006137h.LIZIZ("battery_status", c459720HtfLIZ.LIZJ);
        return c200006137h;
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, String str, float f) {
        LIZ = str;
        float fLJ = f / BrightnessKt.LJ();
        if (fLJ < 0.0f) {
            fLJ = -1.0f;
        } else if (fLJ >= 1.0f) {
            fLJ = 1.0f;
        }
        LIZIZ = fLJ;
        Window window = fragmentActivity.getWindow();
        WindowManager.LayoutParams attributes = fragmentActivity.getWindow().getAttributes();
        attributes.screenBrightness = LIZIZ;
        window.setAttributes(attributes);
        ((StrategyConfig) BrightnessEnhanceConfig.LIZIZ.getValue()).isToastEnhance();
    }

    public static void LIZJ(FragmentActivity fragmentActivity, Long l, Function1 onGetBrightness) {
        Intrinsics.checkNotNullParameter(onGetBrightness, "onGetBrightness");
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(onGetBrightness, (Function1<? super Boolean, Unit>) 234);
        float f = LIZJ;
        if (f > 0.0f) {
            aLambdaS885S0100000_1.invoke(Float.valueOf(f));
            return;
        }
        int lightSensorSampling = ((StrategyConfig) BrightnessEnhanceConfig.LIZIZ.getValue()).getLightSensorSampling();
        if (lightSensorSampling <= 0) {
            LIZJ = -8.0f;
            aLambdaS885S0100000_1.invoke(Float.valueOf(-8.0f));
            return;
        }
        C1571000qsJ c1571000qsJ = LIZLLL;
        if (c1571000qsJ != null) {
            c1571000qsJ.LIZ(new Function1<Float, Unit>() { // from class: com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance$realStartAndGetSensorLight$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f2) {
                    aLambdaS885S0100000_1.invoke(Float.valueOf(f2.floatValue()));
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            try {
                Object systemService = fragmentActivity.getSystemService("sensor");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                SensorManager sensorManager = (SensorManager) systemService;
                try {
                    Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 5);
                    if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
                        Intrinsics.checkNotNull(sensorManager);
                        C1571000qsJ c1571000qsJ2 = new C1571000qsJ(fragmentActivity, sensorManager, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, lightSensorSampling, l, AFLambdaS398S0000000_40.get$arr$(94));
                        LIZLLL = c1571000qsJ2;
                        c1571000qsJ2.LIZ(new Function1<Float, Unit>() { // from class: com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance$realStartAndGetSensorLight$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Float f2) {
                                aLambdaS885S0100000_1.invoke(Float.valueOf(f2.floatValue()));
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.bri6.BrightnessEnhance", "realStartAndGetSensorLight", "java/lang/Throwable", ProfileManager.VERSION);
                    LIZJ = -5.0f;
                    aLambdaS885S0100000_1.invoke(Float.valueOf(-5.0f));
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            LIZJ = -5.0f;
            aLambdaS885S0100000_1.invoke(Float.valueOf(-5.0f));
            return;
        }
        LIZJ = -7.0f;
        aLambdaS885S0100000_1.invoke(Float.valueOf(-7.0f));
    }
}
