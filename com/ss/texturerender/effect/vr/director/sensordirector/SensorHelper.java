package com.ss.texturerender.effect.vr.director.sensordirector;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.TextureRenderLog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class SensorHelper {
    public boolean isRunning;
    public Cert mCert;
    public SensorEventListener sensorEventListener;
    public Looper sensorLooper;
    public SensorManager sensorManager;
    public final ArrayList<SensorEventListener> registeredListeners = new ArrayList<>();
    public int mTexType = -1;
    public final String LOG_TAG = TextureRenderLog.getLogTag(this);

    public void setCert(Serializable serializable) {
    }

    public Sensor getUncalibratedGyro() {
        if (Build.MANUFACTURER.equals("HTC")) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(this.sensorManager, 16);
    }

    public void start() {
        if (!this.isRunning) {
            this.sensorEventListener = new SensorEventListener() { // from class: com.ss.texturerender.effect.vr.director.sensordirector.SensorHelper.1
                @Override // android.hardware.SensorEventListener
                public void onSensorChanged(SensorEvent sensorEvent) {
                    synchronized (SensorHelper.this.registeredListeners) {
                        Iterator<SensorEventListener> it = SensorHelper.this.registeredListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onSensorChanged(sensorEvent);
                        }
                    }
                }

                @Override // android.hardware.SensorEventListener
                public void onAccuracyChanged(Sensor sensor, int i) {
                    synchronized (SensorHelper.this.registeredListeners) {
                        Iterator<SensorEventListener> it = SensorHelper.this.registeredListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onAccuracyChanged(sensor, i);
                        }
                    }
                }
            };
            TransmitHandlerThread transmitHandlerThread = new TransmitHandlerThread("sensor") { // from class: com.ss.texturerender.effect.vr.director.sensordirector.SensorHelper.2
                public CallbackRunnable _d_p;

                public static boolean com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_739095007_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
                    if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                        return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
                    }
                    Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), handler};
                    if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                        return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
                    extraInfo.setHashTokenValue(739095007);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, handler);
                }

                @Override // android.os.HandlerThread
                public void onLooperPrepared() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_fork_by_async_onLooperPrepared();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_fork_by_async_onLooperPrepared() {
                    TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
                    QmiHandler.setName2(transmitHandler, "SensorHelper$2_com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_fork_by_async_onLooperPrepared_handler");
                    Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(SensorHelper.this.sensorManager, 1);
                    SensorHelper sensorHelper = SensorHelper.this;
                    com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_739095007_android_hardware_SensorManager_registerListener(sensorHelper.sensorManager, sensorHelper.sensorEventListener, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 16666, transmitHandler);
                    Sensor uncalibratedGyro = SensorHelper.this.getUncalibratedGyro();
                    if (uncalibratedGyro == null) {
                        SensorHelper sensorHelper2 = SensorHelper.this;
                        TextureRenderLog.e(sensorHelper2.mTexType, sensorHelper2.LOG_TAG, "Uncalibrated gyroscope unavailable, default to regular gyroscope.");
                        uncalibratedGyro = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(SensorHelper.this.sensorManager, 4);
                        if (uncalibratedGyro == null) {
                            SensorHelper sensorHelper3 = SensorHelper.this;
                            TextureRenderLog.e(sensorHelper3.mTexType, sensorHelper3.LOG_TAG, "gyroscope unavailable");
                        }
                    }
                    SensorHelper sensorHelper4 = SensorHelper.this;
                    com_ss_texturerender_effect_vr_director_sensordirector_SensorHelper$2_739095007_android_hardware_SensorManager_registerListener(sensorHelper4.sensorManager, sensorHelper4.sensorEventListener, uncalibratedGyro, 16666, transmitHandler);
                }
            };
            ThreadMethodProxy.start(transmitHandlerThread);
            this.sensorLooper = transmitHandlerThread.getLooper();
            this.isRunning = true;
        }
    }

    public void stop() {
        if (this.isRunning) {
            this.sensorManager.unregisterListener(this.sensorEventListener);
            this.sensorEventListener = null;
            ThreadMethodProxy.quit(this.sensorLooper);
            this.sensorLooper = null;
            this.isRunning = false;
        }
    }

    public void registerListener(SensorEventListener sensorEventListener) {
        synchronized (this.registeredListeners) {
            this.registeredListeners.add(sensorEventListener);
        }
    }

    public void unregisterListener(SensorEventListener sensorEventListener) {
        synchronized (this.registeredListeners) {
            this.registeredListeners.remove(sensorEventListener);
        }
    }

    public SensorHelper(SensorManager sensorManager) {
        this.sensorManager = sensorManager;
    }
}
