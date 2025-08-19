package com.ss.android.ugc.aweme.shortvideo.performance.mgr;

import O.O;
import X.C1349390l6s;
import X.C1DSV;
import X.InterfaceC2311201FRz;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorConfig;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorSwitch;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.fps.AVFpsMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter;
import com.ss.android.ugc.aweme.sticker.slideslip.config.HighSpeedFPSMonitorIncreaseScene;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVPerformanceMonitor implements Handler.Callback {
    public static PthreadHandlerThreadV2 c;
    public static TransmitHandler d;
    public static final AVPerformanceMonitor a = new AVPerformanceMonitor();
    public static final Set<String> b = new LinkedHashSet();
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(464));
    public static final AVPerfInfo f = new AVPerfInfo();
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(450));
    public static final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(451));
    public static final HashMap<String, AVPerfInfo> i = new HashMap<>();
    public static final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(536));
    public static final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(463));
    public static final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(534));

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy f12494m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(535));

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public static HashMap LJI() {
        return (HashMap) k.getValue();
    }

    public static HashMap LJII() {
        return (HashMap) l.getValue();
    }

    public static Handler LJIIIIZZ() {
        return (Handler) e.getValue();
    }

    public static boolean LJIIJ() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2;
        if (d == null || (pthreadHandlerThreadV2 = c) == null || !ThreadMethodProxy.isAlive(pthreadHandlerThreadV2)) {
            return false;
        }
        return true;
    }

    public static void LJIL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (FixCameraPerformanceStatistic.LIZ() && AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            Runnable runnable = (Runnable) ((HashMap) f12494m.getValue()).remove(AVPerfMonitorUtils.LIZ(scene, "page-sampling"));
            if (runnable != null) {
                QmiHandler.removeCallbacks2(LJIIIIZZ(), runnable);
            }
        }
    }

    public static void LJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i2 = msg.what;
        C1349390l6s c1349390l6s = null;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    Object obj = msg.obj;
                    if (obj instanceof C1349390l6s) {
                        c1349390l6s = (C1349390l6s) obj;
                    }
                    LJIIIZ(c1349390l6s, AFLambdaS464S0000000_50.get$arr$(9));
                    return;
                }
                return;
            }
            Object obj2 = msg.obj;
            if (obj2 instanceof C1349390l6s) {
                c1349390l6s = (C1349390l6s) obj2;
            }
            LJIIIZ(c1349390l6s, AFLambdaS464S0000000_50.get$arr$(8));
            return;
        }
        Object obj3 = msg.obj;
        if (obj3 instanceof C1349390l6s) {
            c1349390l6s = (C1349390l6s) obj3;
        }
        LJIIIZ(c1349390l6s, AFLambdaS464S0000000_50.get$arr$(7));
    }

    public final void LJFF(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!AVPerfMonitorUtils.LIZJ()) {
            return;
        }
        Set<String> set = b;
        if (set.isEmpty()) {
            set.add(host);
            if (!LJIIJ()) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AVMonitorPerf", 0);
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
                QmiHandler.setName2(transmitHandler, "AVPerformanceMonitor_startEngine_workHandler");
                d = transmitHandler;
                c = pthreadHandlerThreadV2;
                g.getValue().getClass();
                AVPerfBaseMonitor.LIZ();
                return;
            }
            return;
        }
        set.add(host);
    }

    public static void LJIIJJI(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!AVPerfMonitorUtils.LIZJ()) {
            return;
        }
        Set<String> set = b;
        set.remove(host);
        if (set.isEmpty() && LJIIJ()) {
            TransmitHandler transmitHandler = d;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pe.mgr.avp2", "stoeng", "java/lang/Exception", ProfileManager.VERSION);
                C1DSV.LIZIZ(O.C("[AVPerformanceMonitor:stopTimingPerf] ", e2.getMessage()));
            }
            c = null;
            i.clear();
            g.getValue();
            AVPerfBaseMonitor.LIZIZ();
            try {
                QmiHandler.removeCallbacksAndMessages2(LJIIIIZZ(), null);
                ((HashMap) j.getValue()).clear();
                Iterator it = LJII().entrySet().iterator();
                while (it.hasNext()) {
                    ((Runnable) ((Map.Entry) it.next()).getValue()).run();
                }
                LJI().clear();
                LJII().clear();
                ((HashMap) f12494m.getValue()).clear();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pe.mgr.avp2", "stoeng", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIIIZ(C1349390l6s c1349390l6s, Function2 function2) {
        if (c1349390l6s == null) {
            return;
        }
        AVPerfInfo aVPerfInfo = new AVPerfInfo();
        aVPerfInfo.LIZIZ((AVPerfBaseMonitor) g.getValue());
        aVPerfInfo.LIZ = c1349390l6s;
        AVPerfInfo aVPerfInfo2 = f;
        aVPerfInfo2.getClass();
        aVPerfInfo2.LJI = aVPerfInfo.LJI;
        aVPerfInfo2.LIZIZ = aVPerfInfo.LIZIZ;
        aVPerfInfo2.LIZJ = aVPerfInfo.LIZJ;
        aVPerfInfo2.LIZLLL = aVPerfInfo.LIZLLL;
        aVPerfInfo2.LJ = aVPerfInfo.LJ;
        aVPerfInfo2.LJFF = aVPerfInfo.LJFF;
        function2.invoke(c1349390l6s, aVPerfInfo);
    }

    public static void LJIILLIIL(final String scene, final Function1 paramsBuilder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        final String str = "page-sampling";
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (FixCameraPerformanceStatistic.LIZ() && AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            String strLIZ = AVPerfMonitorUtils.LIZ(scene, "page-sampling");
            Lazy lazy = f12494m;
            if (((HashMap) lazy.getValue()).get(strLIZ) == null) {
                Runnable runnable = new Runnable() { // from class: X.1FRu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                        QmiHandler.removeCallbacks2(AVPerformanceMonitor.LJIIIIZZ(), this);
                        AVPerformanceMonitor.LJIIIIZZ().postDelayed(this, 30000L);
                        String str2 = scene;
                        String str3 = str;
                        Function1<EventMapBuilder, EventMapBuilder> function1 = paramsBuilder;
                        if (((AVPerfMonitorSwitch) AVPerfMonitorUtils.LIZIZ.getValue()).getEnableFpsPerf()) {
                            AVPerformanceMonitor.LIZJ(str2, str3, function1);
                        }
                        if (AVPerformanceMonitor.LJIIJ()) {
                            AVPerformanceMonitor.LIZLLL(str2, str3, function1);
                        }
                    }
                };
                ((HashMap) lazy.getValue()).put(strLIZ, runnable);
                runnable.run();
            }
        }
    }

    public static void LIZJ(final String scene, final String str, final Function1 paramsBuilder) {
        long defaultFpsDuration = ((AVPerfMonitorConfig) AVPerfMonitorUtils.LIZ.getValue()).getDefaultFpsDuration();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            LJIILIIL(scene, str, "fps-auto-stop", null, 8);
            LJIIIIZZ().postDelayed(new Runnable() { // from class: X.0QZ1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                    AVPerformanceMonitor.LJIIZILJ(scene, str, "fps-auto-stop", paramsBuilder);
                }
            }, defaultFpsDuration);
        }
    }

    public static void LJIIL(String scene, String str, Function1 paramsBuilder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (!AVPerfMonitorUtils.LIZJ() || !LJIIJ() || scene.length() == 0 || !AVPerfMonitorUtils.LIZLLL(scene)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = new C1349390l6s(scene, str, paramsBuilder, 2);
        TransmitHandler transmitHandler = d;
        if (transmitHandler != null) {
            transmitHandler.sendMessage(messageObtain);
        }
    }

    public static void LIZ(final String scene, final String str, final Function1 paramsBuilder) {
        final String str2 = "fps-auto-stop-extendable";
        long defaultFpsDuration = ((AVPerfMonitorConfig) AVPerfMonitorUtils.LIZ.getValue()).getDefaultFpsDuration();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            final String strLIZ = AVPerfMonitorUtils.LIZ(scene, "fps-auto-stop-extendable");
            if (LJII().get(strLIZ) == null) {
                LJIILIIL(scene, str, "fps-auto-stop-extendable", null, 8);
                Runnable runnable = new Runnable() { // from class: X.0zN2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                        AVPerformanceMonitor.LJIIZILJ(scene, str, str2, paramsBuilder);
                        AVPerformanceMonitor.LJII().remove(strLIZ);
                    }
                };
                LJII().put(strLIZ, runnable);
                LJIIIIZZ().postDelayed(runnable, defaultFpsDuration);
            }
        }
    }

    public static void LIZIZ(final String scene, final String str, final Function1 paramsBuilder) {
        long defaultPerfDuration = ((AVPerfMonitorConfig) AVPerfMonitorUtils.LIZ.getValue()).getDefaultPerfDuration();
        Intrinsics.checkNotNullParameter(scene, "scene");
        final String str2 = "perf-auto-stop-extendable";
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && LJIIJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            String strLIZ = AVPerfMonitorUtils.LIZ(scene, "perf-auto-stop-extendable");
            Lazy lazy = j;
            if (((HashMap) lazy.getValue()).get(strLIZ) == null) {
                LJIILL(scene, str, "perf-auto-stop-extendable", 8);
                Runnable runnable = new Runnable() { // from class: X.0QN5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                        AVPerformanceMonitor.LJIJJ(scene, str, str2, paramsBuilder);
                    }
                };
                ((HashMap) lazy.getValue()).put(strLIZ, runnable);
                LJIIIIZZ().postDelayed(runnable, defaultPerfDuration);
            }
        }
    }

    public static void LIZLLL(final String scene, final String str, final Function1 paramsBuilder) {
        long defaultPerfDuration = ((AVPerfMonitorConfig) AVPerfMonitorUtils.LIZ.getValue()).getDefaultPerfDuration();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && LJIIJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            LJIILL(scene, str, "perf-auto-stop", 8);
            LJIIIIZZ().postDelayed(new Runnable() { // from class: X.0QN6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                    AVPerformanceMonitor.LJIJJ(scene, str, "perf-auto-stop", paramsBuilder);
                }
            }, defaultPerfDuration);
        }
    }

    public static void LJIJJ(String scene, String str, String uniqueTag, Function1 paramsBuilder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (!AVPerfMonitorUtils.LIZJ() || !LJIIJ() || scene.length() == 0 || !AVPerfMonitorUtils.LIZLLL(scene)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = new C1349390l6s(scene, uniqueTag, str, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) paramsBuilder);
        TransmitHandler transmitHandler = d;
        if (transmitHandler != null) {
            transmitHandler.sendMessage(messageObtain);
        }
    }

    public static void LJIILJJIL(String scene, String str, Function1 paramsBuilder, int i2) {
        String uniqueTag = null;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            uniqueTag = "monitor-fps";
        }
        if ((i2 & 8) != 0) {
            paramsBuilder = AFLambdaS386S0000000_28.get$arr$(142);
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        ArrayList arrayList = (ArrayList) HighSpeedFPSMonitorIncreaseScene.LIZIZ.getValue();
        if ((arrayList != null && !arrayList.contains(scene)) || scene.length() == 0 || !((AVPerfMonitorSwitch) AVPerfMonitorUtils.LIZIZ.getValue()).getEnableFpsPerf() || !AVPerfMonitorUtils.LIZLLL(scene)) {
            return;
        }
        String strLIZ = AVPerfMonitorUtils.LIZ(scene, uniqueTag);
        if (LJI().containsKey(strLIZ)) {
            return;
        }
        AVFpsMonitor aVFpsMonitor = new AVFpsMonitor(new C1349390l6s(scene, uniqueTag, str, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) paramsBuilder));
        LJI().put(strLIZ, aVFpsMonitor);
        aVFpsMonitor.LIZ();
    }

    public static void LJIILL(String scene, String str, String uniqueTag, int i2) {
        AFLambdaS386S0000000_28 paramsBuilder = null;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            uniqueTag = "monitor-perf";
        }
        if ((i2 & 8) != 0) {
            paramsBuilder = AFLambdaS386S0000000_28.get$arr$(143);
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && LJIIJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = new C1349390l6s(scene, uniqueTag, str, paramsBuilder);
            TransmitHandler transmitHandler = d;
            if (transmitHandler != null) {
                transmitHandler.sendMessage(messageObtain);
            }
        }
    }

    public static void LJIIZILJ(String scene, String str, String uniqueTag, Function1 paramsBuilder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (!AVPerfMonitorUtils.LIZJ() || scene.length() == 0 || !((AVPerfMonitorSwitch) AVPerfMonitorUtils.LIZIZ.getValue()).getEnableFpsPerf() || !AVPerfMonitorUtils.LIZLLL(scene)) {
            return;
        }
        String strLIZ = AVPerfMonitorUtils.LIZ(scene, uniqueTag);
        final C1349390l6s c1349390l6s = new C1349390l6s(scene, uniqueTag, str, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) paramsBuilder);
        LJII().remove(strLIZ);
        AVFpsMonitor aVFpsMonitor = (AVFpsMonitor) LJI().remove(strLIZ);
        if (aVFpsMonitor == null) {
            return;
        }
        aVFpsMonitor.LIZIZ(new InterfaceC2311201FRz() { // from class: X.1FRv
            @Override // X.InterfaceC2311201FRz
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2311201FRz
            public final void LIZ(C1349390l6s scene2, C2311171FRw fpsInfo) {
                Intrinsics.checkNotNullParameter(scene2, "scene");
                Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
                AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                Object value = AVPerformanceMonitor.h.getValue();
                C1349390l6s c1349390l6s2 = c1349390l6s;
                value.getClass();
                AVPerfReporter.LIZIZ(scene2, c1349390l6s2, fpsInfo);
            }
        });
    }

    public static void LJIJI(String scene, String str, Function1 paramsBuilder, int i2) {
        String uniqueTag = null;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            uniqueTag = "monitor-fps";
        }
        if ((i2 & 8) != 0) {
            paramsBuilder = AFLambdaS386S0000000_28.get$arr$(144);
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        ArrayList arrayList = (ArrayList) HighSpeedFPSMonitorIncreaseScene.LIZIZ.getValue();
        if ((arrayList != null && !arrayList.contains(scene)) || scene.length() == 0 || !((AVPerfMonitorSwitch) AVPerfMonitorUtils.LIZIZ.getValue()).getEnableFpsPerf() || !AVPerfMonitorUtils.LIZLLL(scene)) {
            return;
        }
        String strLIZ = AVPerfMonitorUtils.LIZ(scene, uniqueTag);
        final C1349390l6s c1349390l6s = new C1349390l6s(scene, uniqueTag, str, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) paramsBuilder);
        AVFpsMonitor aVFpsMonitor = (AVFpsMonitor) LJI().remove(strLIZ);
        if (aVFpsMonitor == null) {
            return;
        }
        aVFpsMonitor.LIZIZ(new InterfaceC2311201FRz() { // from class: X.1FRx
            @Override // X.InterfaceC2311201FRz
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2311201FRz
            public final void LIZ(C1349390l6s scene2, C2311171FRw fpsInfo) {
                Intrinsics.checkNotNullParameter(scene2, "scene");
                Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
                AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                Object value = AVPerformanceMonitor.h.getValue();
                C1349390l6s c1349390l6s2 = c1349390l6s;
                value.getClass();
                AVPerfReporter.LIZIZ(scene2, c1349390l6s2, fpsInfo);
            }
        });
    }

    public static void LJIILIIL(String scene, String str, String uniqueTag, Function1 paramsBuilder, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            uniqueTag = "monitor-fps";
        }
        if ((i2 & 8) != 0) {
            paramsBuilder = AFLambdaS386S0000000_28.get$arr$(141);
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && ((AVPerfMonitorSwitch) AVPerfMonitorUtils.LIZIZ.getValue()).getEnableFpsPerf() && AVPerfMonitorUtils.LIZLLL(scene)) {
            String strLIZ = AVPerfMonitorUtils.LIZ(scene, uniqueTag);
            if (!LJI().containsKey(strLIZ)) {
                AVFpsMonitor aVFpsMonitor = new AVFpsMonitor(new C1349390l6s(scene, uniqueTag, str, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) paramsBuilder));
                LJI().put(strLIZ, aVFpsMonitor);
                aVFpsMonitor.LIZ();
            }
        }
    }
}
