package com.ss.android.agilelogger;

import X.C0G2O;
import X.C0H7O;
import X.C1241560iIx;
import X.C1257260iiH;
import X.C1279150jHa;
import X.C2322051Fo8;
import X.C2322081FoB;
import X.C2322091FoC;
import X.C2322221FoP;
import X.C631102Rm;
import X.InterfaceC2321461FnB;
import X.InterfaceC2322201FoN;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Alog;
import com.bytedance.android.alog.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.experiment.AnrAlogLongMessageOpt;
import com.ss.android.ugc.aweme.lancet.ALogAsyncLancet;
import com.ss.android.ugc.aweme.lancet.ALogLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALog {
    public static volatile Set<String> mBlockTagSet = null;
    public static int prio = 3;
    public static volatile Handler sAsyncHandler;
    public static HandlerThread sAsyncLogThread;
    public static volatile ALogConfig sConfig;
    public static volatile boolean sDebug;
    public static volatile ILogCacheCallback sILogCacheCallback;
    public static volatile boolean sInitSuccess;
    public static volatile List<InterfaceC2321461FnB> sINativeFuncAddrCallbackList = new ArrayList();
    public static ScheduledExecutorService sOuterExecutorService = null;
    public static volatile Alog mainThreadRef = null;
    public static CopyOnWriteArrayList<WeakReference<Alog>> sStandaloneInstances = new CopyOnWriteArrayList<>();
    public static volatile ExecutorService sSingleThreadExecutor = null;
    public static volatile boolean sInitialized = false;
    public static Object sInitLock = new Object();
    public static volatile List<C0G2O> sLogFileDeleteListeners = null;
    public static final ThreadLocal<Long> sThreadId = new ThreadLocal<Long>() { // from class: X.02h3
        @Override // java.lang.ThreadLocal
        public final Long initialValue() {
            return Long.valueOf(Process.myTid());
        }
    };

    public static void changeLevel(int i) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_changeLevel(i);
    }

    public static void d(String str, String str2) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_d(str, str2);
    }

    public static void e(String str, String str2) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_e(str, str2);
    }

    public static void forceLogSharding() {
    }

    public static void i(String str, String str2) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_i(str, str2);
    }

    public static int level2AlogCoreLevel(int i) {
        return i - 2;
    }

    public static void postAsyncLog(int i, String str, String str2, Throwable th, FormatUtils.TYPE type, Object obj) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogAsyncLancet_postAsyncLog(i, str, str2, th, type, obj);
    }

    public static void setPrintStackTrace(boolean z) {
    }

    public static void setsPackageClassName(String str) {
    }

    public static void w(String str, String str2) {
        com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_w(str, str2);
    }

    public static Set<String> getBlockTagSet() {
        return mBlockTagSet;
    }

    public static List<InterfaceC2321461FnB> getNativeFuncAddrCallbackList() {
        return sINativeFuncAddrCallbackList;
    }

    public static boolean isInitSuccess() {
        return sInitSuccess;
    }

    /* loaded from: classes35.dex */
    public static class LogInstance {
        public static volatile ExecutorService LIZIZ;
        public final Alog LIZ;

        public long getNativeRef() {
            return this.LIZ.LJII;
        }

        public LogInstance(Alog alog, final String str) {
            this.LIZ = alog;
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxJ
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Alog_instance-");
                    sb.append(str);
                    ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                    return transmitThread;
                }
            });
        }

        public final List<String> LIZ(long j, long j2) {
            long j3 = j * 1000;
            long j4 = j2 * 1000;
            ArrayList arrayList = new ArrayList();
            try {
                for (File file : this.LIZ.LJI(j3, j4)) {
                    arrayList.add(file.getAbsolutePath());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.ALog$LogInstance", "getFiles", "java/lang/Exception", ProfileManager.VERSION);
            }
            return arrayList;
        }

        public final void LIZJ(final String str, final String str2) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(2, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12am
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(2);
                        this.e.LIZ.LJIJ(iLevel2AlogCoreLevel, str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }

        public void d(final String str, final String str2) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(3, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12an
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(3);
                        this.e.LIZ.LJIJ(iLevel2AlogCoreLevel, str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }

        public void e(final String str, final String str2) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(6, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12aq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(6);
                        this.e.LIZ.LJIJ(iLevel2AlogCoreLevel, str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }

        public void i(final String str, final String str2) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(4, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12ao
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(4);
                        this.e.LIZ.LJIJ(iLevel2AlogCoreLevel, str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }

        public void w(final String str, final String str2) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(5, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12ap
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(5);
                        this.e.LIZ.LJIJ(iLevel2AlogCoreLevel, str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }

        public final void LIZIZ(final int i, final String str, final Throwable th) {
            final long threadId = ALog.getThreadId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (ALog.checkPrioAndTag(i, str) && LIZIZ != null) {
                LIZIZ.submit(new Runnable() { // from class: X.12ar
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = FormatUtils.format(FormatUtils.TYPE.THROWABLE, th);
                        this.f.LIZ.LJIJ(ALog.level2AlogCoreLevel(i), str, threadId, str2, jCurrentTimeMillis);
                    }
                });
            }
        }
    }

    public static long getALogSimpleInitFuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LJII();
        }
        return 0L;
    }

    public static long getALogSimpleWriteAsyncFuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LJIIIIZZ();
        }
        return 0L;
    }

    public static long getALogSimpleWriteFuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LJIIIZ();
        }
        return 0L;
    }

    public static long getALogWriteFuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LJFF();
        }
        return 0L;
    }

    public static long getAlogNativeFlushV2FuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LIZLLL();
        }
        return 0L;
    }

    public static long getAlogNativeLogStoreDirFuncAddr() {
        if (Log.LIZ != null) {
            return Log.LIZ.LJ();
        }
        return 0L;
    }

    public static long getThreadId() {
        return sThreadId.get().longValue();
    }

    public static String getStatus() {
        try {
            return Log.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.ALog", "gsta", "java/lang/Exception", ProfileManager.VERSION);
            return "getStatus exception";
        }
    }

    public static void destroy() {
        Alog.nativeSetDefaultInstance(0L);
        Log.LIZ.LIZIZ();
        Log.LIZ = null;
        if (mainThreadRef != null) {
            mainThreadRef.LIZIZ();
        }
        if (sAsyncHandler != null) {
            sAsyncLogThread.quit();
            sAsyncLogThread = null;
            sAsyncHandler = null;
        }
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.shutdown();
            sSingleThreadExecutor = null;
        }
    }

    public static void flush() {
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.execute(new Runnable() { // from class: X.1FoI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log.LIZ();
                }
            });
        }
        if (sAsyncHandler != null) {
            sAsyncHandler.sendEmptyMessage(2);
        }
        Log.LIZ();
        if (mainThreadRef != null) {
            mainThreadRef.LIZ();
        }
    }

    public static void release() {
        Alog.nativeSetDefaultInstance(0L);
        Log.LIZ.LIZIZ();
        Log.LIZ = null;
        if (mainThreadRef != null) {
            mainThreadRef.LIZIZ();
        }
        if (sAsyncHandler != null) {
            sAsyncLogThread.quit();
            sAsyncLogThread = null;
            sAsyncHandler = null;
        }
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.shutdown();
            sSingleThreadExecutor = null;
        }
    }

    public static void asyncFlush() {
        Alog alog;
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.execute(new Runnable() { // from class: X.1FoJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log.LIZ();
                }
            });
        } else if (sAsyncHandler != null) {
            sAsyncHandler.sendEmptyMessage(2);
        }
        Log.LIZ();
        if (mainThreadRef != null) {
            mainThreadRef.LIZ();
        }
        Iterator<WeakReference<Alog>> it = sStandaloneInstances.iterator();
        while (it.hasNext()) {
            WeakReference<Alog> next = it.next();
            if (next != null && (alog = next.get()) != null) {
                alog.LIZ();
            }
        }
    }

    public static HashMap<String, String> getLastFetchErrorInfo() {
        if (Log.LIZ != null) {
            Log.LIZ.getClass();
            HashMap<String, String> map = new HashMap<>();
            map.put("start", Long.toString(C631102Rm.LIZ));
            map.put("end", Long.toString(C631102Rm.LIZIZ));
            map.put(MiPushCommandMessage.KEY_REASON, C631102Rm.LIZLLL);
            if (C631102Rm.LIZJ != null) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = C631102Rm.LIZJ.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (next.endsWith(".alog.hot")) {
                        next = next.substring(0, next.length() - 9);
                    }
                    sb.append(next);
                    sb.append(";");
                }
                map.put("file", sb.toString());
            }
            C631102Rm.LIZLLL = null;
            C631102Rm.LIZJ = null;
            return map;
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.put(MiPushCommandMessage.KEY_REASON, "Log.instance does not exist");
        return map2;
    }

    public static void syncFlush() {
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.execute(new Runnable() { // from class: X.1FoG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log.LIZ();
                }
            });
        }
        if (sAsyncHandler != null) {
            sAsyncHandler.sendEmptyMessage(2);
        }
        if (Log.LIZ != null) {
            Log.LIZ.LJIILJJIL();
        }
        if (mainThreadRef != null) {
            mainThreadRef.LJIILJJIL();
        }
        Iterator<WeakReference<Alog>> it = sStandaloneInstances.iterator();
        while (it.hasNext()) {
            Alog alog = it.next().get();
            if (alog != null) {
                alog.LJIILJJIL();
            }
        }
    }

    public static void setEnableLogWrite(boolean z) {
        Alog.LJIIJJI(z);
    }

    public static void setILogCacheCallback(ILogCacheCallback iLogCacheCallback) {
        sILogCacheCallback = iLogCacheCallback;
    }

    public static void setOuterExecutorService(ScheduledExecutorService scheduledExecutorService) {
        sOuterExecutorService = scheduledExecutorService;
    }

    public static void setZstdOptType(int i) {
        Alog.LJIIZILJ = i;
    }

    public static void addNativeFuncAddrCallback(InterfaceC2321461FnB interfaceC2321461FnB) {
        sINativeFuncAddrCallbackList.add(interfaceC2321461FnB);
    }

    public static void setBlockTagSet(Set<String> set) {
        mBlockTagSet = Collections.unmodifiableSet(set);
    }

    public static void removeLogFileDeleteListener(C0G2O c0g2o) {
        if (c0g2o != null && sLogFileDeleteListeners != null) {
            sLogFileDeleteListeners.remove(c0g2o);
        }
    }

    public static void addLogFileDeleteListener(C0G2O c0g2o) {
        if (c0g2o == null) {
            return;
        }
        if (sLogFileDeleteListeners == null) {
            sLogFileDeleteListeners = new CopyOnWriteArrayList();
        }
        if (!sLogFileDeleteListeners.contains(c0g2o)) {
            sLogFileDeleteListeners.add(c0g2o);
        }
    }

    public static void com_ss_android_agilelogger_ALog__changeLevel$___twin___(int i) {
        prio = i;
        int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
        if (Log.LIZ != null) {
            Log.LIZ.LJIIL(iLevel2AlogCoreLevel);
        }
        if (mainThreadRef != null) {
            mainThreadRef.LJIIL(level2AlogCoreLevel(i));
        }
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_changeLevel(int i) {
        if (ALogLancet.AlogMonitor.isMiuiProcess()) {
            com_ss_android_agilelogger_ALog__changeLevel$___twin___(i);
            return;
        }
        if (C1279150jHa.LIZ == -1) {
            C1279150jHa.LIZ = i;
        }
        com_ss_android_agilelogger_ALog__changeLevel$___twin___(i);
    }

    public static void removeMessageInterceptor(InterfaceC2322201FoN interfaceC2322201FoN) {
        if (interfaceC2322201FoN != null) {
            if (Alog.LJIILJJIL != null) {
                ((CopyOnWriteArrayList) Alog.LJIILJJIL).remove(interfaceC2322201FoN);
                return;
            }
            return;
        }
        int i = Alog.LJIIIIZZ;
    }

    public static void setDebug(boolean z) {
        sDebug = z;
        boolean z2 = sDebug;
        if (Log.LIZ != null) {
            Log.LIZ.LJIILIIL(z2);
        }
        if (mainThreadRef != null) {
            mainThreadRef.LJIILIIL(sDebug);
        }
    }

    public static void addMessageInterceptor(InterfaceC2322201FoN interfaceC2322201FoN) {
        if (interfaceC2322201FoN == null) {
            int i = Alog.LJIIIIZZ;
            return;
        }
        if (Alog.LJIILJJIL == null) {
            Alog.LJIILJJIL = new CopyOnWriteArrayList();
        }
        if (((CopyOnWriteArrayList) Alog.LJIILJJIL).contains(interfaceC2322201FoN)) {
            return;
        }
        ((CopyOnWriteArrayList) Alog.LJIILJJIL).add(interfaceC2322201FoN);
    }

    public static void writeCachedItems(Queue<LogItem> queue) {
        for (LogItem logItem : queue) {
            if (checkPrioAndTag(logItem.mLevel, logItem.mTag)) {
                handleItemMsg(logItem);
                Log.LIZJ(level2AlogCoreLevel(logItem.mLevel), logItem.mTag, logItem.mMsg);
            }
        }
    }

    public static void timedSyncFlush(int i) {
        if (sSingleThreadExecutor != null) {
            sSingleThreadExecutor.execute(new Runnable() { // from class: X.1FoH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log.LIZ();
                }
            });
        }
        if (sAsyncHandler != null) {
            sAsyncHandler.sendEmptyMessage(2);
        }
        if (Log.LIZ != null) {
            Log.LIZ.LJIILL(i);
        }
        if (mainThreadRef != null) {
            mainThreadRef.LJIILL(i);
        }
        Iterator<WeakReference<Alog>> it = sStandaloneInstances.iterator();
        while (it.hasNext()) {
            Alog alog = it.next().get();
            if (alog != null) {
                alog.LJIILL(i);
            }
        }
    }

    public static void handleAsyncLog(C2322091FoC c2322091FoC) {
        String strRelease;
        int iLevel2AlogCoreLevel = level2AlogCoreLevel(c2322091FoC.LIZ);
        String strRelease2 = "";
        FormatUtils.TYPE type = c2322091FoC.LJ;
        if (type == null) {
            if (c2322091FoC.LIZLLL == null) {
                strRelease2 = c2322091FoC.LIZJ;
            } else {
                if (c2322091FoC.LIZJ == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c2322091FoC.LIZJ);
                    sb.append("\n");
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(StackTraceUtils.getStackTraceString(c2322091FoC.LIZLLL));
                strRelease2 = StringBuilderCache.release(sb2);
            }
        } else {
            FormatUtils.TYPE type2 = FormatUtils.TYPE.BORDER;
            if (type == type2) {
                strRelease2 = FormatUtils.format(type2, c2322091FoC.LIZJ);
            } else {
                FormatUtils.TYPE type3 = FormatUtils.TYPE.JSON;
                if (type == type3) {
                    strRelease2 = FormatUtils.format(type3, c2322091FoC.LIZJ);
                } else {
                    FormatUtils.TYPE type4 = FormatUtils.TYPE.BUNDLE;
                    if (type == type4) {
                        strRelease2 = FormatUtils.format(type4, (Bundle) c2322091FoC.LJFF);
                    } else {
                        FormatUtils.TYPE type5 = FormatUtils.TYPE.INTENT;
                        if (type == type5) {
                            strRelease2 = FormatUtils.format(type5, (Intent) c2322091FoC.LJFF);
                        } else {
                            FormatUtils.TYPE type6 = FormatUtils.TYPE.THROWABLE;
                            if (type == type6) {
                                strRelease2 = FormatUtils.format(type6, (Throwable) c2322091FoC.LJFF);
                            } else {
                                FormatUtils.TYPE type7 = FormatUtils.TYPE.THREAD;
                                if (type == type7) {
                                    strRelease2 = FormatUtils.format(type7, (Thread) c2322091FoC.LJFF);
                                } else {
                                    FormatUtils.TYPE type8 = FormatUtils.TYPE.STACKTRACE;
                                    if (type == type8) {
                                        strRelease2 = FormatUtils.format(type8, (StackTraceElement[]) c2322091FoC.LJFF);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        String str = c2322091FoC.LIZIZ;
        long j = c2322091FoC.LJI;
        long j2 = c2322091FoC.LJII;
        if (Log.LIZ != null) {
            Log.LIZ.LJIJ(iLevel2AlogCoreLevel, str, j, strRelease2, j2);
        }
        c2322091FoC.LIZIZ = null;
        c2322091FoC.LIZJ = null;
        c2322091FoC.LIZLLL = null;
        c2322091FoC.LJ = null;
        c2322091FoC.LJFF = null;
        c2322091FoC.LJI = -1L;
        c2322091FoC.LJII = 0L;
        c2322091FoC.LJIIIIZZ = null;
        synchronized (C2322091FoC.LJIIIZ) {
            int i = C2322091FoC.LJIIJJI;
            if (i < 50) {
                c2322091FoC.LJIIIIZZ = C2322091FoC.LJIIJ;
                C2322091FoC.LJIIJ = c2322091FoC;
                C2322091FoC.LJIIJJI = i + 1;
            }
        }
    }

    public static void handleItemMsg(LogItem logItem) {
        String strRelease;
        switch (C2322081FoB.LIZ[logItem.mFormatType.ordinal()]) {
            case 1:
                strRelease = (String) logItem.mObj;
                break;
            case 2:
                if (logItem.mObj2 == null) {
                    strRelease = StackTraceUtils.getStackTraceString((Throwable) logItem.mObj);
                    break;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(logItem.mObj2);
                    sb.append(StackTraceUtils.getStackTraceString((Throwable) logItem.mObj));
                    strRelease = StringBuilderCache.release(sb);
                    break;
                }
            case 3:
            case 4:
                strRelease = FormatUtils.format(logItem.mFormatType, (String) logItem.mObj);
                break;
            case 5:
                strRelease = FormatUtils.format(logItem.mFormatType, (Bundle) logItem.mObj);
                break;
            case 6:
                strRelease = FormatUtils.format(logItem.mFormatType, (Intent) logItem.mObj);
                break;
            case 7:
                strRelease = FormatUtils.format(logItem.mFormatType, (Throwable) logItem.mObj);
                break;
            case 8:
                strRelease = FormatUtils.format(logItem.mFormatType, (Thread) logItem.mObj);
                break;
            case 9:
                strRelease = FormatUtils.format(logItem.mFormatType, (StackTraceElement[]) logItem.mObj);
                break;
            default:
                strRelease = "";
                break;
        }
        logItem.mMsg = strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x026f A[PHI: r1
      0x026f: PHI (r1v10 java.util.Queue<com.ss.android.agilelogger.LogItem>) = (r1v8 java.util.Queue<com.ss.android.agilelogger.LogItem>), (r1v12 java.util.Queue<com.ss.android.agilelogger.LogItem>) binds: [B:91:0x0245, B:98:0x026c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean init(com.ss.android.agilelogger.ALogConfig r15) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.agilelogger.ALog.init(com.ss.android.agilelogger.ALogConfig):boolean");
    }

    public static boolean checkPrioAndTag(int i, String str) {
        if (i < prio) {
            return false;
        }
        Set<String> set = mBlockTagSet;
        if (set != null && !TextUtils.isEmpty(str) && set.contains(str)) {
            return false;
        }
        return true;
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_d(String str, String str2) {
        if (ALogLancet.AlogMonitor.isMiuiProcess()) {
            com_ss_android_agilelogger_ALog__d$___twin___(str, str2);
        } else {
            if (ALogLancet.sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = ALogLancet.clipMsg(str, str2);
            }
            ALogLancet.AlogMonitor.monitor(str, str2);
            com_ss_android_agilelogger_ALog__d$___twin___(str, str2);
        }
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_e(String str, String str2) {
        if (ALogLancet.AlogMonitor.isMiuiProcess()) {
            com_ss_android_agilelogger_ALog__e$___twin___(str, str2);
        } else {
            if (ALogLancet.sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = ALogLancet.clipMsg(str, str2);
            }
            ALogLancet.AlogMonitor.monitor(str, str2);
            com_ss_android_agilelogger_ALog__e$___twin___(str, str2);
        }
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_i(String str, String str2) {
        if (ALogLancet.AlogMonitor.isMiuiProcess()) {
            com_ss_android_agilelogger_ALog__i$___twin___(str, str2);
        } else {
            if (ALogLancet.sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = ALogLancet.clipMsg(str, str2);
            }
            ALogLancet.AlogMonitor.monitor(str, str2);
            com_ss_android_agilelogger_ALog__i$___twin___(str, str2);
        }
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogLancet_w(String str, String str2) {
        if (ALogLancet.AlogMonitor.isMiuiProcess()) {
            com_ss_android_agilelogger_ALog__w$___twin___(str, str2);
        } else {
            if (ALogLancet.sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = ALogLancet.clipMsg(str, str2);
            }
            ALogLancet.AlogMonitor.monitor(str, str2);
            com_ss_android_agilelogger_ALog__w$___twin___(str, str2);
        }
    }

    public static LogInstance createInstance(String str, Context context) {
        if (context == null) {
            return null;
        }
        return createInstance(str, new ALogConfig.Builder(context).build());
    }

    public static void com_ss_android_agilelogger_ALog__d$___twin___(String str, String str2) {
        if (checkPrioAndTag(3, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(3, str, str2);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(3, str, str2);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(3, str, str2);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(3, str, str2);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(1, str, str2);
            } else {
                Log.LIZLLL(1, str, str2);
            }
        }
    }

    public static void com_ss_android_agilelogger_ALog__e$___twin___(String str, String str2) {
        if (checkPrioAndTag(6, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(6, str, str2);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(6, str, str2);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(6, str, str2);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(6, str, str2);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(4, str, str2);
            } else {
                Log.LIZLLL(4, str, str2);
            }
        }
    }

    public static void com_ss_android_agilelogger_ALog__i$___twin___(String str, String str2) {
        if (checkPrioAndTag(4, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(4, str, str2);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(4, str, str2);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(4, str, str2);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(4, str, str2);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(2, str, str2);
            } else {
                Log.LIZLLL(2, str, str2);
            }
        }
    }

    public static void com_ss_android_agilelogger_ALog__w$___twin___(String str, String str2) {
        if (checkPrioAndTag(5, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(5, str, str2);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(5, str, str2);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(5, str, str2);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(5, str, str2);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(3, str, str2);
            } else {
                Log.LIZLLL(3, str, str2);
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (checkPrioAndTag(6, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(6, str, null, th, null, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(6, str, null, th, null, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(6, str, null, th, null, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(6, str, null, th, null, null);
                    return;
                }
            }
            String stackTraceString = StackTraceUtils.getStackTraceString(th);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(4, str, stackTraceString);
            } else {
                Log.LIZLLL(4, str, stackTraceString);
            }
        }
    }

    public static void removeLegacyFiles(String str, String str2) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File file = new File(str);
        if (file.exists() && (fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: X.1Dnd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str3) {
                return str3.startsWith(".logCache_");
            }
        })) != null) {
            for (File file2 : fileArrListFiles2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        File file3 = new File(str2);
        if (file3.exists() && (fileArrListFiles = file3.listFiles(new FilenameFilter() { // from class: X.1FoL
            @Override // java.io.FilenameFilter
            public final boolean accept(File file4, String str3) {
                if (str3.endsWith(".hoting")) {
                    return true;
                }
                if (str3.endsWith(".hot") && !str3.endsWith(".alog.hot")) {
                    return true;
                }
                return false;
            }
        })) != null) {
            for (File file4 : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
            }
        }
    }

    public static void v(String str, String str2) {
        if (checkPrioAndTag(2, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(2, str, str2);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(2, str, str2);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(2, str, str2);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(2, str, str2);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(0, str, str2);
            } else {
                Log.LIZLLL(0, str, str2);
            }
        }
    }

    public static void w(String str, Throwable th) {
        if (checkPrioAndTag(5, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(5, str, null, th, null, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(5, str, null, th, null, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(5, str, null, th, null, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(5, str, null, th, null, null);
                    return;
                }
            }
            String stackTraceString = StackTraceUtils.getStackTraceString(th);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(3, str, stackTraceString);
            } else {
                Log.LIZLLL(3, str, stackTraceString);
            }
        }
    }

    public static List<String> getALogFiles(long j, long j2) {
        long j3 = j * 1000;
        long j4 = j2 * 1000;
        HashSet hashSet = new HashSet();
        if (mainThreadRef != null) {
            for (File file : mainThreadRef.LJI(j3, j4)) {
                hashSet.add(file.getAbsolutePath());
            }
        }
        if (sConfig != null && sConfig.getContext() != null) {
            for (File file2 : C631102Rm.LIZ(j3, j4, sConfig.getLogDirPath(), null, null)) {
                hashSet.add(file2.getAbsolutePath());
            }
            File file3 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(sConfig.getContext()), "aloginstances");
            if (!file3.exists()) {
                file3.mkdir();
            }
            for (File file4 : file3.listFiles(new FileFilter() { // from class: X.1FNW
                @Override // java.io.FileFilter
                public final boolean accept(File file5) {
                    return file5.isDirectory();
                }
            })) {
                for (File file5 : C631102Rm.LIZ(j3, j4, file4.getAbsolutePath(), null, null)) {
                    hashSet.add(file5.getAbsolutePath());
                }
            }
        }
        return new ArrayList(hashSet);
    }

    public static LogInstance createInstance(String str, ALogConfig aLogConfig) {
        Alog.Compress compress;
        Alog.SymCrypt symCrypt;
        Alog.AsymCrypt asymCrypt;
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("alog_instance_settings", 1).getString("instances_config", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("instances");
                int iOptInt = jSONObject.optInt("total_size", 0);
                if (jSONArrayOptJSONArray != null && iOptInt > 0) {
                    JSONObject jSONObject2 = null;
                    int iOptInt2 = 0;
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt2 += jSONObjectOptJSONObject.optInt("size_weight", 0);
                            if (str.equals(jSONObjectOptJSONObject.optString("name"))) {
                                jSONObject2 = jSONObjectOptJSONObject;
                            }
                        }
                    }
                    if (jSONObject2 != null) {
                        aLogConfig.setMaxDirSize((int) ((jSONObject2.optInt("size_weight", 0) / iOptInt2) * iOptInt));
                    }
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.ALog", "createInstance", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (aLogConfig == null) {
            return null;
        }
        if (!sInitSuccess) {
            try {
                Alog.LJIIJ(new C2322221FoP());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.agilelogger.ALog", "createInstance", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        if (!C0H7O.LIZIZ(aLogConfig.getContext())) {
            aLogConfig.setMaxDirSize((int) (aLogConfig.getMaxDirSize() * aLogConfig.getSubProcessMaxDirSizeRatio()));
        }
        C2322051Fo8 c2322051Fo8 = new C2322051Fo8(aLogConfig.getContext());
        c2322051Fo8.LIZIZ(str);
        c2322051Fo8.LIZIZ = level2AlogCoreLevel(aLogConfig.getLevel());
        c2322051Fo8.LIZJ = sDebug;
        Context context = aLogConfig.getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aloginstances/");
        sb.append(str);
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdir();
        }
        c2322051Fo8.LJ = file.getAbsolutePath();
        c2322051Fo8.LJFF = aLogConfig.getPerSize();
        c2322051Fo8.LJI = aLogConfig.getMaxDirSize();
        c2322051Fo8.LJII = aLogConfig.getLogFileExpDays();
        Context context2 = aLogConfig.getContext();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aloginstances/");
        sb2.append(str);
        sb2.append("/buffer");
        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2), StringBuilderCache.release(sb2));
        if (!file2.exists()) {
            file2.mkdir();
        }
        c2322051Fo8.LJIIIIZZ = file2.getAbsolutePath();
        c2322051Fo8.LJIIIZ = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
        c2322051Fo8.LJIIJ = 196608;
        c2322051Fo8.LJIIL = Alog.Mode.SAFE.getValue();
        c2322051Fo8.LJIILIIL = Alog.TimeFormat.RAW.getValue();
        c2322051Fo8.LJIILJJIL = Alog.PrefixFormat.LEGACY.getValue();
        if (aLogConfig.isCompress()) {
            compress = Alog.Compress.ZSTD;
        } else {
            compress = Alog.Compress.NONE;
        }
        c2322051Fo8.LJIILL = compress.getValue();
        if (aLogConfig.isEncrypt()) {
            symCrypt = Alog.SymCrypt.TEA_16;
        } else {
            symCrypt = Alog.SymCrypt.NONE;
        }
        c2322051Fo8.LJIILLIIL = symCrypt.getValue();
        if (aLogConfig.isEncrypt()) {
            asymCrypt = Alog.AsymCrypt.EC_SECP256K1;
        } else {
            asymCrypt = Alog.AsymCrypt.NONE;
        }
        c2322051Fo8.LJIIZILJ = asymCrypt.getValue();
        c2322051Fo8.LJIJ = aLogConfig.getPubKey();
        if (sConfig != null) {
            aLogConfig = sConfig;
        }
        c2322051Fo8.LJIJI = aLogConfig.isNewEncrypt();
        Alog alogLIZ = c2322051Fo8.LIZ();
        if (alogLIZ == null) {
            return null;
        }
        sStandaloneInstances.add(new WeakReference<>(alogLIZ));
        return new LogInstance(alogLIZ, str);
    }

    public static void statcktrace(int i, String str, StackTraceElement[] stackTraceElementArr) {
        stacktrace(i, str, stackTraceElementArr);
    }

    public static void postAsyncLog(int i, String str, String str2) {
        postAsyncLog(i, str, str2, null, null, null);
    }

    public static void postAsyncLogByThreadPool(int i, String str, String str2) {
        postAsyncLogByThreadPool(i, str, str2, null, null, null);
    }

    public static void notifyLogFileDelete(String str, long j, int i) {
        if (sLogFileDeleteListeners == null) {
            return;
        }
        Iterator<C0G2O> it = sLogFileDeleteListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, j, str);
        }
    }

    public static void bundle(int i, String str, Bundle bundle) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.BUNDLE, bundle);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, null, null, FormatUtils.TYPE.BUNDLE, bundle);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.BUNDLE, bundle);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, null, null, FormatUtils.TYPE.BUNDLE, bundle);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str2 = FormatUtils.format(FormatUtils.TYPE.BUNDLE, bundle);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str2);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str2);
            }
        }
    }

    public static void header(int i, String str, String str2) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, str2, null, FormatUtils.TYPE.BORDER, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, str2, null, FormatUtils.TYPE.BORDER, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, str2, null, FormatUtils.TYPE.BORDER, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, str2, null, FormatUtils.TYPE.BORDER, null);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str3 = FormatUtils.format(FormatUtils.TYPE.BORDER, str2);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str3);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str3);
            }
        }
    }

    public static void intent(int i, String str, Intent intent) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.INTENT, intent);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, null, null, FormatUtils.TYPE.INTENT, intent);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.INTENT, intent);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, null, null, FormatUtils.TYPE.INTENT, intent);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str2 = FormatUtils.format(FormatUtils.TYPE.INTENT, intent);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str2);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str2);
            }
        }
    }

    public static void json(int i, String str, String str2) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, str2, null, FormatUtils.TYPE.JSON, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, str2, null, FormatUtils.TYPE.JSON, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, str2, null, FormatUtils.TYPE.JSON, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, str2, null, FormatUtils.TYPE.JSON, null);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str3 = FormatUtils.format(FormatUtils.TYPE.JSON, str2);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str3);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str3);
            }
        }
    }

    public static void stacktrace(int i, String str, StackTraceElement[] stackTraceElementArr) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.STACKTRACE, stackTraceElementArr);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, null, null, FormatUtils.TYPE.STACKTRACE, stackTraceElementArr);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.STACKTRACE, stackTraceElementArr);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, null, null, FormatUtils.TYPE.STACKTRACE, stackTraceElementArr);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str2 = FormatUtils.format(FormatUtils.TYPE.STACKTRACE, stackTraceElementArr);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str2);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str2);
            }
        }
    }

    public static void thread(int i, String str, Thread thread) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.THREAD, thread);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, null, null, FormatUtils.TYPE.THREAD, thread);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, null, null, FormatUtils.TYPE.THREAD, thread);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, null, null, FormatUtils.TYPE.THREAD, thread);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str2 = FormatUtils.format(FormatUtils.TYPE.THREAD, thread);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str2);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str2);
            }
        }
    }

    public static void throwable(int i, String str, Throwable th) {
        if (checkPrioAndTag(i, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, null, th, FormatUtils.TYPE.THROWABLE, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, null, th, FormatUtils.TYPE.THROWABLE, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, null, th, FormatUtils.TYPE.THROWABLE, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, null, null, FormatUtils.TYPE.THROWABLE, th);
                    return;
                }
            }
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            String str2 = FormatUtils.format(FormatUtils.TYPE.THROWABLE, th);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, str2);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, str2);
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (checkPrioAndTag(6, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(6, str, str2, th, null, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(6, str, str2, th, null, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(6, str, str2, th, null, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(6, str, str2, th, null, null);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("\n");
            sb.append(StackTraceUtils.getStackTraceString(th));
            String strRelease = StringBuilderCache.release(sb);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(4, str, strRelease);
            } else {
                Log.LIZLLL(4, str, strRelease);
            }
        }
    }

    public static void removeObsoleteInstance(String str, Context context, boolean z) {
        String absolutePath;
        String strLIZ;
        String strLIZ2 = C0H7O.LIZ();
        if (strLIZ2 == null || strLIZ2.contains(Constants.COLON_SEPARATOR)) {
            return;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ2);
            sb.append('-');
            strLIZ2 = StringBuilderCache.release(sb);
        }
        if (sConfig != null) {
            absolutePath = sConfig.getLogDirPath();
            strLIZ = sConfig.getBufferDirPath();
        } else {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "logs");
            if (!file.exists()) {
                file.mkdir();
            }
            absolutePath = file.getAbsolutePath();
            strLIZ = C1241560iIx.LIZ(context);
        }
        File file2 = new File(absolutePath);
        if (file2.exists() && file2.isDirectory()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("__");
            sb2.append(str);
            sb2.append(".alog.hot");
            String strRelease = StringBuilderCache.release(sb2);
            for (File file3 : file2.listFiles()) {
                String name = file3.getName();
                if (name != null && name.endsWith(strRelease) && name.contains(strLIZ2)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                }
            }
            File file4 = new File(strLIZ);
            if (file4.exists() && file4.isDirectory()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("__");
                sb3.append(str);
                String strRelease2 = StringBuilderCache.release(sb3);
                for (File file5 : file4.listFiles()) {
                    String name2 = file5.getName();
                    if (name2 != null && name2.contains(strRelease2) && name2.contains(strLIZ2)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                    }
                }
            }
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (checkPrioAndTag(5, str) && sConfig != null) {
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(5, str, str2, th, null, null);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(5, str, str2, th, null, null);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(5, str, str2, th, null, null);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(5, str, str2, th, null, null);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("\n");
            sb.append(StackTraceUtils.getStackTraceString(th));
            String strRelease = StringBuilderCache.release(sb);
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(3, str, strRelease);
            } else {
                Log.LIZLLL(3, str, strRelease);
            }
        }
    }

    public static List<String> getALogFiles(String str, String str2, long j, long j2) {
        return getALogFiles(j, j2);
    }

    public static void println(int i, String str, Object obj, FormatUtils.TYPE type) {
        String stackTraceString;
        if (checkPrioAndTag(i, str) && sConfig != null) {
            int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
            switch (C2322081FoB.LIZ[type.ordinal()]) {
                case 1:
                    stackTraceString = (String) obj;
                    break;
                case 2:
                    stackTraceString = StackTraceUtils.getStackTraceString((Throwable) obj);
                    break;
                case 3:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.BORDER, (String) obj);
                    break;
                case 4:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.JSON, (String) obj);
                    break;
                case 5:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.BUNDLE, (Bundle) obj);
                    break;
                case 6:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.INTENT, (Intent) obj);
                    break;
                case 7:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.THROWABLE, (Throwable) obj);
                    break;
                case 8:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.THREAD, (Thread) obj);
                    break;
                case 9:
                    stackTraceString = FormatUtils.format(FormatUtils.TYPE.STACKTRACE, (StackTraceElement[]) obj);
                    break;
                default:
                    stackTraceString = "";
                    break;
            }
            if (sConfig.enableOffloadInAllThread() && sSingleThreadExecutor != null) {
                postAsyncLogByThreadPool(i, str, stackTraceString);
                return;
            }
            if (sConfig.enableOffloadInAllThread() && sAsyncHandler != null) {
                postAsyncLog(i, str, stackTraceString);
                return;
            }
            boolean zLIZJ = C0H7O.LIZJ();
            if (zLIZJ) {
                if (sSingleThreadExecutor != null) {
                    postAsyncLogByThreadPool(i, str, stackTraceString);
                    return;
                } else if (sAsyncHandler != null) {
                    postAsyncLog(i, str, stackTraceString);
                    return;
                }
            }
            if (mainThreadRef != null && zLIZJ) {
                mainThreadRef.LJIIZILJ(iLevel2AlogCoreLevel, str, stackTraceString);
            } else {
                Log.LIZJ(iLevel2AlogCoreLevel, str, stackTraceString);
            }
        }
    }

    public static void writeAsyncLog(int i, String str, String str2, long j, long j2) {
        int iLevel2AlogCoreLevel = level2AlogCoreLevel(i);
        if (Log.LIZ != null) {
            Log.LIZ.LJIJ(iLevel2AlogCoreLevel, str, j, str2, j2);
        }
    }

    public static void postAsyncLogByThreadPool(final int i, final String str, final String str2, final Throwable th, final FormatUtils.TYPE type, final Object obj) {
        final long threadId = getThreadId();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        sSingleThreadExecutor.execute(new Runnable() { // from class: X.1Fo9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLevel2AlogCoreLevel = ALog.level2AlogCoreLevel(i);
                FormatUtils.TYPE type2 = type;
                String strRelease = "";
                if (type2 == null) {
                    if (th == null) {
                        strRelease = str2;
                    } else {
                        if (str2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("\n");
                            strRelease = StringBuilderCache.release(sb);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(StackTraceUtils.getStackTraceString(th));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                } else {
                    FormatUtils.TYPE type3 = FormatUtils.TYPE.BORDER;
                    if (type2 == type3) {
                        strRelease = FormatUtils.format(type3, str2);
                    } else {
                        FormatUtils.TYPE type4 = FormatUtils.TYPE.JSON;
                        if (type2 == type4) {
                            strRelease = FormatUtils.format(type4, str2);
                        } else {
                            FormatUtils.TYPE type5 = FormatUtils.TYPE.BUNDLE;
                            if (type2 == type5) {
                                strRelease = FormatUtils.format(type5, (Bundle) obj);
                            } else {
                                FormatUtils.TYPE type6 = FormatUtils.TYPE.INTENT;
                                if (type2 == type6) {
                                    strRelease = FormatUtils.format(type6, (Intent) obj);
                                } else {
                                    FormatUtils.TYPE type7 = FormatUtils.TYPE.THROWABLE;
                                    if (type2 == type7) {
                                        strRelease = FormatUtils.format(type7, (Throwable) obj);
                                    } else {
                                        FormatUtils.TYPE type8 = FormatUtils.TYPE.THREAD;
                                        if (type2 == type8) {
                                            strRelease = FormatUtils.format(type8, (Thread) obj);
                                        } else {
                                            FormatUtils.TYPE type9 = FormatUtils.TYPE.STACKTRACE;
                                            if (type2 == type9) {
                                                strRelease = FormatUtils.format(type9, (StackTraceElement[]) obj);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                String str3 = str;
                long j = threadId;
                long j2 = jCurrentTimeMillis;
                if (Log.LIZ != null) {
                    Log.LIZ.LJIJ(iLevel2AlogCoreLevel, str3, j, strRelease, j2);
                }
            }
        });
    }

    public static void com_ss_android_agilelogger_ALog__postAsyncLog$___twin___(int i, String str, String str2, Throwable th, FormatUtils.TYPE type, Object obj) {
        C2322091FoC c2322091FoC;
        synchronized (C2322091FoC.LJIIIZ) {
            c2322091FoC = C2322091FoC.LJIIJ;
            if (c2322091FoC != null) {
                C2322091FoC.LJIIJ = c2322091FoC.LJIIIIZZ;
                c2322091FoC.LJIIIIZZ = null;
                C2322091FoC.LJIIJJI--;
            } else {
                c2322091FoC = new C2322091FoC();
            }
        }
        c2322091FoC.LIZ = i;
        c2322091FoC.LIZIZ = str;
        c2322091FoC.LIZJ = str2;
        c2322091FoC.LIZLLL = th;
        c2322091FoC.LJ = type;
        c2322091FoC.LJFF = obj;
        c2322091FoC.LJI = getThreadId();
        c2322091FoC.LJII = System.currentTimeMillis();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = c2322091FoC;
        sAsyncHandler.sendMessage(messageObtain);
    }

    public static void com_ss_android_agilelogger_ALog_com_ss_android_ugc_aweme_lancet_ALogAsyncLancet_postAsyncLog(int i, String str, String str2, Throwable th, FormatUtils.TYPE type, Object obj) {
        if (ALogAsyncLancet.sDisablePostAsyncOpt) {
            com_ss_android_agilelogger_ALog__postAsyncLog$___twin___(i, str, str2, th, type, obj);
            return;
        }
        if (ALogAsyncLancet.sIsFirstRun) {
            ALogAsyncLancet.sIsFirstRun = false;
            if (ALogAsyncLancet.sEnableAlogOpt) {
                Lazy lazy = AnrAlogLongMessageOpt.LIZ;
                Npth.addTag("alogHighOpt", "true");
            }
        }
        if (ALogAsyncLancet.sEnableAlogOpt && ALogAsyncLancet.mainLogCache.size() > AnrAlogLongMessageOpt.LIZ()) {
            if (ALogAsyncLancet.cacheSize.incrementAndGet() > AnrAlogLongMessageOpt.LIZ()) {
                ALogAsyncLancet.submitTask(ALogAsyncLancet.writeCacheRunnable);
                ALogAsyncLancet.cacheSize.set(0);
                return;
            }
            return;
        }
        ALogAsyncLancet.mainLogCache.add(new ALogAsyncLancet.AsyncLogRunnable(i, str, str2, th, type, obj, ALogAsyncLancet.sMainTid, System.currentTimeMillis()));
        if (ALogAsyncLancet.cacheSize.incrementAndGet() > 5) {
            ALogAsyncLancet.submitTask(ALogAsyncLancet.writeCacheRunnable);
            ALogAsyncLancet.cacheSize.set(0);
        }
    }
}
