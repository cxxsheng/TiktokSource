package com.bytedance.libcore.perfcollector;

import X.C1274450jA0;
import X.C1274460jA1;
import X.C1274490jA4;
import X.C1274500jA5;
import X.C1274510jA6;
import X.C1274580jAD;
import X.C1281930jM4;
import X.C1282000jMB;
import X.InterfaceC1273570j8a;
import X.InterfaceC1274470jA2;
import X.InterfaceC1276120jCh;
import X.RunnableC1274040j9L;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelCpuPerfCollector;
import com.bytedance.libcore.perfcollector.perflistener.ScalpelCpuPerfListenerManager;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.protos.MethodStack;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelCpuPerfCollector extends C1274580jAD implements InterfaceC1273570j8a {
    public static volatile boolean LJIIIZ;
    public static int LJIIJJI;
    public static final ScalpelCpuPerfCollector LIZIZ = new ScalpelCpuPerfCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(BalanceExecutionNormalLow.ID));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(161));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(163));
    public static final CopyOnWriteArrayList<MethodStack> LJFF = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, Integer> LJI = new ConcurrentHashMap<>();
    public static boolean LJII = true;
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(162));
    public static boolean LJIIJ = true ^ LJII;
    public static final RunnableC1274040j9L LJIIL = new Runnable() { // from class: X.0j9L
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ScalpelCpuPerfCollector scalpelCpuPerfCollector = ScalpelCpuPerfCollector.LIZIZ;
            scalpelCpuPerfCollector.getClass();
            try {
                C1274490jA4 c1274490jA4LJII = scalpelCpuPerfCollector.LJII();
                if (c1274490jA4LJII != null && (c1274490jA4LJII.LJ > 0.5d || c1274490jA4LJII.LIZLLL > 0.5d)) {
                    PerfDataManager.LIZIZ(c1274490jA4LJII.LIZ, PerfInfoType.TypeCpu, c1274490jA4LJII.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.ScalpelCpuPerfCollector", "getCpuInfoSafe", "java/lang/Exception", ProfileManager.VERSION);
            }
            C1274500jA5 c1274500jA5LJI = ScalpelCpuPerfCollector.LJI();
            if (c1274500jA5LJI != null) {
                PerfDataManager.LIZIZ(c1274500jA5LJI.LIZ, PerfInfoType.TypeCpuException, c1274500jA5LJI.LIZ());
            }
            if (scalpelCpuPerfCollector.LIZ) {
                scalpelCpuPerfCollector.LJIIIIZZ().postDelayed(this, 30000L);
            }
        }
    };
    public static final ScalpelCpuPerfCollector$cpuExceptionCollectorTask$1 LJIILIIL = new Runnable() { // from class: com.bytedance.libcore.perfcollector.ScalpelCpuPerfCollector$cpuExceptionCollectorTask$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            String threadName;
            try {
                ScalpelCpuPerfCollector.LJIIJJI++;
                ThreadGroup threadGroup = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getThreadGroup();
                if (threadGroup != null) {
                    int iActiveCount = threadGroup.activeCount();
                    int i = iActiveCount + (iActiveCount / 2);
                    Thread[] threadArr = new Thread[i];
                    threadGroup.enumerate(threadArr);
                    for (int i2 = 0; i2 < i; i2++) {
                        Thread thread = threadArr[i2];
                        if (thread != null && !Intrinsics.areEqual(thread, ThreadMethodProxy.currentThread()) && !Intrinsics.areEqual(thread, ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) && !TextUtils.isEmpty(thread.getName())) {
                            if (thread.getName().length() > 15) {
                                String name = thread.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "_thread.name");
                                threadName = name.substring(0, 15);
                                Intrinsics.checkNotNullExpressionValue(threadName, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            } else {
                                threadName = thread.getName();
                            }
                            if (ScalpelCpuPerfCollector.LJI.containsKey(threadName)) {
                                ScalpelCpuPerfCollector scalpelCpuPerfCollector = ScalpelCpuPerfCollector.LIZIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
                                StackTraceElement[] stackTrace = thread.getStackTrace();
                                scalpelCpuPerfCollector.getClass();
                                MethodStack methodStackLJFF = ScalpelCpuPerfCollector.LJFF(jCurrentTimeMillis, threadName, stackTrace);
                                if (methodStackLJFF != null) {
                                    CopyOnWriteArrayList<MethodStack> copyOnWriteArrayList = ScalpelCpuPerfCollector.LJFF;
                                    if (copyOnWriteArrayList.size() >= 400) {
                                        CollectionsKt__MutableCollectionsKt.removeFirstOrNull(copyOnWriteArrayList);
                                    }
                                    copyOnWriteArrayList.add(methodStackLJFF);
                                }
                            }
                        }
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll((List) ScalpelCpuPerfCollector.LJFF, (Function1) AFLambdaS385S0000000_27.get$arr$(7));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.ScalpelCpuPerfCollector$cpuExceptionCollectorTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (ScalpelCpuPerfCollector.LJIIIZ && ScalpelCpuPerfCollector.LJI.size() > 0 && ScalpelCpuPerfCollector.LJIIJJI <= 5) {
                ScalpelCpuPerfCollector.LIZIZ.LJIIIIZZ().postDelayed(this, ((Number) ScalpelCpuPerfCollector.LJIIIIZZ.getValue()).longValue());
            }
        }
    };

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
    }

    @Override // X.C1274580jAD
    public final void LJ() {
        this.LIZ = false;
        QmiHandler.removeCallbacks2(LJIIIIZZ(), LJIIL);
    }

    public final Handler LJIIIIZZ() {
        return (Handler) LJ.getValue();
    }

    @Override // X.C1274580jAD, X.InterfaceC1273540j8X
    public final void start() {
        if (this.LIZ) {
            return;
        }
        LJIIIIZZ().postDelayed(LJIIL, 30000L);
        this.LIZ = true;
    }

    public static C1274500jA5 LJI() {
        try {
            CopyOnWriteArrayList<MethodStack> copyOnWriteArrayList = LJFF;
            if (!copyOnWriteArrayList.isEmpty()) {
                C1274500jA5 c1274500jA5 = new C1274500jA5(System.currentTimeMillis());
                ((ArrayList) c1274500jA5.LIZLLL).addAll(copyOnWriteArrayList);
                copyOnWriteArrayList.clear();
                return c1274500jA5;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.ScalpelCpuPerfCollector", "getCpuExceptionStackInfoSafe", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final C1274490jA4 LJII() {
        InterfaceC1276120jCh interfaceC1276120jCh = (InterfaceC1276120jCh) LIZLLL.getValue();
        if (interfaceC1276120jCh == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        interfaceC1276120jCh.LJIIJJI();
        Lazy lazy = ScalpelCpuPerfListenerManager.LIZ;
        Iterator it = ((CopyOnWriteArrayList) ScalpelCpuPerfListenerManager.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1274470jA2) it.next()).LIZ(interfaceC1276120jCh);
        }
        C1274490jA4 c1274490jA4 = new C1274490jA4(jCurrentTimeMillis);
        c1274490jA4.LIZLLL = interfaceC1276120jCh.LJIIL();
        c1274490jA4.LJ = interfaceC1276120jCh.LJIIIZ();
        if (!LJII) {
            boolean zIsDebug = SAppContext.LIZ.isDebug();
            ArrayList arrayList = new ArrayList();
            List<C1282000jMB> listLJ = interfaceC1276120jCh.LJ(5);
            if (listLJ != null) {
                for (C1281930jM4 c1281930jM4 : listLJ) {
                    if (c1281930jM4.LJIILJJIL >= 0.03d || zIsDebug) {
                        C1274450jA0 c1274450jA0 = new C1274450jA0(c1281930jM4.LIZIZ);
                        String str = c1281930jM4.LIZ;
                        Intrinsics.checkNotNullExpressionValue(str, "srcInfo.processName");
                        c1274450jA0.LIZIZ = str;
                        c1274450jA0.LIZJ = c1281930jM4.LJIILJJIL;
                        c1274450jA0.LIZLLL = c1281930jM4.LJIILL;
                        arrayList.add(c1274450jA0);
                    }
                }
            }
            c1274490jA4.LJFF = arrayList;
            LJI.clear();
            if (interfaceC1276120jCh.LJIIL() < 0.4d && !zIsDebug) {
                LJIIIZ = false;
                QmiHandler.removeCallbacks2(LJIIIIZZ(), LJIILIIL);
            } else {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1274450jA0 c1274450jA02 = (C1274450jA0) it2.next();
                    if (c1274450jA02.LIZJ >= 0.1d || zIsDebug) {
                        LJI.put(c1274450jA02.LIZIZ, Integer.valueOf(c1274450jA02.LIZ));
                    }
                }
                if (!LJI.isEmpty()) {
                    LJIIIZ = true;
                    Handler handlerLJIIIIZZ = LJIIIIZZ();
                    ScalpelCpuPerfCollector$cpuExceptionCollectorTask$1 scalpelCpuPerfCollector$cpuExceptionCollectorTask$1 = LJIILIIL;
                    QmiHandler.removeCallbacks2(handlerLJIIIIZZ, scalpelCpuPerfCollector$cpuExceptionCollectorTask$1);
                    LJIIJJI = 0;
                    LJIIIIZZ().postDelayed(scalpelCpuPerfCollector$cpuExceptionCollectorTask$1, ((Number) LJIIIIZZ.getValue()).longValue());
                }
            }
            if (LJIIJ) {
                ArrayList arrayList2 = new ArrayList();
                List<C1274510jA6> listLJIIJ = interfaceC1276120jCh.LJIIJ();
                if (listLJIIJ != null) {
                    for (C1274510jA6 c1274510jA6 : listLJIIJ) {
                        if (c1274510jA6.LJFF < 0) {
                            LJIIJ = false;
                        } else {
                            String str2 = c1274510jA6.LIZ;
                            Intrinsics.checkNotNullExpressionValue(str2, "cpuClusterFreqInfo.name");
                            C1274460jA1 c1274460jA1 = new C1274460jA1(str2, c1274510jA6.LIZLLL);
                            c1274460jA1.LIZJ = c1274510jA6.LIZIZ.size();
                            c1274460jA1.LIZLLL = c1274510jA6.LJIIIIZZ;
                            arrayList2.add(c1274460jA1);
                        }
                    }
                }
                c1274490jA4.LJI = arrayList2;
            }
            c1274490jA4.LJII = interfaceC1276120jCh.LJI();
        }
        return c1274490jA4;
    }

    @Override // X.C1274580jAD, X.InterfaceC1273540j8X
    public final void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
        if (z) {
            return;
        }
        try {
            C1274490jA4 c1274490jA4LJII = LJII();
            if (c1274490jA4LJII != null) {
                perfInfoList.add(c1274490jA4LJII);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.ScalpelCpuPerfCollector", "getCpuInfoSafe", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1274500jA5 c1274500jA5LJI = LJI();
        if (c1274500jA5LJI != null) {
            perfInfoList.add(c1274500jA5LJI);
        }
    }

    public static MethodStack LJFF(long j, String str, StackTraceElement[] stackTraceElementArr) {
        int i = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            MethodStack.Builder builder = new MethodStack.Builder();
            builder.time = Long.valueOf(j);
            builder.thread_name = str;
            builder.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
            int length = stackTraceElementArr.length;
            int i2 = 0;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTraceElementArr[i];
                int i3 = i2 + 1;
                if (i2 < 30) {
                    String methodName = stackTraceElement.getMethodName();
                    if (!TextUtils.equals("getThreadStackTrace", methodName) && !TextUtils.equals("getStackTrace", methodName)) {
                        List<String> list = builder.methods;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) stackTraceElement.getClassName());
                        sb.append('.');
                        sb.append((Object) stackTraceElement.getMethodName());
                        list.add(StringBuilderCache.release(sb));
                    }
                }
                i++;
                i2 = i3;
            }
            return builder.build();
        }
        return null;
    }
}
