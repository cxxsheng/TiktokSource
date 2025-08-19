package com.bytedance.bpea.entry.api.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public final class SensorEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Handler handler, Cert cert) {
        return Companion.registerListener(sensorManager, sensorEventListener, sensor, i, i2, handler, cert);
    }

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Cert cert) {
        return Companion.registerListener(sensorManager, sensorEventListener, sensor, i, i2, cert);
    }

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler, Cert cert) {
        return Companion.registerListener(sensorManager, sensorEventListener, sensor, i, handler, cert);
    }

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Cert cert) {
        return Companion.registerListener(sensorManager, sensorEventListener, sensor, i, cert);
    }

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, int i2, Cert cert) {
        return Companion.registerListener(sensorManager, sensorListener, i, i2, cert);
    }

    @JvmStatic
    public static final boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, Cert cert) {
        return Companion.registerListener(sensorManager, sensorListener, i, cert);
    }

    @JvmStatic
    public static final void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, Cert cert) {
        Companion.unregisterListener(sensorManager, sensorEventListener, sensor, cert);
    }

    @JvmStatic
    public static final void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Cert cert) {
        Companion.unregisterListener(sensorManager, sensorEventListener, cert);
    }

    @JvmStatic
    public static final void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, int i, Cert cert) {
        Companion.unregisterListener(sensorManager, sensorListener, i, cert);
    }

    @JvmStatic
    public static final void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, Cert cert) {
        Companion.unregisterListener(sensorManager, sensorListener, cert);
    }

    public static final class Companion {
        /* renamed from: com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_-1684512939_android_hardware_SensorManager_registerListener, reason: not valid java name */
        public static boolean m389xec22b9d3(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Handler handler) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, i2, handler);
            }
            Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), Integer.valueOf(i2), handler};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, i2, handler);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;IILandroid/os/Handler;)Z");
            extraInfo.setHashTokenValue(-1684512939);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, i2, handler);
        }

        /* renamed from: com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_-438009860_android_hardware_SensorManager_registerListener, reason: not valid java name */
        public static boolean m390x53b907df(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i);
            }
            Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
            extraInfo.setHashTokenValue(-438009860);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
        }

        public static boolean com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_1071709107_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, int i2) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorListener, i, i2);
            }
            Object[] objArr = {sensorListener, Integer.valueOf(i), Integer.valueOf(i2)};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorListener, i, i2);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorListener;II)Z");
            extraInfo.setHashTokenValue(1071709107);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorListener, i, i2);
        }

        public static boolean com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_1469831598_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorListener sensorListener, int i) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorListener, i);
            }
            Object[] objArr = {sensorListener, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorListener, i);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorListener;I)Z");
            extraInfo.setHashTokenValue(1469831598);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorListener, i);
        }

        public static boolean com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_2058166053_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, i2);
            }
            Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), Integer.valueOf(i2)};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, i2);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;II)Z");
            extraInfo.setHashTokenValue(2058166053);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, i2);
        }

        public static boolean com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_903212716_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
            if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
            }
            Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), handler};
            if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
            extraInfo.setHashTokenValue(903212716);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }

        @JvmStatic
        public final void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, Cert cert) {
            sensorManager.unregisterListener(sensorListener);
        }

        @JvmStatic
        public final void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Cert cert) {
            sensorManager.unregisterListener(sensorEventListener);
        }

        @JvmStatic
        public final void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, int i, Cert cert) {
            sensorManager.unregisterListener(sensorListener, i);
        }

        @JvmStatic
        public final void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, Cert cert) {
            sensorManager.unregisterListener(sensorEventListener, sensor);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, Cert cert) {
            return com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_1469831598_android_hardware_SensorManager_registerListener(sensorManager, sensorListener, i);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, int i2, Cert cert) {
            return com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_1071709107_android_hardware_SensorManager_registerListener(sensorManager, sensorListener, i, i2);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Cert cert) {
            return m390x53b907df(sensorManager, sensorEventListener, sensor, i);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler, Cert cert) {
            return com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_903212716_android_hardware_SensorManager_registerListener(sensorManager, sensorEventListener, sensor, i, handler);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Cert cert) {
            return com_bytedance_bpea_entry_api_sensor_SensorEntry$Companion_2058166053_android_hardware_SensorManager_registerListener(sensorManager, sensorEventListener, sensor, i, i2);
        }

        @JvmStatic
        public final boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Handler handler, Cert cert) {
            return m389xec22b9d3(sensorManager, sensorEventListener, sensor, i, i2, handler);
        }
    }
}
