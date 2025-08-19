package com.bytedance.bdlocation.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes41.dex */
public class SensorInfoManager {
    public static volatile SensorInfoManager sInstance;
    public IBPEALocal mBPEAManager;
    public Context mContext;
    public Handler mHandler;
    public final Queue<LightInfo> mLightInfoQueue = new ConcurrentLinkedQueue();
    public Sensor mLightSensor;
    public SensorCollectListener mSensorCollectListener;
    public SensorManager mSensorManager;
    public TimeOutTask mTimeOutTask;

    /* renamed from: com_bytedance_bdlocation_sensor_SensorInfoManager_-1073230053_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m367xf0e14c89(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), handler};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
        extraInfo.setHashTokenValue(-1073230053);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, handler);
    }

    public List<LightInfo> getLightInfoList() {
        return new LinkedList(this.mLightInfoQueue);
    }

    public class TimeOutTask implements Runnable {
        public CallbackRunnable _d_p;
        public int mSensorType;

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SensorInfoManager: collect sensor info timeout and sensor type is: ");
            sb.append(this.mSensorType);
            Logger.i(StringBuilderCache.release(sb));
            SensorInfoManager.this.unregisterListener(this.mSensorType);
        }

        public TimeOutTask(int i) {
            this.mSensorType = i;
        }
    }

    public static SensorInfoManager getInstance() {
        if (sInstance == null) {
            synchronized (SensorInfoManager.class) {
                if (sInstance == null) {
                    sInstance = new SensorInfoManager(BDLocationConfig.getContext());
                }
            }
        }
        return sInstance;
    }

    public class SensorCollectListener implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public SensorCollectListener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 5) {
                Logger.i("SensorInfoManager: onSensorChanged light");
                LightInfo lightInfo = new LightInfo();
                lightInfo.lightValue = sensorEvent.values[0];
                lightInfo.timestamp = System.currentTimeMillis();
                if (SensorInfoManager.this.mLightInfoQueue.size() >= BDLocationConfig.getMaxLightCount()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SensorInfoManager: light info count is more than ");
                    sb.append(BDLocationConfig.getMaxLightCount());
                    Logger.i(StringBuilderCache.release(sb));
                    SensorInfoManager.this.mLightInfoQueue.poll();
                }
                SensorInfoManager.this.mLightInfoQueue.offer(lightInfo);
            }
        }
    }

    public SensorInfoManager(Context context) {
        this.mContext = context;
        if (context == null) {
            Logger.i("Context is null!");
            return;
        }
        this.mSensorManager = (SensorManager) context.getSystemService("sensor");
        this.mSensorCollectListener = new SensorCollectListener();
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getSensorCollectWorker());
        QmiHandler.setName2(transmitHandler, "SensorInfoManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mBPEAManager = BDLocationExtrasService.getBPEAManager();
    }

    public synchronized void unregisterListener(int i) {
        SensorManager sensorManager;
        try {
            Logger.i("SensorInfoManager: unregisterListener and sensor type is: " + i);
            if (i == 5) {
                if (BDLocationConfig.isCollectLightInfo() && (sensorManager = this.mSensorManager) != null) {
                    sensorManager.unregisterListener(this.mSensorCollectListener, this.mLightSensor);
                    Logger.i("SensorInfoManager: unregisterListener and light sensor");
                }
                this.mLightSensor = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sen16.SensorInfoManager", "unr1lis", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("SensorInfoManager: unregisterListener error", e);
        }
    }

    public synchronized void registerListener(int i) {
        SensorManager sensorManager;
        boolean z;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SensorInfoManager: registerListener and sensor type is: ");
            sb.append(i);
            Logger.i(StringBuilderCache.release(sb));
            if (i == 5) {
                this.mLightInfoQueue.clear();
                if (BDLocationConfig.isCollectLightInfo() && (sensorManager = this.mSensorManager) != null) {
                    this.mLightSensor = this.mBPEAManager.getDefaultSensor(sensorManager, 5, null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SensorInfoManager: registerListener and light sensor: ");
                    if (this.mLightSensor != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    Logger.i(StringBuilderCache.release(sb2));
                    Sensor sensor = this.mLightSensor;
                    if (sensor != null) {
                        m367xf0e14c89(this.mSensorManager, this.mSensorCollectListener, sensor, BDLocationConfig.getLightInfoInterval(), this.mHandler);
                        if (this.mTimeOutTask == null) {
                            this.mTimeOutTask = new TimeOutTask(5);
                        }
                        this.mHandler.postDelayed(this.mTimeOutTask, BDLocationConfig.getMaxLightDuration());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sen16.SensorInfoManager", "reglis", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("SensorInfoManager: registerListener error", e);
        }
    }
}
