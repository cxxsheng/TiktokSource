package com.ss.android.ugc.aweme.base;

import X.C01DR;
import X.C1284060jPV;
import X.RunnableC1287300jUj;
import X.RunnableC1287310jUk;
import X.RunnableC1287320jUl;
import X.RunnableC1287330jUm;
import X.RunnableC1287340jUn;
import X.RunnableC1287350jUo;
import X.RunnableC1287360jUp;
import X.RunnableC1287370jUq;
import X.RunnableC1287380jUr;
import X.RunnableC1287390jUs;
import X.RunnableC1287400jUt;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.Apm;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorCommon;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class TerminalMonitor {
    public static final ExecutorService EXECUTOR_SERVICE;
    public static final ThreadFactory THREAD_FACTORY;
    public static final CopyOnWriteArrayList<Runnable> CACHE_RUNNABLE_LIST = new CopyOnWriteArrayList<>();
    public static final List<String> KEY_LIST = new ArrayList();

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: X.0HKu
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                ThreadMethodProxy.setPriority(threadNewThread, 10);
                return threadNewThread;
            }
        };
        THREAD_FACTORY = threadFactory;
        EXECUTOR_SERVICE = new TransmitThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), threadFactory, new ThreadPoolExecutor.DiscardOldestPolicy());
    }

    public static synchronized void doCacheRunnable() {
        CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = CACHE_RUNNABLE_LIST;
        if (copyOnWriteArrayList != null) {
            Iterator<Runnable> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                EXECUTOR_SERVICE.submit(it.next());
            }
            CACHE_RUNNABLE_LIST.clear();
        }
        EXECUTOR_SERVICE.submit(new Runnable() { // from class: X.0jUi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> list = TerminalMonitor.KEY_LIST;
                synchronized (list) {
                    if (list.size() != 0) {
                        Iterator<String> it2 = list.iterator();
                        while (it2.hasNext()) {
                            TerminalMonitor.EXECUTOR_SERVICE.submit(C1294220jft.LIZ(it2.next()));
                        }
                        TerminalMonitor.KEY_LIST.clear();
                        try {
                            C1294300jg1 c1294300jg1 = C1294220jft.LIZ;
                            c1294300jg1.close();
                            C1294300jg1.LIZLLL(c1294300jg1.a);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.TerminalMonitor$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        });
    }

    public static /* synthetic */ void lambda$monitorDebugReal$1a02b95d$1(String str) {
        MonitorUtils.monitorDebugReal(str);
    }

    public static /* synthetic */ void lambda$monitorCommonLog$2a2d8f5a$1(String str) {
        MonitorUtils.monitorCommonLog(str, null);
    }

    public static /* synthetic */ void lambda$monitorCommonLog$974fac50$1(String str) {
        MonitorUtils.monitorCommonLog(str, null);
    }

    public static void monitorDebugReal(String str) {
        postRunnble(new RunnableC1287350jUo(str));
    }

    public static synchronized void postRunnble(Runnable runnable) {
        if (MonitorCommon.getInstance() == null) {
            CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = CACHE_RUNNABLE_LIST;
            copyOnWriteArrayList.add(runnable);
            if (copyOnWriteArrayList.size() >= 200) {
                EXECUTOR_SERVICE.submit(new Runnable() { // from class: X.0jUh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final synchronized void run() {
                        synchronized (TerminalMonitor.KEY_LIST) {
                            C1294220jft.LIZIZ();
                            Iterator<Runnable> it = TerminalMonitor.CACHE_RUNNABLE_LIST.iterator();
                            while (it.hasNext()) {
                                Runnable next = it.next();
                                String strValueOf = String.valueOf(next.hashCode());
                                C1294220jft.LIZJ(next, strValueOf);
                                TerminalMonitor.KEY_LIST.add(strValueOf);
                            }
                            TerminalMonitor.CACHE_RUNNABLE_LIST.clear();
                        }
                    }
                });
            }
        } else {
            EXECUTOR_SERVICE.submit(runnable);
        }
    }

    public static /* synthetic */ void lambda$monitorOnCount$d1f89b49$1(String str, String str2) {
        MonitorUtils.monitorOnCount(str, str2);
    }

    public static void monitorDebugReal(String str, String str2) {
        MonitorUtils.monitorDebugReal(str, str2);
    }

    public static void monitorOnCount(String str, String str2) {
        postRunnble(new RunnableC1287360jUp(str, str2));
    }

    public static /* synthetic */ void lambda$monitorCommonLog$5cd09a6e$1(String str, String str2) {
        try {
            MonitorUtils.monitorCommonLog(str, new JSONObject(str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ter3", "lam5comlog18", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject) {
        if (skipLog(str, false, jSONObject)) {
            return;
        }
        if (jSONObject == null) {
            postRunnble(new RunnableC1287390jUs(str));
        } else {
            postRunnble(new RunnableC1287400jUt(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        }
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        MonitorUtils.monitorDuration(str, jSONObject, jSONObject2);
    }

    public static void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        MonitorUtils.monitorStatusRate(str, i, jSONObject);
    }

    public static void monitorDirectOnCount(String str, String str2, float f) {
        postRunnble(new RunnableC1287330jUm(str, str2, f));
    }

    public static void monitorDirectOnTimer(String str, String str2, float f) {
        postRunnble(new RunnableC1287320jUl(str, str2, f));
    }

    public static void monitorOnStore(String str, String str2, float f) {
        postRunnble(new RunnableC1287300jUj(str, str2, f));
    }

    public static void monitorOnTimer(String str, String str2, float f) {
        postRunnble(new RunnableC1287310jUk(str, str2, f));
    }

    public static /* synthetic */ void lambda$monitorCommonLog$75309636$1(String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("service", str2);
            MonitorUtils.monitorCommonLog(str3, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ter3", "lam5comlog19", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
        if (skipLog(str, false, jSONObject)) {
            return;
        }
        if (jSONObject == null) {
            postRunnble(new RunnableC1287370jUq(str));
        } else {
            postRunnble(new RunnableC1287380jUr(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str2, str));
        }
    }

    public static void monitorOnCount(String str, String str2, float f) {
        postRunnble(new RunnableC1287340jUn(str, str2, f));
    }

    public static void init(Context context, ApmStartConfig.Builder builder, int i) {
        if (1 == i) {
            ApmDelegate.getInstance().setSocketHookModeForAB(true, false);
        } else if (2 == i) {
            ApmDelegate.getInstance().setSocketHookModeForAB(true, true);
        } else {
            ApmDelegate.getInstance().setSocketHookModeForAB(false, false);
        }
        Apm.getInstance().start(builder.build());
        doCacheRunnable();
    }

    public static boolean skipLog(String str, boolean z, JSONObject jSONObject) {
        Lazy lazy = C01DR.LIZ;
        if (((Boolean) C01DR.LIZ.getValue()).booleanValue() && !ApmContext.isInternalTest() && !ApmContext.isDebugMode() && C1284060jPV.LJII(str, Boolean.valueOf(z), jSONObject)) {
            return true;
        }
        return false;
    }

    public static void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        MonitorUtils.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    public static void monitorApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        MonitorUtils.monitorApiError(j, j2, str, str2, str3, i, jSONObject);
    }

    public static void monitorSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        MonitorUtils.monitorSLA(j, j2, str, str2, str3, i, jSONObject);
    }
}
