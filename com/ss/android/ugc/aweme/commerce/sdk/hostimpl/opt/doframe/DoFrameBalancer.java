package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe;

import X.C19522311Ji;
import X.C19526411Kx;
import X.InterfaceC19526311Kw;
import X.InterfaceC19526511Ky;
import X.InterfaceC19526611Kz;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.impl.ECMallDoFrameMessageSendProxy;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DoFrameBalancer implements InterfaceC19526611Kz, InterfaceC19526511Ky {
    public static final DoFrameBalancer LIZ = new DoFrameBalancer();
    public static final Map<String, C19522311Ji> LIZIZ = new LinkedHashMap();
    public static final TransmitHandler LIZJ;
    public static long LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static C19522311Ji LJI;

    @Override // X.InterfaceC19526511Ky
    public final void LIZIZ() {
        if (((ECMallDoFrameMessageSendProxy) LJ.getValue()).LIZ != null && DoFrameController.getCurrentSendMode() == 0) {
            DoFrameController.setSendMode(7);
        }
    }

    @Override // X.InterfaceC19526511Ky
    public final void LIZJ() {
        C19522311Ji c19522311Ji;
        if (LIZLLL != -1 && (c19522311Ji = LJI) != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
            if (jUptimeMillis >= c19522311Ji.LIZ && jUptimeMillis <= c19522311Ji.LIZIZ) {
                LIZLLL = -1L;
                ECMallDoFrameMessageSendProxy eCMallDoFrameMessageSendProxy = (ECMallDoFrameMessageSendProxy) LJ.getValue();
                eCMallDoFrameMessageSendProxy.getClass();
                if (DoFrameController.getCurrentSendMode() == 7) {
                    ((InterfaceC19526311Kw) eCMallDoFrameMessageSendProxy.LIZIZ.getValue()).LIZ();
                }
            }
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DoFrameBalancer_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = -1L;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(397));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(398));
    }

    @Override // X.InterfaceC19526611Kz
    public final void LIZ(long j) {
        LIZLLL = j;
    }

    public static void LJ(final String scene) {
        C19522311Ji c19522311Ji;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, C19522311Ji> map = LIZIZ;
        if (map.isEmpty()) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            AsyncStackHandler.postAtFrontOfQueue(LIZJ, new Runnable() { // from class: X.11JA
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
            Iterator<Map.Entry<String, C19522311Ji>> it = map.entrySet().iterator();
            c19522311Ji = null;
            while (it.hasNext()) {
                C19522311Ji value = it.next().getValue();
                if (c19522311Ji == null || value.LIZ < c19522311Ji.LIZ) {
                    c19522311Ji = value;
                }
            }
        } else {
            c19522311Ji = null;
        }
        LJI = c19522311Ji;
        if (LIZIZ.isEmpty()) {
            ((ECMallDoFrameMessageSendProxy) LJ.getValue()).LIZ = null;
            DoFrameController.setDoFrameMessageSendProxy(null);
            if (DoFrameController.getCurrentSendMode() == 7) {
                DoFrameController.setSendMode(0);
            }
            C19526411Kx c19526411Kx = (C19526411Kx) LJFF.getValue();
            c19526411Kx.a = null;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                MainThreadMonitor.LJJII.LJIIJJI(c19526411Kx);
            }
        }
    }

    public final void LIZLLL(final String scene, final C19522311Ji threshold) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(threshold, "threshold");
        long j = threshold.LIZ;
        if (j >= 0) {
            long j2 = threshold.LIZIZ;
            if (j2 >= 0 && j <= j2 && j >= 16) {
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    AsyncStackHandler.postAtFrontOfQueue(LIZJ, new Runnable() { // from class: X.11J9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DoFrameBalancer.LIZ.LIZLLL(scene, threshold);
                        }
                    });
                    return;
                }
                C19522311Ji c19522311Ji = LJI;
                if (c19522311Ji == null || threshold.LIZ < c19522311Ji.LIZ) {
                    LJI = threshold;
                }
                Map<String, C19522311Ji> map = LIZIZ;
                map.put(scene, threshold);
                if (map.size() == 1) {
                    ECMallDoFrameMessageSendProxy eCMallDoFrameMessageSendProxy = (ECMallDoFrameMessageSendProxy) LJ.getValue();
                    eCMallDoFrameMessageSendProxy.getClass();
                    Intrinsics.checkNotNullParameter(this, "callback");
                    eCMallDoFrameMessageSendProxy.LIZ = this;
                    if (DoFrameController.getCurrentSendMode() == 0) {
                        DoFrameController.setSendMode(7);
                    }
                    DoFrameController.setDoFrameMessageSendProxy(eCMallDoFrameMessageSendProxy);
                    C19526411Kx c19526411Kx = (C19526411Kx) LJFF.getValue();
                    c19526411Kx.getClass();
                    c19526411Kx.a = this;
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        MainThreadMonitor.LJJII.LIZLLL(c19526411Kx);
                    }
                }
            }
        }
    }
}
