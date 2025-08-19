package com.minigame.merge.miniapp.senser;

import X.C1799310woY;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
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
public final class GyroscopeManager implements SensorEventListener {
    public final BdpAppContext a;
    public SensorManager b;
    public Sensor c;
    public Sensor d;
    public volatile boolean e;
    public volatile boolean f;
    public final C1799310woY g;
    public final C1799310woY h;
    public volatile boolean i;
    public int j;
    public long k;
    public final List<ISensorManager.GyroscopeListener> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8312m;

    public static boolean LIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, 1);
        }
        Object[] objArr = {sensorEventListener, sensor, 1};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(109007489);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, 1);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final boolean LIZIZ() {
        SensorManager sensorManager;
        SensorManager sensorManager2 = (SensorManager) this.a.getApplicationContext().getSystemService("sensor");
        if (sensorManager2 == null) {
            return false;
        }
        IPrivacyDeviceInfo deviceInfoDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate();
        PrivacyTokenUtil privacyTokenUtil = PrivacyTokenUtil.INSTANCE;
        this.c = deviceInfoDelegate.getDefaultSensor(sensorManager2, 15, privacyTokenUtil.getDevInfoToken("de.sen.engine"));
        Sensor defaultSensor = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate().getDefaultSensor(sensorManager2, 4, privacyTokenUtil.getDevInfoToken("de.sen.engine"));
        this.d = defaultSensor;
        this.b = sensorManager2;
        if (this.c == null || defaultSensor == null) {
            return false;
        }
        if (!((MiniAppStatusService) this.f8312m.getValue()).getForeBackgroundManager().LIZIZ) {
            this.i = true;
            return true;
        }
        SensorManager sensorManager3 = this.b;
        if (sensorManager3 == null || !LIZ(sensorManager3, this, this.c) || (sensorManager = this.b) == null || !LIZ(sensorManager, this, this.d)) {
            return false;
        }
        return true;
    }

    public GyroscopeManager(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.a = bdpAppContext;
        this.f = true;
        this.g = new C1799310woY();
        this.h = new C1799310woY();
        this.j = CameraPositionSearchWaitTime.DEFAULT;
        this.k = -1L;
        this.l = new CopyOnWriteArrayList();
        this.f8312m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 225));
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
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
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            long j = sensorEvent.timestamp;
            float f5 = 2;
            this.g.LIZLLL = (float) Math.asin(((f4 * f2) - (f * f3)) * f5);
            float f6 = 1;
            float f7 = f2 * f2;
            this.g.LJ = (float) Math.atan2(((f4 * f) + (f2 * f3)) * f5, f6 - (((f * f) + f7) * f5));
            this.g.LJFF = (float) Math.atan2(((f4 * f3) - (f2 * f)) * f5, f6 - (f5 * (f7 + (f3 * f3))));
            this.g.LJI = j / 1000000.0d;
        } else {
            Sensor sensor2 = sensorEvent.sensor;
            if (sensor2 != null && sensor2.getType() == 4) {
                float[] fArr2 = sensorEvent.values;
                float f8 = fArr2[0];
                float f9 = fArr2[1];
                float f10 = fArr2[2];
                long j2 = sensorEvent.timestamp;
                C1799310woY c1799310woY = this.h;
                c1799310woY.LIZ = f8;
                c1799310woY.LIZIZ = f9;
                c1799310woY.LIZJ = f10;
                c1799310woY.LJI = j2 / 1000000.0d;
            }
        }
        if (this.f) {
            this.f = false;
            return;
        }
        if (System.currentTimeMillis() - this.k < this.j) {
            return;
        }
        this.k = System.currentTimeMillis();
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        while (it.hasNext()) {
            ISensorManager.GyroscopeListener gyroscopeListener = (ISensorManager.GyroscopeListener) it.next();
            C1799310woY c1799310woY2 = this.h;
            if (c1799310woY2.LJI != 0.0d && this.g.LJI != 0.0d) {
                i = 0;
            } else {
                i = -1;
            }
            C1799310woY c1799310woY3 = new C1799310woY();
            c1799310woY3.LIZ = c1799310woY2.LIZ;
            c1799310woY3.LIZIZ = c1799310woY2.LIZIZ;
            c1799310woY3.LIZJ = c1799310woY2.LIZJ;
            C1799310woY c1799310woY4 = this.g;
            c1799310woY3.LIZLLL = c1799310woY4.LIZLLL;
            c1799310woY3.LJ = c1799310woY4.LJ;
            c1799310woY3.LJFF = c1799310woY4.LJFF;
            c1799310woY3.LJI = c1799310woY4.LJI;
            gyroscopeListener.onGyroscopeDataChange(c1799310woY3, i);
        }
    }
}
