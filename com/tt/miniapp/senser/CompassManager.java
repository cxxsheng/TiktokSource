package com.tt.miniapp.senser;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CompassManager implements SensorEventListener {
    public static final Companion Companion = new Companion();
    public static int modeUse;
    public float[] accelerometerValues;
    public boolean enable;
    public int interval;
    public long last_update_time;
    public final BdpAppContext mBdpAppContext;
    public final List<ISensorManager.CompassListener> mCompassListenerList;
    public final Context mContext;
    public volatile boolean mCurrentOpen;
    public final Lazy mForeBackgroundService$delegate;
    public SensorManager mSensorManager;
    public boolean mStopListenWhenBackground;
    public float[] magneticFieldValues;

    /* renamed from: com_tt_miniapp_senser_CompassManager_-1717510366_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m1066xa302f64(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-1717510366);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public static final class Companion {
        public final int getModeUse() {
            return CompassManager.modeUse;
        }

        public final void setModeUse(int i) {
            CompassManager.modeUse = i;
        }
    }

    public final boolean enable() {
        return this.enable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    private final ForeBackgroundService getMForeBackgroundService() {
        return (ForeBackgroundService) this.mForeBackgroundService$delegate.getValue();
    }

    public final void stopListen() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager == null) {
            return;
        }
        sensorManager.unregisterListener(this);
    }

    private final boolean close() {
        this.enable = false;
        synchronized (this) {
            if (this.mCurrentOpen) {
                stopListen();
                this.mCurrentOpen = false;
            }
        }
        return true;
    }

    private final boolean open() {
        this.enable = true;
        if (this.mCurrentOpen) {
            return true;
        }
        synchronized (this) {
            this.mCurrentOpen = startListen();
        }
        return this.mCurrentOpen;
    }

    public final void calculateOrientation() {
        float[] fArr = new float[9];
        SensorManager.getRotationMatrix(fArr, null, this.accelerometerValues, this.magneticFieldValues);
        SensorManager.getOrientation(fArr, new float[3]);
        float degrees = (float) Math.toDegrees(r4[0]);
        if (System.currentTimeMillis() - this.last_update_time < this.interval) {
            return;
        }
        this.last_update_time = System.currentTimeMillis();
        if (degrees < 0.0f) {
            degrees += 360;
        }
        notifyDataChange(degrees);
    }

    public final boolean startListen() {
        Object systemService = this.mContext.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.mSensorManager = sensorManager;
        if (getMForeBackgroundService().isBackground()) {
            this.mStopListenWhenBackground = true;
            return true;
        }
        IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) service;
        if (modeUse == 0) {
            Sensor defaultSensor = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 3, "bpea-miniapp_compassManager_startListen_orientation");
            if (defaultSensor != null) {
                return m1066xa302f64(sensorManager, this, defaultSensor, 1);
            }
            modeUse = 1;
        }
        if (modeUse != 1) {
            return false;
        }
        Sensor defaultSensor2 = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 2, "bpea-miniapp_compassManager_startListen_magnetic_field");
        Sensor defaultSensor3 = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 1, "bpea-miniapp_compassManager_startListen_accelerometer");
        if (m1066xa302f64(sensorManager, this, defaultSensor2, 3) && m1066xa302f64(sensorManager, this, defaultSensor3, 3)) {
            return true;
        }
        return false;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(final SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpPool.directRun("onSensorChanged", new Callable() { // from class: com.tt.miniapp.senser.CompassManager.onSensorChanged.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                if (!CompassManager.this.getEnable()) {
                    return;
                }
                Companion companion = CompassManager.Companion;
                if (companion.getModeUse() == 1) {
                    if (event.sensor.getType() == 2) {
                        CompassManager compassManager = CompassManager.this;
                        float[] fArr = event.values;
                        Intrinsics.checkNotNullExpressionValue(fArr, "event.values");
                        compassManager.magneticFieldValues = fArr;
                    }
                    if (event.sensor.getType() == 1) {
                        CompassManager compassManager2 = CompassManager.this;
                        float[] fArr2 = event.values;
                        Intrinsics.checkNotNullExpressionValue(fArr2, "event.values");
                        compassManager2.accelerometerValues = fArr2;
                    }
                    CompassManager.this.calculateOrientation();
                    return;
                }
                if (companion.getModeUse() != 0 || event.sensor.getType() != 3) {
                    return;
                }
                float f = event.values[0];
                long jCurrentTimeMillis = System.currentTimeMillis();
                CompassManager compassManager3 = CompassManager.this;
                if (jCurrentTimeMillis - compassManager3.last_update_time < compassManager3.interval) {
                    return;
                }
                compassManager3.last_update_time = System.currentTimeMillis();
                CompassManager.this.notifyDataChange(f);
            }
        });
    }

    public final void notifyDataChange(float f) {
        Iterator<ISensorManager.CompassListener> it = this.mCompassListenerList.iterator();
        while (it.hasNext()) {
            it.next().onCompassDataChange(f);
        }
    }

    public final boolean registerCompassListener(ISensorManager.CompassListener compassListener) {
        if (compassListener == null) {
            return false;
        }
        if (this.mCompassListenerList.size() == 0 || !this.mCurrentOpen) {
            open();
        }
        this.mCompassListenerList.add(compassListener);
        return this.mCurrentOpen;
    }

    public final void unregisterCompassListener(ISensorManager.CompassListener compassListener) {
        if (compassListener == null) {
            return;
        }
        this.mCompassListenerList.remove(compassListener);
        if (this.mCompassListenerList.size() == 0) {
            close();
        }
    }

    public CompassManager(BdpAppContext mBdpAppContext) {
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.mBdpAppContext = mBdpAppContext;
        this.interval = CameraPositionSearchWaitTime.DEFAULT;
        this.accelerometerValues = new float[3];
        this.magneticFieldValues = new float[3];
        this.mCompassListenerList = new CopyOnWriteArrayList();
        this.last_update_time = -1L;
        this.mContext = mBdpAppContext.getApplicationContext();
        this.mForeBackgroundService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 432));
    }
}
