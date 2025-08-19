package com.minigame.merge.miniapp.senser;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AccelerometerManager implements SensorEventListener {
    public final BdpAppContext a;
    public final Context b;
    public SensorManager c;
    public volatile boolean d;
    public volatile boolean e;
    public int f;
    public final List<ISensorManager.AccelerometerListener> g;
    public boolean h;
    public long i;
    public final Lazy j;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public final boolean LIZ() {
        Sensor defaultSensor;
        SensorManager sensorManager = (SensorManager) this.b.getSystemService("sensor");
        if (sensorManager == null) {
            return false;
        }
        if (this.a.getAppInfo().isInteractGame()) {
            IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
            defaultSensor = ((BdpBpeaDeviceInfoService) service).getDefaultSensor(sensorManager, 1, "bpea-miniapp_accelerometerManager_startListen");
        } else {
            defaultSensor = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate().getDefaultSensor(sensorManager, 1, PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.sen.acc"));
        }
        this.c = sensorManager;
        if (defaultSensor == null) {
            return false;
        }
        if (((ForeBackgroundService) this.j.getValue()).isBackground()) {
            this.e = true;
            return true;
        }
        SensorManager sensorManager2 = this.c;
        Intrinsics.checkNotNull(sensorManager2);
        if (!HeliosOptimize.shouldSkip(100700, sensorManager2)) {
            Object[] objArr = {this, defaultSensor, 1};
            if (!HeliosOptimize.shouldSkip(100700, sensorManager2, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                extraInfo.setHashTokenValue(-1582226313);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager2, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    return true;
                }
            }
        }
        sensorManager2.registerListener(this, defaultSensor, 1);
        return true;
    }

    public AccelerometerManager(BdpAppContext mBdpAppContext) {
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.a = mBdpAppContext;
        this.f = CameraPositionSearchWaitTime.DEFAULT;
        this.g = new CopyOnWriteArrayList();
        this.i = -1L;
        this.b = mBdpAppContext.getApplicationContext();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 223));
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h && event.sensor.getType() == 1) {
            float[] fArr = event.values;
            float f = (-fArr[0]) / 9.8f;
            float f2 = (-fArr[1]) / 9.8f;
            float f3 = (-fArr[2]) / 9.8f;
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < -1.0f) {
                f = -1.0f;
            }
            if (f2 > 1.0f) {
                f2 = 1.0f;
            } else if (f2 < -1.0f) {
                f2 = -1.0f;
            }
            if (f3 > 1.0f) {
                f3 = 1.0f;
            } else if (f3 < -1.0f) {
                f3 = -1.0f;
            }
            if (System.currentTimeMillis() - this.i < this.f) {
                return;
            }
            this.i = System.currentTimeMillis();
            Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
            while (it.hasNext()) {
                ((ISensorManager.AccelerometerListener) it.next()).onAccelerometerDataChange(f, f2, f3);
            }
        }
    }
}
