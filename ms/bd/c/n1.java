package ms.bd.c;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class n1 implements SensorEventListener {
    public static volatile n1 f;
    public SensorManager a;
    public int b;
    public int c = 0;
    public float[] d = new float[3];
    public ArrayList e = new ArrayList();

    static {
        new DecimalFormat((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "696cd0", new byte[]{119, 117, 21}));
        f = null;
    }

    public n1(Context context) {
        this.a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            this.a = (SensorManager) applicationContext.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d10e2e", new byte[]{102, 54, 77, 2, 2, 96}));
        }
    }

    public static n1 a(Context context) {
        if (f == null) {
            synchronized (n1.class) {
                if (f == null) {
                    f = new n1(context);
                }
            }
        }
        return f;
    }

    private synchronized void d() {
        try {
            SensorManager sensorManager = this.a;
            if (sensorManager != null) {
                if (this.b == 0) {
                    if (!m3601xc72e073b(this.a, this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1), 3)) {
                        return;
                    }
                }
                this.b++;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void e() {
        /*
            r6 = this;
            monitor-enter(r6)
            r2 = 1
            android.hardware.SensorManager r1 = r6.a     // Catch: java.lang.Exception -> L11 java.lang.Throwable -> L3c
            if (r1 == 0) goto L3a
            int r0 = r6.b     // Catch: java.lang.Exception -> L11 java.lang.Throwable -> L3c
            int r0 = r0 - r2
            r6.b = r0     // Catch: java.lang.Exception -> L11 java.lang.Throwable -> L3c
            if (r0 != 0) goto L3a
            r1.unregisterListener(r6)     // Catch: java.lang.Exception -> L11 java.lang.Throwable -> L3c
            goto L3a
        L11:
            r0 = 5
            byte[] r5 = new byte[r0]     // Catch: java.lang.Throwable -> L3c
            r1 = 0
            r0 = 100
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3c
            r0 = 114(0x72, float:1.6E-43)
            r5[r2] = r0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            r0 = 66
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3c
            r1 = 3
            r0 = 42
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3c
            r1 = 4
            r0 = 25
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3c
            r0 = 16777217(0x1000001, float:2.350989E-38)
            r1 = 0
            r2 = 0
            java.lang.String r4 = "fc2a3f"
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r0, r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L3c
        L3a:
            monitor-exit(r6)
            return
        L3c:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.n1.e():void");
    }

    /* renamed from: ms_bd_c_n1_-1645855540_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m3601xc72e073b(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-1645855540);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public final synchronized void a() {
        JSONArray jSONArrayC = c();
        if (jSONArrayC == null) {
            return;
        }
        this.e.add(jSONArrayC);
        try {
            int size = this.e.size();
            if (size > 100) {
                ArrayList arrayList = new ArrayList(this.e.subList(size - 50, size));
                this.e.clear();
                this.e = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    public final synchronized String b() {
        StringBuilder sb = new StringBuilder();
        int size = this.e.size();
        if (size <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = this.e;
            int i = size - 50;
            if (i <= 0) {
                i = 0;
            }
            List<JSONArray> listSubList = arrayList.subList(i, size);
            if (listSubList.size() > 0) {
                for (JSONArray jSONArray : listSubList) {
                    if (jSONArray != null) {
                        sb.append(jSONArray.get(0).toString());
                        sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "337a50", new byte[]{110}));
                        sb.append(jSONArray.get(1).toString());
                        sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "41bfd5", new byte[]{105}));
                        sb.append(jSONArray.get(2).toString());
                        sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8e511e", new byte[]{53}));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.d = sensorEvent.values;
        this.c = 1;
    }

    public final JSONArray c() {
        char c;
        JSONArray jSONArray;
        BigDecimal bigDecimal;
        try {
            if (e.e() != null) {
                c = 1;
            } else {
                c = 0;
            }
        } catch (Throwable unused) {
            c = 65535;
        }
        if (c != 1) {
            return null;
        }
        d();
        try {
            try {
                synchronized (this) {
                    int i = 0;
                    while (this.c == 0 && i < 10) {
                        i++;
                        wait(1000L);
                    }
                }
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.d[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.d[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.d[2]);
            } catch (Exception unused2) {
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.d[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.d[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.d[2]);
            }
            jSONArray.put(bigDecimal.setScale(2, 4));
            e();
            this.c = 0;
            return jSONArray;
        } catch (Throwable th) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(new BigDecimal(this.d[0]).setScale(2, 4));
            jSONArray2.put(new BigDecimal(this.d[1]).setScale(2, 4));
            jSONArray2.put(new BigDecimal(this.d[2]).setScale(2, 4));
            e();
            this.c = 0;
            throw th;
        }
    }
}
