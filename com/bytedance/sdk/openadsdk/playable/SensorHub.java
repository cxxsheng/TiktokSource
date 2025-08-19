package com.bytedance.sdk.openadsdk.playable;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes40.dex */
public class SensorHub {
    public static ActionProxy mActionProxy;
    public static SensorManager sSensorManager;
    public static Vibrator vibrator;
    public static final float[] accelerometerReading = new float[3];
    public static final float[] magnetometerReading = new float[3];
    public static final float[] rotationMatrix = new float[9];
    public static final float[] orientationAngles = new float[3];

    /* renamed from: com_bytedance_sdk_openadsdk_playable_SensorHub_-1782488051_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m634xc9fd9964(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-1782488051);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    /* renamed from: com_bytedance_sdk_openadsdk_playable_SensorHub_-244032165_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m635x58d38e7d(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-244032165);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    /* renamed from: com_bytedance_sdk_openadsdk_playable_SensorHub_-554945577_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m636xcb6b41b9(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-554945577);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static boolean com_bytedance_sdk_openadsdk_playable_SensorHub_1601077951_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(1601077951);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static int getInterval(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 2;
    }

    public static void shakeInvalidate(Context context) {
    }

    public static void shakeResume(Context context) {
    }

    public static void setActionProxy(ActionProxy actionProxy) {
        mActionProxy = actionProxy;
    }

    public static void shakePause(Context context) {
        shakeStop(context);
    }

    public static void shakeStop(Context context) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null) {
            vibratorManager.cancel();
        }
    }

    public static boolean supportsHaptics(Context context) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null) {
            return vibratorManager.hasVibrator();
        }
        return false;
    }

    public static SensorManager getSensorManager(Context context) {
        if (sSensorManager == null) {
            synchronized (SensorHub.class) {
                if (sSensorManager == null) {
                    sSensorManager = (SensorManager) context.getSystemService("sensor");
                }
            }
        }
        return sSensorManager;
    }

    public static Vibrator getVibratorManager(Context context) {
        if (vibrator == null) {
            synchronized (SensorHub.class) {
                if (vibrator == null) {
                    vibrator = (Vibrator) context.getSystemService("vibrator");
                }
            }
        }
        return vibrator;
    }

    public static void vibratorLongInner(Context context) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null && vibratorManager.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 29) {
                vibratorManager.vibrate(VibrationEffect.createOneShot(50L, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE));
            } else {
                vibratorManager.vibrate(50L);
            }
        }
    }

    public static void vibratorShortInner(Context context) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null && vibratorManager.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 29) {
                vibratorManager.vibrate(VibrationEffect.createPredefined(0));
            } else {
                vibratorManager.vibrate(30L);
            }
        }
    }

    public static void playWithInnerType(Context context, int i) {
        if (i == 7) {
            vibratorLongInner(context);
        } else {
            vibratorShortInner(context);
        }
    }

    public static void shake(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }

    public static void playTransientWithIntensity(Context context, int i) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null && vibratorManager.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibratorManager.vibrate(VibrationEffect.createOneShot(45L, i));
            } else {
                vibratorManager.vibrate(45L);
            }
        }
    }

    public static void stopListen(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener != null && context != null) {
            try {
                getSensorManager(context).unregisterListener(sensorEventListener);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.SensorHub", "stopListen", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("SensorHub", "stopListen error", th);
            }
        }
    }

    public static void playContinuousWithDuration(Context context, long j, int i) {
        Vibrator vibratorManager = getVibratorManager(context);
        if (vibratorManager != null && vibratorManager.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibratorManager.vibrate(VibrationEffect.createWaveform(new long[]{1, j}, new int[]{0, i}, -1));
            } else {
                vibratorManager.vibrate(j);
            }
        }
    }

    public static void startListenAccelerometer(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                ActionProxy actionProxy = mActionProxy;
                if (actionProxy != null && actionProxy.shouldInterceptSensor()) {
                    mActionProxy.startSensorListen(context, sensorEventListener, 1, getInterval(i));
                } else {
                    SensorManager sensorManager = getSensorManager(context);
                    m636xcb6b41b9(sensorManager, sensorEventListener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1), getInterval(i));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.SensorHub", "startListenAccelerometer", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("SensorHub", "startListenAccelerometer error", th);
            }
        }
    }

    public static void startListenGyroscope(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                ActionProxy actionProxy = mActionProxy;
                if (actionProxy != null && actionProxy.shouldInterceptSensor()) {
                    mActionProxy.startSensorListen(context, sensorEventListener, 4, getInterval(i));
                } else {
                    SensorManager sensorManager = getSensorManager(context);
                    m634xc9fd9964(sensorManager, sensorEventListener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 4), getInterval(i));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.SensorHub", "startListenGyroscope", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("SensorHub", "startListenGyroscope error", th);
            }
        }
    }

    public static void startListenLinearAcceleration(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                ActionProxy actionProxy = mActionProxy;
                if (actionProxy != null && actionProxy.shouldInterceptSensor()) {
                    mActionProxy.startSensorListen(context, sensorEventListener, 10, getInterval(i));
                } else {
                    SensorManager sensorManager = getSensorManager(context);
                    com_bytedance_sdk_openadsdk_playable_SensorHub_1601077951_android_hardware_SensorManager_registerListener(sensorManager, sensorEventListener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 10), getInterval(i));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.SensorHub", "startListenLinearAcceleration", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("SensorHub", "startListenLinearAcceleration error", th);
            }
        }
    }

    public static void startListenRotationVector(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                ActionProxy actionProxy = mActionProxy;
                if (actionProxy != null && actionProxy.shouldInterceptSensor()) {
                    mActionProxy.startSensorListen(context, sensorEventListener, 1, getInterval(i));
                    mActionProxy.startSensorListen(context, sensorEventListener, 2, getInterval(i));
                } else {
                    SensorManager sensorManager = getSensorManager(context);
                    m635x58d38e7d(sensorManager, sensorEventListener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1), getInterval(i));
                    m635x58d38e7d(sensorManager, sensorEventListener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 2), getInterval(i));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.SensorHub", "startListenRotationVector", "java/lang/Throwable", ProfileManager.VERSION);
                PlayableLog.e("SensorHub", "startListenRotationVector err", th);
            }
        }
    }
}
