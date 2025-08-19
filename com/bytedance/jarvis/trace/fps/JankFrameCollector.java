package com.bytedance.jarvis.trace.fps;

import X.C1258770iki;
import X.C1260320inD;
import X.C1260710inq;
import X.C1260790iny;
import X.C1260800inz;
import X.C1261240ioh;
import X.C1261420ioz;
import X.C1261570ipE;
import X.C1282220jMX;
import X.C440490H8y;
import X.InterfaceC1260670inm;
import X.InterfaceC1260750inu;
import X.InterfaceC1260830io2;
import X.InterfaceC1260840io3;
import Y.ARunnableS160S0200000_27;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.trace.binder.BinderMonitor;
import com.bytedance.jarvis.trace.lock.LockMonitor;
import com.bytedance.jarvis.trace.message.MessageMonitor;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class JankFrameCollector implements InterfaceC1260750inu {
    public static final JankFrameCollector INSTANCE = new JankFrameCollector();
    public static final SecureRandom RANDOM = new SecureRandom();
    public JankFrameMonitorConfig jankFrameMonitorConfig;
    public InterfaceC1260840io3 jankListener;
    public final AtomicBoolean started = new AtomicBoolean();
    public InterfaceC1260830io2 monitorMarker = null;

    @Override // X.InterfaceC1260750inu
    public int getFrameDropLevel() {
        JankFrameMonitorConfig jankFrameMonitorConfig = this.jankFrameMonitorConfig;
        if (jankFrameMonitorConfig == null) {
            return -1;
        }
        return jankFrameMonitorConfig.getFrameDropThreshold();
    }

    public void start() {
        if (this.started.compareAndSet(false, true)) {
            JankFrameObserver.INSTANCE.addOnFrameEndListener(this);
        } else {
            C1261240ioh.LIZ("JankFrameCollector is already started", new Object[0]);
        }
    }

    public void stop() {
        if (this.started.compareAndSet(true, false)) {
            JankFrameObserver.INSTANCE.removeOnFrameEndListener(this);
        } else {
            C1261240ioh.LIZ("JankFrameCollector is not running", new Object[0]);
        }
    }

    public void setJankListener(InterfaceC1260840io3 interfaceC1260840io3) {
        this.jankListener = interfaceC1260840io3;
    }

    public void setMonitorMarker(InterfaceC1260830io2 interfaceC1260830io2) {
        this.monitorMarker = interfaceC1260830io2;
    }

    public void updateConfig(JankFrameMonitorConfig jankFrameMonitorConfig) {
        this.jankFrameMonitorConfig = jankFrameMonitorConfig;
    }

    public static boolean hitProbability(double d) {
        if (RANDOM.nextDouble() < d) {
            return true;
        }
        return false;
    }

    public static double getProbability(JankFrameMonitorConfig jankFrameMonitorConfig) {
        Map<String, Double> probabilityMap;
        Double d;
        if (jankFrameMonitorConfig != null && (probabilityMap = jankFrameMonitorConfig.getProbabilityMap()) != null && (d = probabilityMap.get("default")) != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    @Override // X.InterfaceC1260750inu
    public void onFrameEnd(C1260800inz c1260800inz) {
        Activity activity;
        long j = c1260800inz.LIZIZ - c1260800inz.LIZ;
        JankFrameMonitorConfig jankFrameMonitorConfig = this.jankFrameMonitorConfig;
        if (isJankFrame(jankFrameMonitorConfig, j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Jank Frame detected. duration ");
            sb.append(j);
            StringBuilderCache.release(sb);
            C1261570ipE.LJ(C1282220jMX.LJJJ, System.currentTimeMillis(), c1260800inz.LIZ + ",0,0,0,0,0,0," + c1260800inz.LIZIZ + Constants.ACCEPT_TIME_SEPARATOR_SP + c1260800inz.LIZIZ, null);
            double probability = getProbability(jankFrameMonitorConfig);
            if (hitProbability(probability)) {
                WeakReference<Activity> weakReference = C1261420ioz.LIZ().a;
                String name = null;
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    name = activity.getClass().getName();
                }
                this.monitorMarker.getClass();
                C1260710inq c1260710inq = new C1260710inq(c1260800inz, jankFrameMonitorConfig.getFrameDropThreshold(), new C1260790iny(new InterfaceC1260670inm[]{BinderMonitor.INSTANCE.mark(), LockMonitor.INSTANCE.mark(), MessageMonitor.INSTANCE.mark(), SamplingMonitor.INSTANCE.mark()}), name);
                c1260710inq.LJ = probability;
                if (jankFrameMonitorConfig.isMemoryInfo()) {
                    Runtime runtime = Runtime.getRuntime();
                    c1260710inq.LJIIIIZZ = runtime.maxMemory();
                    c1260710inq.LJI = runtime.totalMemory();
                    c1260710inq.LJII = runtime.freeMemory();
                }
                InterfaceC1260840io3 interfaceC1260840io3 = this.jankListener;
                if (interfaceC1260840io3 != null) {
                    C440490H8y.LIZ().post(new ARunnableS160S0200000_27(interfaceC1260840io3, c1260710inq, 24));
                    return;
                }
                return;
            }
            C1261240ioh.LIZ("Hit probability failed.", new Object[0]);
        }
    }

    public static boolean isJankFrame(JankFrameMonitorConfig jankFrameMonitorConfig, long j) {
        if (jankFrameMonitorConfig != null && jankFrameMonitorConfig.getFrameDropThreshold() > 0 && j >= jankFrameMonitorConfig.getFrameDropThreshold() * 16666667) {
            return true;
        }
        return false;
    }

    public static void lambda$onFrameEnd$0(InterfaceC1260840io3 interfaceC1260840io3, C1260710inq c1260710inq) throws JSONException {
        interfaceC1260840io3.getClass();
        long j = c1260710inq.LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            C1260800inz c1260800inz = c1260710inq.LIZIZ;
            jSONObject.put("frameDuration", c1260800inz.LIZIZ - c1260800inz.LIZ);
            jSONObject.put("vsyncIntendedNs", c1260710inq.LIZIZ.LIZ);
            jSONObject.put("syncAndDrawFrameEndNs", c1260710inq.LIZIZ.LIZIZ);
            jSONObject.put("doFrameEndNs", c1260710inq.LIZIZ.LIZIZ);
            jSONObject.put("frameDropThreshold", c1260710inq.LIZJ);
            jSONObject.put("sampleRate", c1260710inq.LJ);
            jSONObject.put("allocationListenerType", C1258770iki.LIZ);
            jSONObject.put("activity", c1260710inq.LJFF);
            long j2 = c1260710inq.LJIIIIZZ;
            if (j2 > 0) {
                jSONObject.put("maxMemory", j2);
                jSONObject.put("totalMemory", c1260710inq.LJI);
                jSONObject.put("freeMemory", c1260710inq.LJII);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.flu1", "lam53", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1260800inz c1260800inz2 = c1260710inq.LIZIZ;
        long jUptimeMillis = (JarvisClock.uptimeMillis() - ((System.nanoTime() - c1260710inq.LIZIZ.LIZIZ) / 1000000)) - ((c1260800inz2.LIZIZ - c1260800inz2.LIZ) / 1000000);
        InterfaceC1260670inm[] interfaceC1260670inmArr = c1260710inq.LIZLLL.LIZ;
        String strLIZIZ = C1260320inD.LIZIZ();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1260320inD.LIZ(120, j, jSONObject));
        BinderMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inmArr[0], jUptimeMillis);
        LockMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inmArr[1], jUptimeMillis);
        MessageMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inmArr[2], jUptimeMillis);
        SamplingMonitor.INSTANCE.flushPart(strLIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, interfaceC1260670inmArr[3], TimeUnit.MILLISECONDS.toNanos(jUptimeMillis));
        C1260320inD.LIZLLL(120, j, strLIZIZ);
    }
}
