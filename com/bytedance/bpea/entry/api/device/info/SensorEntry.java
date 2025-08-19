package com.bytedance.bpea.entry.api.device.info;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS155S0101000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SensorEntry {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final Sensor getDefaultSensorUnsafe(SensorManager sensorManager, int i, Cert cert) {
            return (Sensor) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_sensorManager_getDefaultSensor", 100703), new ALambdaS155S0101000_10(sensorManager, i, 2));
        }

        public final List<Sensor> getDynamicSensorList(SensorManager sensorManager, int i, Cert cert) {
            try {
                return SensorEntry.Companion.getDynamicSensorListUnsafe(sensorManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SensorEntry$Companion", "getDynamicSensorList", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        public final List<Sensor> getDynamicSensorListUnsafe(final SensorManager sensorManager, final int i, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_sensorManager_getDynamicSensorList", 100704), new Function0<List<Sensor>>() { // from class: com.bytedance.bpea.entry.api.device.info.SensorEntry$Companion$getDynamicSensorListUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static List com_bytedance_bpea_entry_api_device_info_SensorEntry$Companion$getDynamicSensorListUnsafe$1_293287855_android_hardware_SensorManager_getDynamicSensorList(SensorManager sensorManager2, int i2) {
                    if (HeliosOptimize.shouldSkip(100704, sensorManager2)) {
                        return sensorManager2.getDynamicSensorList(i2);
                    }
                    Object[] objArr = {Integer.valueOf(i2)};
                    if (HeliosOptimize.shouldSkip(100704, sensorManager2, objArr)) {
                        return sensorManager2.getDynamicSensorList(i2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
                    extraInfo.setHashTokenValue(293287855);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100704, "android/hardware/SensorManager", "getDynamicSensorList", sensorManager2, objArr, "java.util.List", extraInfo);
                    return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : sensorManager2.getDynamicSensorList(i2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<Sensor> invoke() {
                    return com_bytedance_bpea_entry_api_device_info_SensorEntry$Companion$getDynamicSensorListUnsafe$1_293287855_android_hardware_SensorManager_getDynamicSensorList(sensorManager, i);
                }
            });
        }

        public final List<Sensor> getSensorList(SensorManager sensorManager, int i, Cert cert) {
            try {
                return SensorEntry.Companion.getSensorListUnsafe(sensorManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SensorEntry$Companion", "getSensorList", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        public final List<Sensor> getSensorListUnsafe(SensorManager sensorManager, int i, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_sensorManager_getSensorList", 100702), new ALambdaS155S0101000_10(sensorManager, i, 3));
        }

        public final Sensor getDefaultSensor(SensorManager sensorManager, int i, Cert cert) {
            try {
                return SensorEntry.Companion.getDefaultSensorUnsafe(sensorManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SensorEntry$Companion", "getDefaultSensor", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        public final Sensor getDefaultSensor(SensorManager sensorManager, int i, boolean z, Cert cert) {
            try {
                return SensorEntry.Companion.getDefaultSensorUnsafe(sensorManager, i, z, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SensorEntry$Companion", "getDefaultSensor", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        public final Sensor getDefaultSensorUnsafe(final SensorManager sensorManager, final int i, final boolean z, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_sensorManager_getDefaultSensor", 100703), new Function0<Sensor>() { // from class: com.bytedance.bpea.entry.api.device.info.SensorEntry$Companion$getDefaultSensorUnsafe$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_device_info_SensorEntry$Companion$getDefaultSensorUnsafe$2_-2005487673_android_hardware_SensorManager_getDefaultSensor, reason: not valid java name */
                public static Sensor m385x1e00b843(SensorManager sensorManager2, int i2, boolean z2) {
                    if (HeliosOptimize.shouldSkip(100703, sensorManager2)) {
                        return sensorManager2.getDefaultSensor(i2, z2);
                    }
                    Object[] objArr = {Integer.valueOf(i2), Boolean.valueOf(z2)};
                    if (HeliosOptimize.shouldSkip(100703, sensorManager2, objArr)) {
                        return sensorManager2.getDefaultSensor(i2, z2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(IZ)Landroid/hardware/Sensor;");
                    extraInfo.setHashTokenValue(-2005487673);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100703, "android/hardware/SensorManager", "getDefaultSensor", sensorManager2, objArr, "android.hardware.Sensor", extraInfo);
                    return resultPreInvoke.isIntercept() ? (Sensor) resultPreInvoke.getReturnValue() : sensorManager2.getDefaultSensor(i2, z2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Sensor invoke() {
                    Sensor sensorM385x1e00b843 = m385x1e00b843(sensorManager, i, z);
                    Intrinsics.checkExpressionValueIsNotNull(sensorM385x1e00b843, "getDefaultSensor(type, wakeup)");
                    return sensorM385x1e00b843;
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…pe, wakeup)\n            }");
            return (Sensor) objCheckAndCall;
        }
    }
}
