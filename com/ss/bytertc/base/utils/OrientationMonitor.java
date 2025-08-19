package com.ss.bytertc.base.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.realx.base.ContextUtils;
import com.ss.bytertc.engine.UIDeviceOrientation;

/* loaded from: classes30.dex */
public class OrientationMonitor {
    public Context mContext = ContextUtils.getApplicationContext();
    public GravityOrientationDetector mGravitySensorListener;
    public long mNativeObj;

    /* renamed from: com_ss_bytertc_base_utils_OrientationMonitor_-116362827_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m1027xba6d25a2(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-116362827);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static native void nativeOnGravityOrientationChange(long j, int i);

    public int stopGravityRotationCheck() {
        Context context = this.mContext;
        if (context == null) {
            return -1;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager == null) {
            return -2;
        }
        GravityOrientationDetector gravityOrientationDetector = this.mGravitySensorListener;
        if (gravityOrientationDetector == null) {
            return -3;
        }
        sensorManager.unregisterListener(gravityOrientationDetector);
        return 0;
    }

    public int startGravityRotationCheck() {
        Context context = this.mContext;
        if (context == null) {
            this.mContext = ContextUtils.getApplicationContext();
            return -1;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager == null) {
            return -2;
        }
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 9);
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor == null) {
            return -3;
        }
        if (this.mGravitySensorListener == null) {
            this.mGravitySensorListener = new GravityOrientationDetector();
        }
        m1027xba6d25a2(sensorManager, this.mGravitySensorListener, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 2);
        return 0;
    }

    public int getUIOrientation() {
        Context context = this.mContext;
        if (context == null) {
            this.mContext = ContextUtils.getApplicationContext();
            return -1;
        }
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    return UIDeviceOrientation.Portrait.value();
                }
                return UIDeviceOrientation.LandscapeLeft.value();
            }
            return UIDeviceOrientation.PortraitUpsidedown.value();
        }
        return UIDeviceOrientation.LandscapeRight.value();
    }

    public class GravityOrientationDetector implements SensorEventListener {
        public int mGravityOrientation = UIDeviceOrientation.Portrait.value();

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public GravityOrientationDetector() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int iValue;
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float fAbs = Math.abs(f);
            float fAbs2 = Math.abs(f2);
            if (Math.abs(fAbs - fAbs2) < 6.0d) {
                return;
            }
            if (fAbs >= fAbs2) {
                if (f >= 0.0f) {
                    iValue = UIDeviceOrientation.LandscapeRight.value();
                } else {
                    iValue = UIDeviceOrientation.LandscapeLeft.value();
                }
            } else if (f2 >= 0.0f) {
                iValue = UIDeviceOrientation.Portrait.value();
            } else {
                iValue = UIDeviceOrientation.PortraitUpsidedown.value();
            }
            if (iValue != this.mGravityOrientation) {
                this.mGravityOrientation = iValue;
                OrientationMonitor.nativeOnGravityOrientationChange(OrientationMonitor.this.mNativeObj, iValue);
            }
        }
    }

    public OrientationMonitor(long j) {
        this.mNativeObj = j;
    }
}
