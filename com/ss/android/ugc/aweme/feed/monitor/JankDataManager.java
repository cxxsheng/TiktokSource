package com.ss.android.ugc.aweme.feed.monitor;

import X.C1287940jVl;
import X.C1287950jVm;
import android.text.TextUtils;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class JankDataManager {
    public static final boolean LJFF = ABManager.getInstance().getBooleanValue(true, "fps_jank_open", 31744, false);
    public static final long LJI;
    public static Printer LJII;
    public static final int LJIIIIZZ;
    public static long LJIIIZ;
    public static final C1287940jVl LJIIJ;
    public static final Lazy<JankDataManager> LJIIJJI;
    public boolean LIZ;
    public boolean LIZIZ;
    public final ConcurrentLinkedQueue<Long> LIZJ = new ConcurrentLinkedQueue<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(873));
    public volatile Future<?> LJ;

    public static Printer LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            if (!(obj instanceof Printer)) {
                return null;
            }
            return (Printer) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mon.jan", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZ = false;
        Future<?> future = this.LJ;
        if (future != null) {
            future.cancel(false);
        }
        this.LJ = null;
        LJIIIZ = 0L;
        if (LIZ() == LJIIJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(LJII);
        }
        C1287950jVm.LJI.LIZ.quitSafely();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0jVl] */
    static {
        int i;
        int intValue = ABManager.getInstance().getIntValue(true, "fps_jank_interval", 31744, 0);
        if (intValue > 0) {
            i = intValue * 20;
        } else {
            i = 100;
        }
        LJI = i;
        LJIIIIZZ = 1000000;
        LJIIJ = new Printer() { // from class: X.0jVl
            public long LIZ;

            @Override // android.util.Printer
            public final void println(String str) {
                if (!TextUtils.isEmpty(str)) {
                    boolean z = JankDataManager.LJFF;
                    if (C819780Vz3.LIZ().LIZ) {
                        Intrinsics.checkNotNull(str);
                        if (StringsKt__StringsJVMKt.startsWith$default(str, ">>>>> Dispatching", false, 2, null)) {
                            this.LIZ = System.nanoTime();
                            C1287950jVm c1287950jVm = C1287950jVm.LJI;
                            long j = JankDataManager.LJIIIZ;
                            if (!c1287950jVm.LJ) {
                                c1287950jVm.LJ = true;
                                ThreadMethodProxy.start(c1287950jVm.LIZ);
                                TransmitHandler transmitHandler = new TransmitHandler(c1287950jVm.LIZ.getLooper());
                                QmiHandler.setName2(transmitHandler, "LogMonitor_start_mIoHandler");
                                c1287950jVm.LIZIZ = transmitHandler;
                            }
                            C0W7C c0w7c = c1287950jVm.LJFF;
                            c0w7c.a = j;
                            c1287950jVm.LIZIZ.postDelayed(c0w7c, c1287950jVm.LIZLLL);
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "<<<<< Finished", false, 2, null)) {
                            long jNanoTime = (System.nanoTime() - this.LIZ) / JankDataManager.LJIIIIZZ;
                            if (jNanoTime > JankDataManager.LJI) {
                                JankDataManager.LJIIIZ++;
                                C819780Vz3.LIZ().LIZJ.add(Long.valueOf(jNanoTime));
                            } else {
                                C1287950jVm c1287950jVm2 = C1287950jVm.LJI;
                                ((ConcurrentHashMap) c1287950jVm2.LIZJ).remove(Long.valueOf(JankDataManager.LJIIIZ));
                                QmiHandler.removeCallbacks2(c1287950jVm2.LIZIZ, c1287950jVm2.LJFF);
                            }
                        }
                        Printer printer = JankDataManager.LJII;
                        if (printer != null && !Intrinsics.areEqual(printer, this)) {
                            Printer printer2 = JankDataManager.LJII;
                            Intrinsics.checkNotNull(printer2);
                            printer2.println(str);
                        }
                    }
                }
            }
        };
        LJIIJJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(872));
    }
}
