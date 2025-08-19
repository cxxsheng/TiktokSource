package com.bytedance.apm.block.trace;

import X.AbstractC1275190jBC;
import X.AbstractC1285950jSY;
import X.C1268610j0a;
import X.C1285850jSO;
import X.C1285960jSZ;
import X.C1285970jSa;
import X.C1287710jVO;
import X.InterfaceC1286550jTW;
import X.InterfaceC1287270jUg;
import X.RunnableC1285880jSR;
import X.RunnableC1285920jSV;
import X.WindowOnFrameMetricsAvailableListenerC1285890jSS;
import android.app.Activity;
import android.os.Build;
import android.os.Message;
import android.util.Printer;
import android.view.Choreographer;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.LooperPrinterUtils;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public final class MainThreadMonitor implements InterfaceC1287270jUg {
    public static final MainThreadMonitor LJJII = new MainThreadMonitor();
    public static boolean LJJIII;
    public static AbstractC1275190jBC LJJIIJ;
    public volatile boolean LIZ;
    public Object LJII;
    public Object[] LJIIIIZZ;
    public long[] LJIIIZ;
    public Method LJIIJ;
    public Choreographer LJIIJJI;
    public RunnableC1285920jSV LJIILJJIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIL;
    public InterfaceC1286550jTW LJJI;
    public boolean LJJIFFI;
    public final C1285960jSZ LIZIZ = new C1285960jSZ();
    public final long[] LIZJ = new long[4];
    public final List<AbstractC1275190jBC> LIZLLL = new CopyOnWriteArrayList();
    public boolean LJ = false;
    public boolean LJFF = false;
    public boolean LJI = false;
    public boolean LJIIL = false;
    public final C1268610j0a LJIILIIL = new C1268610j0a();
    public final ThreadWithHandler LJIILL = new ThreadWithHandler("looper_monitor");
    public final HashMap<Window, Window.OnFrameMetricsAvailableListener> LJIILLIIL = new HashMap<>();
    public long LJIJJLI = 0;
    public long LJJ = -1;

    @Override // X.InterfaceC1287270jUg
    public final void onBackground() {
    }

    public static class LooperThrowable extends Throwable {
        public final String className;
        public final StackTraceElement[] elements;

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }

        @Override // java.lang.Throwable
        public StackTraceElement[] getStackTrace() {
            return this.elements;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return this.className;
        }

        public LooperThrowable(String str, StackTraceElement[] stackTraceElementArr) {
            this.className = str;
            this.elements = stackTraceElementArr;
        }
    }

    public final int LJFF() {
        int size = ((CopyOnWriteArrayList) this.LIZLLL).size();
        boolean zLIZJ = C1285970jSa.LIZJ("block_monitor");
        if (LJJIII && !zLIZJ) {
            return size - 1;
        }
        return size;
    }

    @Override // X.InterfaceC1287270jUg
    public final void LIZ() {
        if (this.LJIIJJI == null && this.LJ && Build.VERSION.SDK_INT < 24) {
            try {
                this.LJIIJJI = Choreographer.getInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "onFront", "java/lang/Exception", ProfileManager.VERSION);
            }
            AsyncEventManager.getInstance().post(new RunnableC1285880jSR(this));
        }
    }

    public final void LJI() {
        if (this.LJJIFFI) {
            return;
        }
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ActivityLifeObserver.getInstance().register(this);
            C1285850jSO.LJ();
            C1285850jSO.LJ = new AbstractC1285950jSY() { // from class: X.0jSQ
                @Override // X.AbstractC1285950jSY
                public final boolean LIZJ() {
                    return this.LIZLLL.LIZ;
                }

                @Override // X.AbstractC1285950jSY
                public final void LIZIZ(String str) {
                    this.LIZ = true;
                    MainThreadMonitor mainThreadMonitor = this.LIZLLL;
                    mainThreadMonitor.LJI = true;
                    long[] jArr = mainThreadMonitor.LIZJ;
                    jArr[0] = AbstractC1285950jSY.LIZIZ;
                    jArr[2] = AbstractC1285950jSY.LIZJ;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) mainThreadMonitor.LIZLLL;
                    int size = copyOnWriteArrayList.size();
                    for (int i = 0; i < size; i++) {
                        try {
                            AbstractC1275190jBC abstractC1275190jBC = (AbstractC1275190jBC) copyOnWriteArrayList.get(i);
                            if (abstractC1275190jBC != null && !abstractC1275190jBC.isDispatchBegin()) {
                                abstractC1275190jBC.dispatchBegin(str);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "dispatchBegin", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                }

                @Override // X.AbstractC1285950jSY
                public final void LIZ(Message message) {
                    this.LIZ = false;
                    final MainThreadMonitor mainThreadMonitor = this.LIZLLL;
                    boolean z = mainThreadMonitor.LJFF;
                    if (mainThreadMonitor.LJ && Build.VERSION.SDK_INT < 24 && z) {
                        mainThreadMonitor.LIZIZ(mainThreadMonitor.LJIILJJIL);
                        mainThreadMonitor.LJFF = false;
                        final long j = AbstractC1285950jSY.LIZIZ;
                        final long j2 = mainThreadMonitor.LJJ;
                        if (mainThreadMonitor.LJIIIZ != null) {
                            if (PerfMonitorManager.getInstance().getFrameCallback() != null) {
                                PerfMonitorManager.getInstance().getFrameCallback().LIZ(mainThreadMonitor.LJIIIZ);
                            }
                            if (C1286560jTX.LIZ == null) {
                                synchronized (C1286560jTX.class) {
                                    if (C1286560jTX.LIZ == null) {
                                        C1286560jTX.LIZ = new C1286560jTX();
                                    }
                                }
                            }
                            C1286560jTX.LIZ.getClass();
                        }
                        if (Build.VERSION.SDK_INT < 24 && !((CopyOnWriteArrayList) mainThreadMonitor.LIZLLL).isEmpty()) {
                            mainThreadMonitor.LJIILIIL.LIZ(new Runnable() { // from class: X.0j3B
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Iterator it = ((CopyOnWriteArrayList) mainThreadMonitor.LIZLLL).iterator();
                                    while (it.hasNext()) {
                                        AbstractC1275190jBC abstractC1275190jBC = (AbstractC1275190jBC) it.next();
                                        if (abstractC1275190jBC != null) {
                                            abstractC1275190jBC.doFrame(ActivityLifeObserver.getInstance().getTopActivityClassName(), j2, j);
                                        }
                                    }
                                }
                            });
                        }
                    }
                    long[] jArr = mainThreadMonitor.LIZJ;
                    jArr[1] = AbstractC1285950jSY.LIZIZ;
                    jArr[3] = AbstractC1285950jSY.LIZJ;
                    try {
                        Iterator it = ((CopyOnWriteArrayList) mainThreadMonitor.LIZLLL).iterator();
                        while (it.hasNext()) {
                            AbstractC1275190jBC abstractC1275190jBC = (AbstractC1275190jBC) it.next();
                            if (abstractC1275190jBC != null && abstractC1275190jBC.isDispatchBegin()) {
                                long[] jArr2 = mainThreadMonitor.LIZJ;
                                abstractC1275190jBC.dispatchEnd(jArr2[0], jArr2[2], jArr2[1], jArr2[3], z);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "dispatchEnd", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    long[] jArr3 = mainThreadMonitor.LIZIZ.LIZ;
                    jArr3[0] = 0;
                    jArr3[1] = 0;
                    jArr3[2] = Long.MAX_VALUE;
                    jArr3[3] = 0;
                    mainThreadMonitor.LJI = false;
                }
            };
            this.LJJIFFI = true;
            return;
        }
        throw new AssertionError("must be init in main thread!");
    }

    public final synchronized void LJII() {
        if (!ApmContext.isMainProcessSimple()) {
            return;
        }
        if (this.LJJIFFI) {
            if (!this.LIZ) {
                this.LIZ = true;
            }
            if (this.LJ && Build.VERSION.SDK_INT < 24) {
                LIZIZ(this.LJIILJJIL);
            }
            return;
        }
        throw new RuntimeException("never init!");
    }

    @Override // X.InterfaceC1287270jUg
    public final void onActivityResume(Activity activity) {
        if (this.LJIJJ) {
            String name = activity.getClass().getName();
            if (!this.LJIILLIIL.containsKey(activity.getWindow())) {
                LIZJ(activity.getWindow(), name);
            }
        }
    }

    public final void LIZLLL(AbstractC1275190jBC abstractC1275190jBC) {
        if (abstractC1275190jBC == null) {
            return;
        }
        if (!this.LIZ) {
            LJII();
        }
        if (!((CopyOnWriteArrayList) this.LIZLLL).contains(abstractC1275190jBC)) {
            ((CopyOnWriteArrayList) this.LIZLLL).add(abstractC1275190jBC);
            if (this.LJIJ) {
                C1285850jSO.LJIIIIZZ();
            }
        }
    }

    public final synchronized void LIZIZ(Runnable runnable) {
        if (!this.LIZ) {
            return;
        }
        if (this.LJIIL) {
            return;
        }
        try {
            synchronized (this.LJII) {
                Method method = this.LJIIJ;
                if (method != null) {
                    method.invoke(this.LJIIIIZZ[0], -1L, runnable, null);
                    this.LJIIL = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "addFrameCallback", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJJI(AbstractC1275190jBC abstractC1275190jBC) throws NoSuchFieldException, SecurityException {
        ((CopyOnWriteArrayList) this.LIZLLL).remove(abstractC1275190jBC);
        if (this.LJIJ) {
            if (LJFF() == 0 && C1285850jSO.LIZLLL.size() == 0) {
                C1285850jSO.LIZ();
                return;
            }
            return;
        }
        if (!((CopyOnWriteArrayList) this.LIZLLL).isEmpty()) {
            return;
        }
        synchronized (this) {
            if (!ApmContext.isMainProcess()) {
                return;
            }
            if (this.LJJIFFI) {
                if (this.LIZ) {
                    this.LIZ = false;
                }
                return;
            }
            throw new RuntimeException("MainThreadMonitor is never init!");
        }
    }

    @Override // X.InterfaceC1287270jUg
    public final void onActivityCreated(Activity activity) {
        try {
            Window window = activity.getWindow();
            try {
                window.setCallback(new C1287710jVO(this, window.getCallback(), window));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "addInputEventInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!this.LJIJJ) {
                LIZJ(activity.getWindow(), activity.getClass().getName());
            }
            C1285850jSO.LIZJ();
            if (this.LJIJI) {
                ((CopyOnWriteArrayList) this.LIZLLL).size();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.blo.tra2.MainThreadMonitor", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJ(android.view.FrameMetrics r17) {
        /*
            r16 = this;
            r2 = 0
            r7 = r17
            if (r7 != 0) goto L7
            return r2
        L7:
            r13 = r16
            boolean r0 = r13.LJIL
            r4 = 1000000(0xf4240, double:4.940656E-318)
            r6 = 5
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            r12 = 0
            if (r0 != 0) goto L35
            long r2 = r7.getMetric(r12)
            long r0 = r7.getMetric(r11)
            long r2 = r2 + r0
            long r0 = r7.getMetric(r10)
            long r2 = r2 + r0
            long r0 = r7.getMetric(r9)
            long r2 = r2 + r0
            long r0 = r7.getMetric(r8)
            long r2 = r2 + r0
            long r0 = r7.getMetric(r6)
            long r2 = r2 + r0
            long r2 = r2 / r4
            return r2
        L35:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 < r0) goto L72
            r0 = 10
            long r14 = r7.getMetric(r0)
            r0 = 11
            long r2 = r7.getMetric(r0)
            long r4 = r7.getMetric(r12)
            long r0 = r7.getMetric(r11)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r10)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r9)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r8)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r6)
            long r4 = r4 + r0
            long r4 = r4 + r14
            int r0 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r0 >= 0) goto L95
            long r2 = r13.LJIJJLI
            int r0 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r0 >= 0) goto L95
            long r2 = r2 - r14
        L70:
            r13.LJIJJLI = r4
        L72:
            long r4 = r7.getMetric(r12)
            long r0 = r7.getMetric(r11)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r10)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r9)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r8)
            long r4 = r4 + r0
            long r0 = r7.getMetric(r6)
            long r4 = r4 + r0
            long r4 = r4 - r2
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r0
            return r4
        L95:
            r2 = 0
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm.block.trace.MainThreadMonitor.LJ(android.view.FrameMetrics):long");
    }

    @Override // X.InterfaceC1287270jUg
    public final void onActivityDestroyed(Activity activity) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListenerRemove = this.LJIILLIIL.remove(activity.getWindow());
                if (onFrameMetricsAvailableListenerRemove != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListenerRemove);
                }
                if (this.LJIJI) {
                    int size = ((CopyOnWriteArrayList) this.LIZLLL).size();
                    int size2 = LooperPrinterUtils.getPrinters().size();
                    if (size2 > 0) {
                        StackTraceElement[] stackTraceElementArr = new StackTraceElement[((CopyOnWriteArrayList) this.LIZLLL).size() + LooperPrinterUtils.getPrinters().size() + 1];
                        for (int i = 0; i < size; i++) {
                            stackTraceElementArr[i] = new StackTraceElement(((AbstractC1275190jBC) ((CopyOnWriteArrayList) this.LIZLLL).get(i)).getClass().getName(), "addObserver", activity.getLocalClassName(), 0);
                        }
                        List<Printer> printers = LooperPrinterUtils.getPrinters();
                        int i2 = 0;
                        do {
                            stackTraceElementArr[i2 + size] = new StackTraceElement(printers.get(i2).getClass().getName(), "addPrinter", activity.getLocalClassName(), 0);
                            i2++;
                        } while (i2 < size2);
                        EnsureManager.ensureNotReachHere(new LooperThrowable("Looper Opt", stackTraceElementArr), "Looper Opt");
                        C1285850jSO.LJII();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "onActivityDestroyed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Method LJIIIIZZ(Class cls, Class... clsArr) throws SecurityException {
        try {
            Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, "output", clsArr);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "reflectHideMethod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Object LJIIIZ(Object obj, String str) throws SecurityException {
        try {
            Field field = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(obj.getClass(), str);
            field.setAccessible(true);
            return field.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "ref1hiob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object LJIIJ(Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "ref1ob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZJ(Window window, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 24 && this.LJIILL.isReady()) {
                WindowOnFrameMetricsAvailableListenerC1285890jSS windowOnFrameMetricsAvailableListenerC1285890jSS = new WindowOnFrameMetricsAvailableListenerC1285890jSS(this, str);
                this.LJIILLIIL.put(window, windowOnFrameMetricsAvailableListenerC1285890jSS);
                window.addOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC1285890jSS, this.LJIILL.mRealHandler);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "addFrameMetricsListener", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
