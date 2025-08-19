package com.ss.android.ugc.aweme.shortvideo.performance.ipm;

import X.C705520Rf9;
import X.InterfaceC705860Rfh;
import X.InterfaceC705870Rfi;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor.MultiBuilder;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS8S2300000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IPM implements InterfaceC705860Rfh {
    public static final IPM LIZ = new IPM();
    public static final TransmitHandler LIZIZ;
    public static final RealMonitor LIZJ;
    public static final ActivityStack.OnAppBackGroundListener LIZLLL;

    static {
        Looper looper = C705520Rf9.LIZ.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "IPM_<clinit>_monitorHandler");
        LIZIZ = transmitHandler;
        LIZJ = new RealMonitor();
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0Rfe
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                IPM.LIZIZ.post(new Runnable() { // from class: X.1IKt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RealMonitor realMonitor = IPM.LIZJ;
                        long j = jCurrentTimeMillis;
                        realMonitor.getClass();
                        C1DSY.LIZ("onAppBackground");
                        ArrayList arrayList = null;
                        for (Map.Entry entry : ((LinkedHashMap) realMonitor.LIZ).entrySet()) {
                            C2385801IKx c2385801IKx = (C2385801IKx) ((LinkedHashMap) realMonitor.LIZJ).get(entry.getKey());
                            if (c2385801IKx != null && c2385801IKx.LJII && c2385801IKx.LJ) {
                                ((C2385751IKs) entry.getValue()).LIZLLL.add(new C705910Rfm("ipm_error_msg", "cancel_reason_cancel_app_background"));
                                ((RealMonitor.SuccessProbeMob) realMonitor.LIZLLL.getValue()).LIZIZ((String) entry.getKey(), (C2385751IKs) entry.getValue(), j, "cancel_app_background");
                                RealMonitor.LJ(realMonitor, (C2385751IKs) entry.getValue(), c2385801IKx, "cancel", null, 8);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(entry.getKey());
                            }
                        }
                        if (arrayList != null) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                realMonitor.LIZ.remove(it.next());
                            }
                        }
                    }
                });
            }
        };
        LIZLLL = onAppBackGroundListener;
        if (((Boolean) EnablePIEMAppBackgroundCancel.LIZ.getValue()).booleanValue()) {
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        }
    }

    public static void LJ(final Function1 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZIZ.post(new Runnable() { // from class: X.0Rfc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RealMonitor realMonitor = IPM.LIZJ;
                long j = jCurrentTimeMillis;
                Function1<InterfaceC705880Rfj, Unit> builder2 = builder;
                realMonitor.getClass();
                Intrinsics.checkNotNullParameter(builder2, "builder");
                builder2.invoke(realMonitor.new MultiBuilder(j));
            }
        });
    }

    public static void LIZIZ(final String interactionName, final String cancelReason) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        if (LIZJ.LIZJ(interactionName)) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LIZIZ.post(new Runnable() { // from class: X.0Rff
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function1<InterfaceC705870Rfi, Unit> a = null;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<InterfaceC705870Rfi, Unit> function1 = this.a;
                    if (function1 != null) {
                        IPM.LIZJ.LIZLLL(jCurrentTimeMillis, interactionName, function1);
                    }
                    IPM.LIZJ.LIZ(jCurrentTimeMillis, interactionName, cancelReason);
                }
            });
        }
    }

    @Override // X.InterfaceC705860Rfh
    public final void LIZ(long j, final String interactionName, final Function1 builder) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!LIZJ.LIZJ(interactionName)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZIZ.postDelayed(new Runnable() { // from class: X.0Rfg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPM.LIZJ.LIZLLL(jCurrentTimeMillis, interactionName, builder);
            }
        }, j);
    }

    public final void LIZLLL(String interactionName, String stepPointName, Long l, Function1<? super InterfaceC705870Rfi, Unit> function1) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        LIZ(0L, interactionName, new ALambdaS98S1200000_16((Function1) function1, (Function1<? super InterfaceC705870Rfi, Unit>) stepPointName, (String) l, (Long) 8));
    }

    public final void LJI(String interactionName, String stepPointName, Long l, Function1<? super InterfaceC705870Rfi, Unit> function1) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        LIZ(0L, interactionName, new ALambdaS98S1200000_16((Function1) function1, (Function1<? super InterfaceC705870Rfi, Unit>) stepPointName, (String) l, (Long) 9));
    }

    public final void LIZJ(final long j, final Function1 function1, final String interactionName, final String errorMsg, final String str) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (!LIZJ.LIZJ(interactionName)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZIZ.post(new Runnable() { // from class: X.0Rfd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<InterfaceC705870Rfi, Unit> function12 = function1;
                if (function12 != null) {
                    IPM.LIZJ.LIZLLL(jCurrentTimeMillis, interactionName, function12);
                }
                RealMonitor realMonitor = IPM.LIZJ;
                String str2 = interactionName;
                realMonitor.LIZIZ(j, jCurrentTimeMillis, str2, errorMsg, str);
            }
        });
    }

    public final void LJFF(String interactionName, String stepPointName, Object obj, String str, Long l, Function1<? super InterfaceC705870Rfi, Unit> function1) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        LIZ(0L, interactionName, new ALambdaS8S2300000_16(obj, (Object) str, (String) function1, (Function1<? super InterfaceC705870Rfi, Unit>) stepPointName, (String) l, (Long) 2));
    }
}
