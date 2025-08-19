package com.ss.android.ugc.aweme.search.performance.doframe;

import X.C1182120gl5;
import X.C1189380gwn;
import X.InterfaceC1185530gqa;
import X.InterfaceC1185540gqb;
import X.InterfaceC1189390gwo;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.performance.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.search.performance.doframe.impl.ECDefaultDoFrameMessageSendProxy;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DoFrameBalancer implements InterfaceC1185540gqb, InterfaceC1189390gwo {
    public static final DoFrameBalancer LIZ = new DoFrameBalancer();
    public static final Map<String, C1182120gl5> LIZIZ = new LinkedHashMap();
    public static final TransmitHandler LIZJ;
    public static long LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static C1182120gl5 LJI;

    @Override // X.InterfaceC1189390gwo
    public final void LIZIZ() {
        if (((ECDefaultDoFrameMessageSendProxy) LJ.getValue()).LIZ != null && DoFrameController.getCurrentSendMode() == 0) {
            DoFrameController.setSendMode(7);
        }
    }

    @Override // X.InterfaceC1189390gwo
    public final void LIZJ() {
        C1182120gl5 c1182120gl5;
        if (LIZLLL != -1 && (c1182120gl5 = LJI) != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
            if (jUptimeMillis >= c1182120gl5.LIZ && jUptimeMillis <= c1182120gl5.LIZIZ) {
                LIZLLL = -1L;
                ECDefaultDoFrameMessageSendProxy eCDefaultDoFrameMessageSendProxy = (ECDefaultDoFrameMessageSendProxy) LJ.getValue();
                eCDefaultDoFrameMessageSendProxy.getClass();
                if (DoFrameController.getCurrentSendMode() == 7) {
                    ((InterfaceC1185530gqa) eCDefaultDoFrameMessageSendProxy.LIZIZ.getValue()).LIZ();
                }
            }
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DoFrameBalancer_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = -1L;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(785));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(786));
    }

    @Override // X.InterfaceC1185540gqb
    public final void LIZ(long j) {
        LIZLLL = j;
    }

    public static void LJ(final String scene) {
        C1182120gl5 c1182120gl5;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, C1182120gl5> map = LIZIZ;
        if (map.isEmpty()) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            AsyncStackHandler.postAtFrontOfQueue(LIZJ, new Runnable() { // from class: X.0glD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DoFrameBalancer doFrameBalancer = DoFrameBalancer.LIZ;
                    DoFrameBalancer.LJ(scene);
                }
            });
            return;
        }
        map.remove(scene);
        if (!map.isEmpty()) {
            Iterator<Map.Entry<String, C1182120gl5>> it = map.entrySet().iterator();
            c1182120gl5 = null;
            while (it.hasNext()) {
                C1182120gl5 value = it.next().getValue();
                if (c1182120gl5 == null || value.LIZ < c1182120gl5.LIZ) {
                    c1182120gl5 = value;
                }
            }
        } else {
            c1182120gl5 = null;
        }
        LJI = c1182120gl5;
        if (LIZIZ.isEmpty()) {
            ((ECDefaultDoFrameMessageSendProxy) LJ.getValue()).LIZ = null;
            DoFrameController.setDoFrameMessageSendProxy(null);
            if (DoFrameController.getCurrentSendMode() == 7) {
                DoFrameController.setSendMode(0);
            }
            C1189380gwn c1189380gwn = (C1189380gwn) LJFF.getValue();
            c1189380gwn.a = null;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                MainThreadMonitor.LJJII.LJIIJJI(c1189380gwn);
            }
        }
    }

    public final void LIZLLL(final String scene, final C1182120gl5 threshold) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(threshold, "threshold");
        long j = threshold.LIZ;
        if (j >= 0) {
            long j2 = threshold.LIZIZ;
            if (j2 >= 0 && j <= j2 && j >= 16) {
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    AsyncStackHandler.postAtFrontOfQueue(LIZJ, new Runnable() { // from class: X.0glB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DoFrameBalancer.LIZ.LIZLLL(scene, threshold);
                        }
                    });
                    return;
                }
                C1182120gl5 c1182120gl5 = LJI;
                if (c1182120gl5 == null || threshold.LIZ < c1182120gl5.LIZ) {
                    LJI = threshold;
                }
                Map<String, C1182120gl5> map = LIZIZ;
                map.put(scene, threshold);
                if (map.size() == 1) {
                    ECDefaultDoFrameMessageSendProxy eCDefaultDoFrameMessageSendProxy = (ECDefaultDoFrameMessageSendProxy) LJ.getValue();
                    eCDefaultDoFrameMessageSendProxy.getClass();
                    Intrinsics.checkNotNullParameter(this, "callback");
                    eCDefaultDoFrameMessageSendProxy.LIZ = this;
                    if (DoFrameController.getCurrentSendMode() == 0) {
                        DoFrameController.setSendMode(7);
                    }
                    DoFrameController.setDoFrameMessageSendProxy(eCDefaultDoFrameMessageSendProxy);
                    C1189380gwn c1189380gwn = (C1189380gwn) LJFF.getValue();
                    c1189380gwn.getClass();
                    c1189380gwn.a = this;
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        MainThreadMonitor.LJJII.LIZLLL(c1189380gwn);
                    }
                }
            }
        }
    }
}
