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
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class AccelerometerManager implements SensorEventListener {
    public static final Companion Companion = new Companion();
    public boolean enable;
    public int interval;
    public long last_update_time;
    public final List<ISensorManager.AccelerometerListener> mAccelerometerListenerList;
    public final BdpAppContext mBdpAppContext;
    public final Context mContext;
    public volatile boolean mCurrentOpen;
    public final Lazy mForeBackgroundService$delegate;
    public SensorManager mSensorManager;
    public volatile boolean mStopListenWhenBackground;

    public static final class Companion {
    }

    /* renamed from: com_tt_miniapp_senser_AccelerometerManager_-804721275_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m1065xfd5b8430(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-804721275);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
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

    public final boolean startListen() {
        SensorManager sensorManager = (SensorManager) this.mContext.getSystemService("sensor");
        if (sensorManager == null) {
            return false;
        }
        IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
        Sensor defaultSensor = ((BdpBpeaDeviceInfoService) service).getDefaultSensor(sensorManager, 1, "bpea-miniapp_accelerometerManager_startListen");
        this.mSensorManager = sensorManager;
        if (defaultSensor == null) {
            return false;
        }
        if (getMForeBackgroundService().isBackground()) {
            this.mStopListenWhenBackground = true;
            return true;
        }
        SensorManager sensorManager2 = this.mSensorManager;
        Intrinsics.checkNotNull(sensorManager2);
        m1065xfd5b8430(sensorManager2, this, defaultSensor, 1);
        return true;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final boolean registerAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
        if (accelerometerListener == null) {
            return false;
        }
        if (this.mAccelerometerListenerList.size() == 0 || !this.mCurrentOpen) {
            open();
        }
        this.mAccelerometerListenerList.add(accelerometerListener);
        return this.mCurrentOpen;
    }

    public final void unregisterAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
        if (accelerometerListener == null) {
            return;
        }
        this.mAccelerometerListenerList.remove(accelerometerListener);
        if (this.mAccelerometerListenerList.size() == 0) {
            close();
        }
    }

    public AccelerometerManager(BdpAppContext mBdpAppContext) {
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.mBdpAppContext = mBdpAppContext;
        this.interval = CameraPositionSearchWaitTime.DEFAULT;
        this.mAccelerometerListenerList = new CopyOnWriteArrayList();
        this.last_update_time = -1L;
        this.mContext = mBdpAppContext.getApplicationContext();
        this.mForeBackgroundService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 431));
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.enable && event.sensor.getType() == 1) {
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = (-event.values[0]) / 9.8f;
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = (-event.values[1]) / 9.8f;
            final Ref.FloatRef floatRef3 = new Ref.FloatRef();
            floatRef3.element = (-event.values[2]) / 9.8f;
            float f = floatRef.element;
            if (f > 1.0f) {
                floatRef.element = 1.0f;
            } else if (f < -1.0f) {
                floatRef.element = -1.0f;
            }
            float f2 = floatRef2.element;
            if (f2 > 1.0f) {
                floatRef2.element = 1.0f;
            } else if (f2 < -1.0f) {
                floatRef2.element = -1.0f;
            }
            float f3 = floatRef3.element;
            if (f3 > 1.0f) {
                floatRef3.element = 1.0f;
            } else if (f3 < -1.0f) {
                floatRef3.element = -1.0f;
            }
            if (System.currentTimeMillis() - this.last_update_time < this.interval) {
                return;
            }
            this.last_update_time = System.currentTimeMillis();
            BdpPool.directRun("onSensorChanged", new Callable() { // from class: com.tt.miniapp.senser.AccelerometerManager.onSensorChanged.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    Iterator<ISensorManager.AccelerometerListener> it = AccelerometerManager.this.mAccelerometerListenerList.iterator();
                    while (it.hasNext()) {
                        it.next().onAccelerometerDataChange(floatRef.element, floatRef2.element, floatRef3.element);
                    }
                }
            });
        }
    }
}
