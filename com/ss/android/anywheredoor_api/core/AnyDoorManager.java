package com.ss.android.anywheredoor_api.core;

import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.anywheredoor_api.core.AnyDoorManager;
import com.ss.android.anywheredoor_api.depend.IAnyDoorDepend;
import com.ss.android.anywheredoor_api.service.IAnyDoorService;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AnyDoorManager {
    public static final AnyDoorManager INSTANCE = new AnyDoorManager();
    public static IAnyDoorDepend LIZ;
    public static IAnyDoorService LIZIZ;

    public final IAnyDoorService getAnyDoorService() {
        IAnyDoorService iAnyDoorService = LIZIZ;
        if (iAnyDoorService != null) {
            return iAnyDoorService;
        }
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.anywheredoor.core.AnyDoorServiceImpl").getDeclaredMethod("inst", new Class[0]);
            declaredMethod.setAccessible(true);
            LIZIZ = (IAnyDoorService) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.anywheredoor_api.co.AnyDoorManager", "getAnyDoorService", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return LIZIZ;
    }

    public final void init(IAnyDoorDepend outDepend) {
        Intrinsics.checkNotNullParameter(outDepend, "outDepend");
        IAnyDoorService anyDoorService = getAnyDoorService();
        if (anyDoorService == null) {
            return;
        }
        final Context context = outDepend.getContext();
        if (!(context instanceof Application)) {
            return;
        }
        if (anyDoorService.LIZLLL() != null) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacksLIZLLL = anyDoorService.LIZLLL();
            Intrinsics.checkNotNull(activityLifecycleCallbacksLIZLLL);
            ((Application) context).registerActivityLifecycleCallbacks(activityLifecycleCallbacksLIZLLL);
        }
        LIZ = outDepend;
        new SensorEventListener(context) { // from class: X.0izh
            public final Context a;

            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i) {
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = context;
                Object systemService = context.getSystemService("sensor");
                if (systemService != null) {
                    SensorManager sensorManager = (SensorManager) systemService;
                    Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1);
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                        Object[] objArr = {this, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 3};
                        if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                            extraInfo.setHashTokenValue(-818623948);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                                return;
                            }
                        }
                    }
                    sensorManager.registerListener(this, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 3);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.hardware.SensorManager");
            }

            @Override // android.hardware.SensorEventListener
            public final void onSensorChanged(SensorEvent sensorEvent) {
                Sensor sensor;
                AnyDoorManager anyDoorManager;
                IAnyDoorService anyDoorService2;
                IAnyDoorService anyDoorService3;
                if (sensorEvent != null && (sensor = sensorEvent.sensor) != null && sensor.getType() == 1) {
                    float[] fArr = sensorEvent.values;
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    if (((float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3))) > 15.0f && (anyDoorService2 = (anyDoorManager = AnyDoorManager.INSTANCE).getAnyDoorService()) != null && anyDoorService2.LJFF() && (anyDoorService3 = anyDoorManager.getAnyDoorService()) != null) {
                        anyDoorService3.switchEnable(this.a, true);
                    }
                }
            }
        };
        anyDoorService.preLoad();
        anyDoorService.LJ();
        anyDoorService.LIZJ();
    }
}
