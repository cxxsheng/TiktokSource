package com.minigame.merge.miniapp.senser;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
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
public final class CompassManager implements SensorEventListener {
    public final BdpAppContext a;
    public final Context b;
    public SensorManager c;
    public int d;
    public float[] e;
    public float[] f;
    public volatile boolean g;
    public boolean h;
    public final List<ISensorManager.CompassListener> i;
    public boolean j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8311m;
    public final Lazy n;

    public static boolean LIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-5131372);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public final boolean LIZIZ() {
        Sensor defaultSensor;
        Sensor defaultSensor2;
        Sensor defaultSensor3;
        Object systemService = this.b.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.c = sensorManager;
        if (((ForeBackgroundService) this.n.getValue()).isBackground()) {
            this.h = true;
            return true;
        }
        IPrivacyDeviceInfo deviceInfoDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate();
        Intrinsics.checkNotNullExpressionValue(deviceInfoDelegate, "getInst().getService(\n  ….java).deviceInfoDelegate");
        IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) service;
        int i = this.l;
        if (i == 0) {
            if (this.a.getAppInfo().isInteractGame()) {
                defaultSensor3 = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 3, "bpea-miniapp_compassManager_startListen_orientation");
            } else {
                defaultSensor3 = deviceInfoDelegate.getDefaultSensor(sensorManager, 3, PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.sen.com"));
            }
            if (defaultSensor3 != null) {
                return LIZ(sensorManager, this, defaultSensor3, 1);
            }
        } else if (i == 1) {
            if (this.a.getAppInfo().isInteractGame()) {
                defaultSensor = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 2, "bpea-miniapp_compassManager_startListen_magnetic_field");
            } else {
                defaultSensor = deviceInfoDelegate.getDefaultSensor(sensorManager, 2, PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.sen.com"));
            }
            if (this.a.getAppInfo().isInteractGame()) {
                defaultSensor2 = bdpBpeaDeviceInfoService.getDefaultSensor(sensorManager, 1, "bpea-miniapp_compassManager_startListen_accelerometer");
            } else {
                defaultSensor2 = deviceInfoDelegate.getDefaultSensor(sensorManager, 1, PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.sen.com"));
            }
            boolean zLIZ = LIZ(sensorManager, this, defaultSensor, this.f8311m);
            boolean zLIZ2 = LIZ(sensorManager, this, defaultSensor2, this.f8311m);
            if (zLIZ || zLIZ2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public CompassManager(BdpAppContext mBdpAppContext) {
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.a = mBdpAppContext;
        this.d = CameraPositionSearchWaitTime.DEFAULT;
        this.e = new float[3];
        this.f = new float[3];
        this.i = new CopyOnWriteArrayList();
        this.k = -1L;
        this.f8311m = 3;
        this.b = mBdpAppContext.getApplicationContext();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 224));
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.j) {
            return;
        }
        int i = this.l;
        if (i == 1) {
            if (event.sensor.getType() == 2) {
                float[] fArr = event.values;
                Intrinsics.checkNotNullExpressionValue(fArr, "event.values");
                this.f = fArr;
            }
            if (event.sensor.getType() == 1) {
                float[] fArr2 = event.values;
                Intrinsics.checkNotNullExpressionValue(fArr2, "event.values");
                this.e = fArr2;
            }
            float[] fArr3 = new float[3];
            float[] fArr4 = new float[9];
            SensorManager.getRotationMatrix(fArr4, null, this.e, this.f);
            SensorManager.getOrientation(fArr4, fArr3);
            float degrees = (float) Math.toDegrees(fArr3[0]);
            if (System.currentTimeMillis() - this.k >= this.d) {
                this.k = System.currentTimeMillis();
                if (degrees < 0.0f) {
                    degrees += 360;
                }
                Iterator it = ((CopyOnWriteArrayList) this.i).iterator();
                while (it.hasNext()) {
                    ISensorManager.CompassListener compassListener = (ISensorManager.CompassListener) it.next();
                    compassListener.onCompassDataChange(degrees);
                    compassListener.onCompassDatasChange(fArr3);
                }
                return;
            }
            return;
        }
        if (i == 0 && event.sensor.getType() == 3) {
            float f = event.values[0];
            if (System.currentTimeMillis() - this.k < this.d) {
                return;
            }
            this.k = System.currentTimeMillis();
            float[] fArr5 = event.values;
            Intrinsics.checkNotNullExpressionValue(fArr5, "event.values");
            Iterator it2 = ((CopyOnWriteArrayList) this.i).iterator();
            while (it2.hasNext()) {
                ISensorManager.CompassListener compassListener2 = (ISensorManager.CompassListener) it2.next();
                compassListener2.onCompassDataChange(f);
                compassListener2.onCompassDatasChange(fArr5);
            }
        }
    }
}
