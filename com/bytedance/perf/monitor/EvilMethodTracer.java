package com.bytedance.perf.monitor;

import X.AbstractC1275190jBC;
import X.AbstractC1285950jSY;
import X.C1249460iVh;
import X.C1276150jCk;
import X.C1284540jQH;
import X.C1286020jSf;
import X.C1286040jSh;
import X.C1286120jSp;
import X.C1287670jVK;
import X.InterfaceC1284550jQI;
import X.InterfaceC1287170jUW;
import X.RunnableC1284660jQT;
import android.text.TextUtils;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.EventData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm6.util.Tools;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EvilMethodTracer extends AbstractC1275190jBC implements InterfaceC1284550jQI {
    public static long evilThresholdMs;
    public static int grabStackTraceTotalCount;
    public static boolean isEvilMethodExtInfoEnable;
    public static boolean isEvilMethodTraceEnable;
    public static boolean isMethodTraced;
    public static volatile boolean isRegisterConfig;
    public static volatile boolean isReportBecauseOfANR;
    public static InterfaceC1287170jUW sBlockListener;
    public static EvilMethodTracer sEvilMethodTracer;
    public static HashMap<String, String> tags = new HashMap<>();
    public C1286120jSp indexRecord;
    public volatile boolean isHyperMode;
    public boolean isStartTrace;
    public C1286120jSp lastIndexRecord;
    public volatile long lastMaskTime;
    public volatile String mCurrentMsg;
    public boolean mIsNeedForceUpload;
    public RunnableC1284660jQT mLastTask;
    public boolean mLimitDepth;
    public long[] queueTypeCosts;

    public void reportEvilMethodBecauseOfANR() {
        isReportBecauseOfANR = true;
    }

    public static EvilMethodTracer getEvilMethodTracer() {
        return sEvilMethodTracer;
    }

    public EvilMethodTracer() {
        this(false);
    }

    public static long getEvilThresholdMs() {
        long j = evilThresholdMs;
        if (j < 70) {
            return 1000L;
        }
        return j;
    }

    public synchronized void startHyperMode() {
        if (this.isHyperMode) {
            return;
        }
        this.isHyperMode = true;
    }

    public synchronized void stopHyperMode() {
        if (!this.isHyperMode) {
            return;
        }
        this.isHyperMode = false;
    }

    public void registerConfig() {
        if (isRegisterConfig) {
            return;
        }
        List<InterfaceC1284550jQI> list = C1284540jQH.LIZ;
        synchronized (C1284540jQH.class) {
            ((ArrayList) C1284540jQH.LIZ).add(this);
        }
        isRegisterConfig = true;
    }

    public synchronized void startTrace() {
        if (this.isStartTrace) {
            return;
        }
        if (isEvilMethodTraceEnable && isMethodTraced) {
            MainThreadMonitor.LJJII.LIZLLL(this);
            this.isStartTrace = true;
        }
    }

    public synchronized void stopTrace() {
        if (!this.isStartTrace) {
            return;
        }
        if (!isEvilMethodTraceEnable) {
            MainThreadMonitor.LJJII.LJIIJJI(this);
            this.isStartTrace = false;
        }
    }

    public static void setBlockListener(InterfaceC1287170jUW interfaceC1287170jUW) {
        sBlockListener = interfaceC1287170jUW;
    }

    public static void setIsEvilMethodTraceEnable(boolean z) {
        isEvilMethodTraceEnable = z;
    }

    public void setLimitDepth(boolean z) {
        this.mLimitDepth = z;
    }

    public EvilMethodTracer(boolean z) {
        this(false, false);
    }

    public static void removeTag(String str) {
        tags.remove(str);
    }

    public static void reportEvilMethod(final String str) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("evil_method_section", str);
                    C1284700jQX.LJI().LIZIZ(new EventData("evil_method_tracing", 0, null, jSONObject, null, null));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.per1.mon.EvilMethodTracer$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void setEvilThresholdMs(long j) {
        if (j < 70) {
            j = 1000;
        }
        evilThresholdMs = j;
    }

    @Override // X.AbstractC1275190jBC
    public void dispatchBegin(String str) {
        C1286120jSp c1286120jSp;
        super.dispatchBegin(str);
        C1286040jSh.LJIILLIIL = 0;
        C1286040jSh.LJ(1048574, AbstractC1285950jSY.LIZIZ);
        if (AbstractC1285950jSY.LIZIZ - this.lastMaskTime > 300) {
            this.lastIndexRecord = this.indexRecord;
            this.lastMaskTime = AbstractC1285950jSY.LIZIZ;
            this.indexRecord = C1286040jSh.LJFF(0L, "EvilMethodTracer#dispatchBegin");
            if (this.isHyperMode && (c1286120jSp = this.lastIndexRecord) != null) {
                try {
                    final long[] jArrLIZIZ = C1286040jSh.LIZIZ(c1286120jSp);
                    final long j = AbstractC1285950jSY.LIZIZ;
                    PerfMonitorManager.getInstance().getThreadWithHandler().post(new Runnable(jArrLIZIZ, j) { // from class: X.0jQk
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ long[] a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LinkedList linkedList = new LinkedList();
                            C1287190jUY.LJFF(this.a, linkedList, AbstractC1285950jSY.LIZIZ);
                            ListIterator listIterator = linkedList.listIterator(linkedList.size());
                            while (listIterator.hasPrevious()) {
                                if (((C1287210jUa) listIterator.previous()).LIZIZ < 5) {
                                    listIterator.remove();
                                }
                            }
                            PerfMonitorManager.getInstance().getLogInstance();
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.per1.mon.EvilMethodTracer", "dispatchBegin", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        this.mCurrentMsg = str;
    }

    public static void addTag(String str, String str2) {
        tags.put(str, str2);
    }

    public EvilMethodTracer(boolean z, boolean z2) {
        this.queueTypeCosts = new long[3];
        this.mLimitDepth = z;
        if (!z2) {
            registerConfig();
        }
        if (sEvilMethodTracer == null) {
            sEvilMethodTracer = this;
        }
    }

    @Override // X.InterfaceC1284550jQI
    public synchronized void onRefresh(boolean z, long j, boolean z2, boolean z3) {
        if (!MainThreadMonitor.LJJII.LJJIFFI) {
            return;
        }
        setEvilThresholdMs(j);
        this.mIsNeedForceUpload = z3;
        isEvilMethodTraceEnable = z;
        isEvilMethodExtInfoEnable = z2;
        if (z) {
            Tools.runOnUiThread(new Runnable() { // from class: X.0jSB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.startTrace();
                }
            });
            C1286040jSh.LJII();
        } else {
            Tools.runOnUiThread(new Runnable() { // from class: X.0jSC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.stopTrace();
                }
            });
            C1286040jSh.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC1275190jBC
    public void dispatchEnd(long j, long j2, long j3, long j4, final boolean z) {
        String strRelease;
        super.dispatchEnd(j, j2, j3, j4, z);
        C1286040jSh.LJI(1048574, AbstractC1285950jSY.LIZIZ);
        RunnableC1284660jQT runnableC1284660jQT = this.mLastTask;
        if (runnableC1284660jQT != null) {
            runnableC1284660jQT.b = z;
            runnableC1284660jQT.a = MainThreadMonitor.LJJII.LIZIZ.LIZIZ();
            AsyncEventManager.getInstance().post(this.mLastTask);
            this.mLastTask = null;
        }
        if (C1286040jSh.LIZ >= 2) {
            int i = C1286040jSh.LJIILLIIL;
            C1249460iVh[] c1249460iVhArr = new C1249460iVh[i];
            System.arraycopy(C1286040jSh.LJIILL, 0, c1249460iVhArr, 0, i);
            grabStackTraceTotalCount += i;
            final long j5 = j3 - j;
            if (j5 >= evilThresholdMs) {
                InterfaceC1287170jUW interfaceC1287170jUW = sBlockListener;
                if (interfaceC1287170jUW != null) {
                    final C1287670jVK c1287670jVK = ((C1286020jSf) interfaceC1287170jUW).LIZ;
                    c1287670jVK.getClass();
                    MainThreadMonitor.LJJII.LJIILIIL.LIZ(new Runnable(j5, z) { // from class: X.0jVQ
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ long a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1287780jVV c1287780jVV = this.b.c;
                            long j6 = this.a;
                            c1287780jVV.LIZ++;
                            c1287780jVV.LIZIZ += j6;
                            for (int i2 = 0; i2 < this.b.a.size(); i2++) {
                                C1287700jVN c1287700jVN = this.b.a.get(i2);
                                long j7 = this.a;
                                C1287780jVV c1287780jVV2 = c1287700jVN.LIZJ;
                                c1287780jVV2.LIZ++;
                                c1287780jVV2.LIZIZ += j7;
                            }
                        }
                    });
                }
                reportEvilMethod("evil_method_begin");
                long[] jArrLIZIZ = C1286040jSh.LIZIZ(this.indexRecord);
                if (jArrLIZIZ != null && jArrLIZIZ.length != 0) {
                    System.arraycopy(this.queueTypeCosts, 0, new long[3], 0, 3);
                    String strLIZ = C1276150jCk.LIZ();
                    if (TextUtils.isEmpty(strLIZ)) {
                        strRelease = ActivityLifeObserver.getInstance().getTopActivityClassName();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZ);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(ActivityLifeObserver.getInstance().getTopActivityClassName());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    String str = this.mCurrentMsg;
                    ActivityLifeObserver.getInstance().isForeground();
                    this.mLastTask = new RunnableC1284660jQT(strRelease, jArrLIZIZ, j4 - j2, j5, j3, str, System.currentTimeMillis(), PerfMonitorManager.getInstance().getLastMessageItem(), c1249460iVhArr, this.mIsNeedForceUpload, tags);
                    return;
                }
                reportEvilMethod("evil_method_data_null");
            }
        }
    }

    public static void reportEvilMethod(long[] jArr, long j, long j2, long j3, String str, boolean z) {
        String strRelease;
        String strLIZ = C1276150jCk.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            strRelease = ActivityLifeObserver.getInstance().getTopActivityClassName();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(ActivityLifeObserver.getInstance().getTopActivityClassName());
            strRelease = StringBuilderCache.release(sb);
        }
        AsyncEventManager asyncEventManager = AsyncEventManager.getInstance();
        ActivityLifeObserver.getInstance().isForeground();
        asyncEventManager.post(new RunnableC1284660jQT(strRelease, jArr, j, j2, j3, str, System.currentTimeMillis(), PerfMonitorManager.getInstance().getLastMessageItem(), z, tags));
    }
}
