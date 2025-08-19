package com.ss.android.ugc.aweme.juggle.log;

import X.C278440Aox;
import X.C838530WoC;
import android.view.MotionEvent;
import android.view.View;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionAb;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OperateMonitor {
    public static final OperateMonitor LIZ = new OperateMonitor();
    public static final TransmitHandler LIZIZ;
    public static volatile boolean LIZJ;
    public static C278440Aox LIZLLL;
    public static C838530WoC LJ;
    public static final RenamedLruCache<Integer, C838530WoC> LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OperateMonitor_<clinit>_handler");
        LIZIZ = transmitHandler;
        LJFF = new RenamedLruCache<>(15);
    }

    @JvmStatic
    public static final void LIZJ(final MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!JuggleInterruptionAb.LIZ()) {
            return;
        }
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1) {
                LIZIZ.post(new Runnable() { // from class: X.0WoA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C278440Aox c278440Aox = OperateMonitor.LIZLLL;
                        if (c278440Aox == null) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C838530WoC c838530WoC = OperateMonitor.LJ;
                        if (c838530WoC != null && !OperateMonitor.LIZJ && jCurrentTimeMillis - c838530WoC.LIZIZ < ((JuggleInterruptionConfig) JuggleInterruptionAb.LIZIZ.getValue()).getTouchDeduplicateInterval()) {
                            OperateMonitor.LIZLLL = null;
                            return;
                        }
                        OperateMonitor operateMonitor = OperateMonitor.LIZ;
                        MotionEvent motionEvent = ev;
                        operateMonitor.getClass();
                        C838530WoC c838530WoC2 = new C838530WoC(3, jCurrentTimeMillis, null, null, null, c278440Aox, OperateMonitor.LIZIZ(1, jCurrentTimeMillis, motionEvent), 28);
                        OperateMonitor.LJ = c838530WoC2;
                        OperateMonitor.LJFF.put(-2, c838530WoC2);
                        OperateMonitor.LIZLLL = null;
                    }
                });
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZ.getClass();
            LIZLLL = LIZIZ(0, jCurrentTimeMillis, ev);
        }
    }

    @JvmStatic
    public static final void onClick(View view, String str) {
        if (view == null || str == null || !JuggleInterruptionAb.LIZ()) {
            return;
        }
        C838530WoC c838530WoC = new C838530WoC(1, System.currentTimeMillis(), str, view.getClass().getName(), Integer.valueOf(view.getId()), null, null, 96);
        LJFF.put(Integer.valueOf(view.getId()), c838530WoC);
        LJ = c838530WoC;
    }

    @JvmStatic
    public static final void onLongClick(View view, String str) {
        if (view == null || str == null || !JuggleInterruptionAb.LIZ()) {
            return;
        }
        C838530WoC c838530WoC = new C838530WoC(2, System.currentTimeMillis(), str, view.getClass().getName(), Integer.valueOf(view.getId()), null, null, 96);
        LJFF.put(Integer.valueOf(view.getId()), c838530WoC);
        LJ = c838530WoC;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r9, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.juggle.log.OperateMonitor$getLastOperateInfo$1
            if (r0 == 0) goto L68
            r4 = r11
            com.ss.android.ugc.aweme.juggle.log.OperateMonitor$getLastOperateInfo$1 r4 = (com.ss.android.ugc.aweme.juggle.log.OperateMonitor$getLastOperateInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L68
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r7 = 0
            r6 = 1
            if (r0 == 0) goto L2f
            if (r0 != r6) goto L6e
            kotlin.ResultKt.throwOnFailure(r1)
        L23:
            r0 = 0
            com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LIZJ = r0
            X.0WoC r0 = com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LJ
            if (r0 == 0) goto L2e
            java.util.Map r7 = X.C838520WoB.LIZ(r0)
        L2e:
            return r7
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0WoC r5 = com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LJ
            if (r5 != 0) goto L37
            return r7
        L37:
            long r0 = r5.LIZIZ
            long r9 = r9 - r0
            r1 = 0
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 <= 0) goto L55
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionAb.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionConfig r0 = (com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionConfig) r0
            long r1 = r0.getModalInterval()
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 >= 0) goto L55
            java.util.Map r7 = X.C838520WoB.LIZ(r5)
            return r7
        L55:
            X.0Aox r0 = com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LIZLLL
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LIZJ = r6
            r4.L$0 = r8
            r4.label = r6
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r3) goto L23
            return r3
        L68:
            com.ss.android.ugc.aweme.juggle.log.OperateMonitor$getLastOperateInfo$1 r4 = new com.ss.android.ugc.aweme.juggle.log.OperateMonitor$getLastOperateInfo$1
            r4.<init>(r8, r11)
            goto L12
        L6e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.juggle.log.OperateMonitor.LIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static C278440Aox LIZIZ(int i, long j, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            arrayList.add(new Pair(Float.valueOf(motionEvent.getX(i2)), Float.valueOf(motionEvent.getY(i2))));
        }
        return new C278440Aox(motionEvent.getPointerCount(), i, arrayList, j);
    }
}
