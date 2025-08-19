package com.bytedance.bdturing.sensor;

import X.C01ZZ;
import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AbstractSensorMonitor implements SensorEventListener {
    public long mEventNum;
    public long mLastTimeStamp;
    public final SensorManager mManager;
    public final Handler mSensorHandler;
    public long mTimeInterval;
    public JSONObject mStateRecord = new JSONObject();
    public List<String> mSensorTypeList = new ArrayList();
    public final JSONArray mInitData = new JSONArray();
    public final LinkedList<JSONObject> mEventInfoList = new LinkedList<>();
    public JSONArray mData = new JSONArray();
    public JSONArray mAccuracyData = new JSONArray();

    public static boolean com_bytedance_bdturing_sensor_AbstractSensorMonitor_872507028_android_hardware_SensorManager_registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), handler};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
        extraInfo.setHashTokenValue(872507028);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i, handler);
    }

    public abstract JSONObject handleSensorEvent(SensorEvent sensorEvent);

    public abstract int sensorType();

    public JSONArray getAccuracyData() {
        return this.mAccuracyData;
    }

    public JSONArray getInitialData() {
        return this.mInitData;
    }

    public JSONObject getStateRecord() {
        return this.mStateRecord;
    }

    public JSONArray getData() {
        JSONArray jSONArray = this.mData;
        if (jSONArray != null) {
            return jSONArray;
        }
        LinkedList<JSONObject> linkedList = this.mEventInfoList;
        if (linkedList != null && linkedList.size() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<JSONObject> it = this.mEventInfoList.iterator();
            while (it.hasNext()) {
                jSONArray2.put(it.next());
            }
            return jSONArray2;
        }
        return null;
    }

    public void onPause() {
        try {
            C01ZZ.LIZIZ("handle_onPause", Long.valueOf(System.currentTimeMillis()), this.mStateRecord);
            this.mManager.unregisterListener(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.AbstractSensorMonitor", "opau", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C01ZZ.LIZIZ("handle_onPause_error", String.valueOf(e), this.mStateRecord);
        }
    }

    public boolean sensorEnable() {
        boolean z;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(this.mManager, sensorType()) != null) {
                z = true;
            } else {
                z = false;
            }
            C01ZZ.LIZIZ("sensor_enable", Boolean.valueOf(z), this.mStateRecord);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.AbstractSensorMonitor", "sensorEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C01ZZ.LIZIZ("sensor_enable_error", String.valueOf(e), this.mStateRecord);
            return false;
        }
    }

    public void onResume() {
        int i;
        String name;
        try {
            long j = this.mTimeInterval;
            if (j < 300) {
                i = 1;
            } else {
                i = 3;
            }
            if (j < 25) {
                i = 0;
            }
            Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(this.mManager, sensorType());
            if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
                name = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor.getName();
            } else {
                name = "";
            }
            JSONObject jSONObject = this.mStateRecord;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sensorName=");
            sb.append(name);
            sb.append(":sampleRate=");
            sb.append(i);
            sb.append(":sensorDetail=");
            sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor);
            C01ZZ.LIZIZ("register_listener", StringBuilderCache.release(sb), jSONObject);
            com_bytedance_bdturing_sensor_AbstractSensorMonitor_872507028_android_hardware_SensorManager_registerListener(this.mManager, this, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, i, this.mSensorHandler);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.AbstractSensorMonitor", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject2 = this.mStateRecord;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("errorMessage:");
            sb2.append(e);
            C01ZZ.LIZIZ("register_listener_error", StringBuilderCache.release(sb2), jSONObject2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000b  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSensorChanged(android.hardware.SensorEvent r8) {
        /*
            r7 = this;
            java.lang.String r5 = "sensor_type="
            java.lang.String r2 = "onSensorChanged_"
            r1 = -1213(0xfffffffffffffb43, float:NaN)
            if (r8 == 0) goto Lb
            goto Le
        Lb:
            r4 = -1213(0xfffffffffffffb43, float:NaN)
            goto L64
        Le:
            android.hardware.Sensor r0 = r8.sensor     // Catch: java.lang.Exception -> Lbf
            if (r0 == 0) goto Lb
            int r4 = r0.getType()     // Catch: java.lang.Exception -> Lbf
            if (r4 == r1) goto L64
            java.util.List<java.lang.String> r1 = r7.mSensorTypeList     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> Lbf
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Exception -> Lbf
            if (r0 != 0) goto L64
            java.util.List<java.lang.String> r1 = r7.mSensorTypeList     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> Lbf
            r1.add(r0)     // Catch: java.lang.Exception -> Lbf
            org.json.JSONObject r3 = r7.mStateRecord     // Catch: java.lang.Exception -> Lbf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbf
            r0.<init>(r2)     // Catch: java.lang.Exception -> Lbf
            r0.append(r4)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> Lbf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbf
            r1.<init>(r5)     // Catch: java.lang.Exception -> Lbf
            r1.append(r4)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = ":values="
            r1.append(r0)     // Catch: java.lang.Exception -> Lbf
            float[] r0 = r8.values     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch: java.lang.Exception -> Lbf
            r1.append(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = ":accept_sensor="
            r1.append(r0)     // Catch: java.lang.Exception -> Lbf
            int r0 = r7.sensorType()     // Catch: java.lang.Exception -> Lbf
            r1.append(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> Lbf
            X.C01ZZ.LIZIZ(r2, r0, r3)     // Catch: java.lang.Exception -> Lbf
        L64:
            int r0 = r7.sensorType()     // Catch: java.lang.Exception -> Lbf
            if (r0 != r4) goto Ldb
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbf
            long r0 = r7.mLastTimeStamp     // Catch: java.lang.Exception -> Lbf
            long r3 = r5 - r0
            long r1 = r7.mTimeInterval     // Catch: java.lang.Exception -> Lbf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Ldb
            r7.mLastTimeStamp = r5     // Catch: java.lang.Exception -> Lbf
            org.json.JSONObject r5 = r7.handleSensorEvent(r8)     // Catch: java.lang.Exception -> Lbf
            if (r5 == 0) goto Lbe
            int r0 = r5.length()     // Catch: java.lang.Exception -> Lbf
            if (r0 == 0) goto Lbe
            org.json.JSONArray r0 = r7.mInitData     // Catch: java.lang.Exception -> Lbf
            int r1 = r0.length()     // Catch: java.lang.Exception -> Lbf
            r0 = 20
            if (r1 >= r0) goto L95
            org.json.JSONArray r0 = r7.mInitData     // Catch: java.lang.Exception -> Lbf
            r0.put(r5)     // Catch: java.lang.Exception -> Lbf
        L95:
            org.json.JSONArray r0 = r7.mData     // Catch: java.lang.Exception -> Lbf
            if (r0 == 0) goto Laf
            int r0 = r0.length()     // Catch: java.lang.Exception -> Lbf
            long r3 = (long) r0     // Catch: java.lang.Exception -> Lbf
            long r1 = r7.mEventNum     // Catch: java.lang.Exception -> Lbf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Laf
            java.util.LinkedList<org.json.JSONObject> r0 = r7.mEventInfoList     // Catch: java.lang.Exception -> Lbf
            r0.add(r5)     // Catch: java.lang.Exception -> Lbf
            org.json.JSONArray r0 = r7.mData     // Catch: java.lang.Exception -> Lbf
            r0.put(r5)     // Catch: java.lang.Exception -> Lbf
            return
        Laf:
            r0 = 0
            r7.mData = r0     // Catch: java.lang.Exception -> Lbf
            java.util.LinkedList<org.json.JSONObject> r1 = r7.mEventInfoList     // Catch: java.lang.Exception -> Lbf
            r0 = 0
            r1.remove(r0)     // Catch: java.lang.Exception -> Lbf
            java.util.LinkedList<org.json.JSONObject> r0 = r7.mEventInfoList     // Catch: java.lang.Exception -> Lbf
            r0.add(r5)     // Catch: java.lang.Exception -> Lbf
            return
        Lbe:
            return
        Lbf:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdt.sen16.AbstractSensorMonitor"
            java.lang.String r0 = "osen1cha1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            org.json.JSONObject r2 = r7.mStateRecord
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "onSensorChanged_error"
            X.C01ZZ.LIZIZ(r0, r1, r2)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdturing.sensor.AbstractSensorMonitor.onSensorChanged(android.hardware.SensorEvent):void");
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        int type;
        JSONArray jSONArray;
        if (sensor != null && (type = sensor.getType()) != -1213) {
            if (!this.mSensorTypeList.contains(String.valueOf(type))) {
                this.mSensorTypeList.add(String.valueOf(type));
                JSONObject jSONObject = this.mStateRecord;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccuracyChanged_");
                sb.append(type);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("accuracy=");
                sb2.append(i);
                C01ZZ.LIZIZ(strRelease, StringBuilderCache.release(sb2), jSONObject);
            }
            if (sensorType() == type && (jSONArray = this.mAccuracyData) != null && jSONArray.length() < 100) {
                this.mAccuracyData.put(i);
            }
        }
    }

    public AbstractSensorMonitor(Activity activity, Handler handler, long j, long j2) {
        this.mTimeInterval = j;
        this.mManager = (SensorManager) activity.getSystemService("sensor");
        this.mEventNum = j2;
        this.mSensorHandler = handler;
    }
}
