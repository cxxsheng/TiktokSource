package com.bytedance.monitor.collector;

import X.C0HTA;
import X.C1282690jNI;
import X.C1282720jNL;
import X.InterfaceC1282730jNM;
import X.InterfaceC1282740jNN;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.LockMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LockMonitorManager {
    public static volatile String lastJavaStack;
    public static volatile boolean openFetchStack;
    public static int position;
    public static C1282690jNI[] lockInfoQueue = new C1282690jNI[100];
    public static final BlockingQueue<String> sStackBlockingQueue = new LinkedBlockingQueue();
    public static final List<InterfaceC1282730jNM> sOnLockListenerList = new CopyOnWriteArrayList();
    public static ExecutorService sLockHandler = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0jGT
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "lock_handler_time");
            return transmitThread;
        }
    });
    public static ExecutorService sStackFetcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0jDs
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) throws SecurityException, IllegalArgumentException {
            TransmitThread transmitThread = new TransmitThread(runnable);
            Process.setThreadPriority(-20);
            ThreadMethodProxy.setName(transmitThread, "lock_stack_fetch");
            return transmitThread;
        }
    });
    public static boolean isLockMonitoring = false;

    public static void startLockDetect() {
        startLockDetect(30L);
    }

    public static void nativeGetJavaStack() {
        if (openFetchStack) {
            sStackFetcher.execute(new Runnable() { // from class: X.0jDr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String strLIZIZ = C1276860jDt.LIZIZ(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace());
                        BlockingQueue<String> blockingQueue = LockMonitorManager.sStackBlockingQueue;
                        synchronized (blockingQueue) {
                            if (blockingQueue.size() != 0) {
                                blockingQueue.clear();
                            }
                            blockingQueue.put(strLIZIZ);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mon.collector.LockMonitorManager$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static List<C1282690jNI> dumpLockInfo() {
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < 100; i++) {
            int i2 = (((position + 100) - i) - 1) % 100;
            C1282690jNI[] c1282690jNIArr = lockInfoQueue;
            C1282690jNI c1282690jNI = c1282690jNIArr[i2];
            c1282690jNIArr[i2] = null;
            if (c1282690jNI != null) {
                linkedList.add(c1282690jNI);
            }
        }
        return linkedList;
    }

    public static void endLockDetect(JSONObject jSONObject) throws JSONException {
        endLockDetect(jSONObject, true);
    }

    public static void setOpenFetchStack(boolean z) {
        openFetchStack = z;
        if (!z) {
            lastJavaStack = null;
        }
    }

    public static void unRegisterOnLockListener(InterfaceC1282730jNM interfaceC1282730jNM) {
        sOnLockListenerList.remove(interfaceC1282730jNM);
    }

    public static void dumpLockInfo(final InterfaceC1282740jNN interfaceC1282740jNN) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jO9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    InterfaceC1282740jNN interfaceC1282740jNN2 = interfaceC1282740jNN;
                    if (interfaceC1282740jNN2 != null) {
                        List<C1282690jNI> listDumpLockInfo = LockMonitorManager.dumpLockInfo();
                        C1282720jNL c1282720jNL = (C1282720jNL) interfaceC1282740jNN2;
                        if (listDumpLockInfo != null) {
                            ApmContext.isDebugMode();
                            Iterator<C1282690jNI> it = listDumpLockInfo.iterator();
                            while (it.hasNext()) {
                                try {
                                    JSONObject jSONObjectPackJsonData = LockMonitorManager.packJsonData(it.next(), c1282720jNL.LIZ);
                                    if (jSONObjectPackJsonData != null) {
                                        ApmContext.isDebugMode();
                                        ExceptionLogData exceptionLogData = new ExceptionLogData("block_monitor", jSONObjectPackJsonData);
                                        exceptionLogData.LIZJ = true;
                                        C1284700jQX.LJI().LIZIZ(exceptionLogData);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.mon.collector.LockMonitorManager$3", "onData", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("getClass");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.mon.collector.LockMonitorManager$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    interfaceC1282740jNN.getClass();
                }
            }
        });
    }

    public static void enqueue(C1282690jNI c1282690jNI) {
        if (c1282690jNI == null) {
            return;
        }
        C1282690jNI[] c1282690jNIArr = lockInfoQueue;
        int i = position;
        c1282690jNIArr[i] = c1282690jNI;
        position = (i + 1) % 100;
    }

    public static void nativePut(final String str) {
        sLockHandler.execute(new Runnable() { // from class: X.0jNJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final C1282690jNI c1282690jNILIZ = C1282690jNI.LIZ(str);
                    if (c1282690jNILIZ != null) {
                        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jNK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LockMonitorManager.enqueue(c1282690jNILIZ);
                            }
                        });
                        for (InterfaceC1282730jNM interfaceC1282730jNM : LockMonitorManager.sOnLockListenerList) {
                            if (interfaceC1282730jNM != null) {
                                interfaceC1282730jNM.LIZ();
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mon.collector.LockMonitorManager$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void registerOnLockListener(InterfaceC1282730jNM interfaceC1282730jNM) {
        if (interfaceC1282730jNM != null) {
            List<InterfaceC1282730jNM> list = sOnLockListenerList;
            if (!list.contains(interfaceC1282730jNM)) {
                list.add(interfaceC1282730jNM);
            }
        }
    }

    public static void reportLockInfo(JSONObject jSONObject) {
        dumpLockInfo(new C1282720jNL(jSONObject));
    }

    public static void startLockDetect(long j) {
        if (isLockMonitoring) {
            return;
        }
        isLockMonitoring = true;
        if (ApmContext.isMainProcessSimple()) {
            PerfMonitorManager.getInstance().enableAtrace();
            PerfMonitorManager.getInstance().enableLock();
            PerfMonitorManager.getInstance().openLockStackFetch(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String dumpLockInfo(long r9, long r11) {
        /*
            r7 = 100
            X.0jNI[] r6 = new X.C1282690jNI[r7]
            X.0jNI[] r0 = com.bytedance.monitor.collector.LockMonitorManager.lockInfoQueue
            r5 = 0
            java.lang.System.arraycopy(r0, r5, r6, r5, r7)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        Lf:
            int r0 = com.bytedance.monitor.collector.LockMonitorManager.position
            if (r0 < 0) goto L34
            int r0 = r0 + r5
            int r0 = r0 + 1
            int r0 = r0 % r7
            r8 = r6[r0]
            if (r8 == 0) goto L39
            long r2 = r8.LIZ
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 < 0) goto L28
            long r0 = r8.LIZIZ
            long r2 = r2 + r0
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 <= 0) goto L2b
        L28:
            r4.add(r8)
        L2b:
            long r2 = r8.LIZ
            long r0 = r8.LIZIZ
            long r2 = r2 + r0
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 >= 0) goto L39
        L34:
            java.lang.String r0 = r4.toString()
            return r0
        L39:
            int r5 = r5 + 1
            if (r5 >= r7) goto L34
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.monitor.collector.LockMonitorManager.dumpLockInfo(long, long):java.lang.String");
    }

    public static void endLockDetect(JSONObject jSONObject, boolean z) throws JSONException {
        if (!isLockMonitoring) {
            return;
        }
        try {
            jSONObject.put("is_lock", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LockMonitorManager", "endLockDetect", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        isLockMonitoring = false;
        if (ApmContext.isMainProcessSimple()) {
            if (z) {
                reportLockInfo(jSONObject);
            }
            PerfMonitorManager.getInstance().closeLockStackFetch();
            PerfMonitorManager.getInstance().disableAtrace();
        }
    }

    public static JSONObject packJsonData(C1282690jNI c1282690jNI, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("timestamp", c1282690jNI.LIZ);
            jSONObject2.put("crash_time", c1282690jNI.LIZ);
            jSONObject2.put("is_main_process", ApmContext.isMainProcess());
            jSONObject2.put("process_name", ApmContext.getCurrentProcessName());
            jSONObject2.put("block_duration", c1282690jNI.LIZIZ);
            jSONObject2.put("raw_dump_info", c1282690jNI.LIZJ);
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(c1282690jNI.LJFF)) {
                sb.append(c1282690jNI.LJFF.replace("\t", ""));
                sb.append("\n");
            }
            sb.append("-OwnerThread: ");
            sb.append(c1282690jNI.LJII);
            sb.append("\n");
            sb.append("-OwnerStack: ");
            sb.append(c1282690jNI.LJI);
            sb.append("\n");
            sb.append("-WaiterStack: ");
            sb.append(c1282690jNI.LJ);
            sb.append("\n");
            sb.append("-RawAtrace: ");
            sb.append(c1282690jNI.LIZJ);
            sb.append("\n");
            if (c1282690jNI.LIZLLL != null) {
                sb.append("-Activity: ");
                sb.append(c1282690jNI.LIZLLL);
                sb.append("\n");
            }
            JSONObject jSONObjectLIZIZ = C0HTA.LIZ().LIZIZ();
            jSONObjectLIZIZ.put("block_stack_type", "stack");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectLIZIZ.put(next, jSONObject.get(next));
            }
            jSONObject2.put("filters", jSONObjectLIZIZ);
            jSONObject2.put("stack", sb.toString());
            jSONObject2.put("event_type", "lag");
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LockMonitorManager", "packJsonData", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
