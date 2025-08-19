package com.tt.miniapp.senser;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GyroscopeManager implements SensorEventListener {
    public static final Companion Companion = new Companion();
    public final BdpAppContext bdpAppContext;
    public int interval;
    public volatile boolean mCurrentOpen;
    public volatile boolean mFirst;
    public final List<ISensorManager.GyroscopeListener> mGyroscopeListenerList;
    public final ISensorManager.GyroscopeResult mGyroscopeRes;
    public Sensor mGyroscopeSensor;
    public long mLastUpdateTime;
    public final Lazy mMiniAppStatusService$delegate;
    public final ISensorManager.GyroscopeResult mOrientationRes;
    public Sensor mRotationSensor;
    public SensorManager mSensorManager;
    public volatile boolean mStopListenWhenBackground;

    public static final class Companion {
    }

    /* renamed from: com_tt_miniapp_senser_GyroscopeManager_-514731377_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m1067x2b0cac06(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-514731377);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    private final void close() {
        synchronized (this) {
            stopListen();
            this.mCurrentOpen = false;
            this.mFirst = true;
        }
    }

    private final ForeBackgroundService getMMiniAppStatusService() {
        return (ForeBackgroundService) this.mMiniAppStatusService$delegate.getValue();
    }

    public final void stopListen() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager == null) {
            return;
        }
        sensorManager.unregisterListener(this);
    }

    private final void open() {
        if (this.mCurrentOpen) {
            return;
        }
        synchronized (this) {
            this.mCurrentOpen = startListen();
        }
    }

    public final boolean startListen() {
        SensorManager sensorManager;
        SensorManager sensorManager2 = (SensorManager) this.bdpAppContext.getApplicationContext().getSystemService("sensor");
        if (sensorManager2 == null) {
            return false;
        }
        IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) service;
        this.mRotationSensor = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager2, 15, "bpea-miniapp_gyroscopemanager_startlisten_game_rotation_vector");
        Sensor defaultSensor = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager2, 4, "bpea-miniapp_gyroscopemanager_startlisten_type_gyroscope");
        this.mGyroscopeSensor = defaultSensor;
        this.mSensorManager = sensorManager2;
        if (this.mRotationSensor == null || defaultSensor == null) {
            return false;
        }
        if (getMMiniAppStatusService().isBackground()) {
            this.mStopListenWhenBackground = true;
            return true;
        }
        SensorManager sensorManager3 = this.mSensorManager;
        if (sensorManager3 == null || !m1067x2b0cac06(sensorManager3, this, this.mRotationSensor, 1) || (sensorManager = this.mSensorManager) == null || !m1067x2b0cac06(sensorManager, this, this.mGyroscopeSensor, 1)) {
            return false;
        }
        return true;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final boolean registerGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
        if (gyroscopeListener == null) {
            return false;
        }
        if (this.mGyroscopeListenerList.size() == 0 || !this.mCurrentOpen) {
            open();
        }
        this.mGyroscopeListenerList.add(gyroscopeListener);
        return this.mCurrentOpen;
    }

    public final void unregisterGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
        if (gyroscopeListener == null) {
            return;
        }
        this.mGyroscopeListenerList.remove(gyroscopeListener);
        if (this.mGyroscopeListenerList.size() == 0) {
            close();
        }
    }

    public GyroscopeManager(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
        this.mFirst = true;
        this.mOrientationRes = new ISensorManager.GyroscopeResult();
        this.mGyroscopeRes = new ISensorManager.GyroscopeResult();
        this.interval = CameraPositionSearchWaitTime.DEFAULT;
        this.mLastUpdateTime = -1L;
        this.mGyroscopeListenerList = new CopyOnWriteArrayList();
        this.mMiniAppStatusService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 433));
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        boolean z;
        int i;
        if (sensorEvent == null) {
            return;
        }
        Sensor sensor = sensorEvent.sensor;
        if (sensor != null && sensor.getType() == 15) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float[] fArr = sensorEvent.values;
            sendOrientationData(fArr[0], fArr[1], fArr[2], fArr[3], sensorEvent.timestamp);
        } else {
            Sensor sensor2 = sensorEvent.sensor;
            if (sensor2 != null && sensor2.getType() == 4) {
                float[] fArr2 = sensorEvent.values;
                sendGyroscopeData(fArr2[0], fArr2[1], fArr2[2], sensorEvent.timestamp);
            }
        }
        if (this.mFirst) {
            this.mFirst = false;
            return;
        }
        if (System.currentTimeMillis() - this.mLastUpdateTime < this.interval) {
            return;
        }
        this.mLastUpdateTime = System.currentTimeMillis();
        for (ISensorManager.GyroscopeListener gyroscopeListener : this.mGyroscopeListenerList) {
            if (this.mGyroscopeRes.getTime() != 0.0d && this.mOrientationRes.getTime() != 0.0d) {
                i = 0;
            } else {
                i = -1;
            }
            ISensorManager.GyroscopeResult gyroscopeResult = new ISensorManager.GyroscopeResult();
            gyroscopeResult.setX(this.mGyroscopeRes.getX());
            gyroscopeResult.setY(this.mGyroscopeRes.getY());
            gyroscopeResult.setZ(this.mGyroscopeRes.getZ());
            gyroscopeResult.setRoll(this.mOrientationRes.getRoll());
            gyroscopeResult.setPitch(this.mOrientationRes.getPitch());
            gyroscopeResult.setYaw(this.mOrientationRes.getYaw());
            gyroscopeResult.setTime(this.mOrientationRes.getTime());
            gyroscopeListener.onGyroscopeDataChange(gyroscopeResult, i);
        }
    }

    private final void sendGyroscopeData(float f, float f2, float f3, long j) {
        this.mGyroscopeRes.setX(f);
        this.mGyroscopeRes.setY(f2);
        this.mGyroscopeRes.setZ(f3);
        this.mGyroscopeRes.setTime(j / 1000000.0d);
    }

    private final void sendOrientationData(float f, float f2, float f3, float f4, long j) {
        float f5 = 2;
        this.mOrientationRes.setRoll((float) Math.asin(((f4 * f2) - (f * f3)) * f5));
        float f6 = 1;
        float f7 = f2 * f2;
        this.mOrientationRes.setPitch((float) Math.atan2(((f4 * f) + (f2 * f3)) * f5, f6 - (((f * f) + f7) * f5)));
        this.mOrientationRes.setYaw((float) Math.atan2(((f4 * f3) - (f2 * f)) * f5, f6 - (f5 * (f7 + (f3 * f3)))));
        this.mOrientationRes.setTime(j / 1000000.0d);
    }
}
