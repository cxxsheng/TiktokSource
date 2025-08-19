package com.ss.android.ugc.aweme.search.common.utils;

import X.C229700ns;
import X.RunnableC1184860gpV;
import X.RunnableC1184870gpW;
import X.RunnableC1184880gpX;
import Y.ASListenerS16S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchJatoTool {
    public static final TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static final RunnableC1184880gpX LIZJ;
    public static final RunnableC1184860gpV LIZLLL;
    public static final ASListenerS16S0100000_26 LJ;

    public static final class OptimizeBoostOnScrollListener {
        public boolean LIZ;
        public boolean LIZIZ;
        public final Function0<Unit> LIZJ = new ALambdaS857S0100000_26(this, 830);

        public final void LIZ() {
            TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
            ECSearchJatoTool.LIZ(new int[]{2, 32}, 500L, ECSearchJatoTrigger.ON_SCROLL);
            TransmitHandler transmitHandler2 = ECSearchJatoTool.LIZ;
            QmiHandler.removeCallbacks2(transmitHandler2, new RunnableC1184870gpW(this.LIZJ));
            transmitHandler2.postDelayed(new RunnableC1184870gpW(this.LIZJ), 500L);
        }

        public final void LIZIZ(int i) {
            if (i != 0) {
                this.LIZ = true;
                LIZ();
                if (!this.LIZIZ) {
                    TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
                    ECSearchJatoTool.LIZ(new int[]{8, 1}, Long.MAX_VALUE, ECSearchJatoTrigger.ON_SCROLL);
                    this.LIZIZ = true;
                    return;
                }
                return;
            }
            if (this.LIZIZ) {
                ECSearchJatoTool.LIZIZ(8, 1);
                this.LIZIZ = false;
            }
            QmiHandler.removeCallbacks2(ECSearchJatoTool.LIZ, new RunnableC1184870gpW(this.LIZJ));
            this.LIZ = false;
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchJatoTool_<clinit>_handler");
        LIZ = transmitHandler;
        LIZJ = RunnableC1184880gpX.a;
        LIZLLL = RunnableC1184860gpV.a;
        LJ = new ASListenerS16S0100000_26(10);
        new w() { // from class: X.0gpU
            public final ECSearchJatoTool.OptimizeBoostOnScrollListener LIZ = new ECSearchJatoTool.OptimizeBoostOnScrollListener();

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
            public final void LIZ(int i) {
                ECSearchJatoTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener = this.LIZ;
                if (optimizeBoostOnScrollListener != null) {
                    optimizeBoostOnScrollListener.LIZIZ(i);
                } else {
                    if (i != 1) {
                        return;
                    }
                    TransmitHandler transmitHandler2 = ECSearchJatoTool.LIZ;
                    ECSearchJatoTool.LIZ(new int[]{2, 8}, 500L, ECSearchJatoTrigger.ON_SCROLL);
                }
            }
        };
    }

    public static void LIZIZ(int... masks) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        if (!C229700ns.LIZ) {
            return;
        }
        for (int i : masks) {
            if (i != 1) {
                if (i != 8) {
                    if (i == 16) {
                        JatoXL.resetPriority();
                    }
                } else {
                    LIZIZ = false;
                    TransmitHandler transmitHandler = LIZ;
                    QmiHandler.removeCallbacks2(transmitHandler, LIZJ);
                    QmiHandler.removeCallbacks2(transmitHandler, LIZLLL);
                    JatoXL.stopBlockGc("ec_search");
                }
            } else {
                JatoXL.resetCoreBind();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int[] r6, long r7, com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger r9) {
        /*
            java.lang.String r0 = "masks"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "trigger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = X.C229700ns.LIZ
            if (r0 != 0) goto Lf
            return
        Lf:
            int r5 = r6.length
            r4 = 0
        L11:
            if (r4 >= r5) goto L79
            r2 = r6[r4]
            r1 = 2
            if (r2 == r1) goto L73
            java.util.List<com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger> r0 = X.C1170720gSh.LIZ
            java.util.List<com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger> r0 = X.C1170720gSh.LIZ
            boolean r0 = r0.contains(r9)
            if (r0 != 0) goto L23
            return
        L23:
            r3 = 1
            if (r2 == r3) goto L6f
            if (r2 == r1) goto L73
            r0 = 8
            if (r2 == r0) goto L42
            r0 = 16
            if (r2 == r0) goto L38
            r0 = 32
            if (r2 != r0) goto L76
            com.bytedance.common.jato.JatoXL.tryGpuBoost(r7)
            goto L76
        L38:
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            r0 = -20
            com.bytedance.common.jato.JatoXL.boostRenderThread(r1, r0)
            goto L76
        L42:
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 != 0) goto L5f
            java.lang.String r0 = "ec_search"
            com.bytedance.common.jato.JatoXL.startBlockGc(r0)
            com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZIZ = r3
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZ
            X.0gpV r2 = com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZLLL
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r3, r2)
            r0 = 30000(0x7530, double:1.4822E-319)
            r3.postDelayed(r2, r0)
            goto L76
        L5f:
            com.bytedance.common.jato.JatoXL.requestBlockGc(r7)
            com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZIZ = r3
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZ
            X.0gpX r0 = com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZJ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            r1.postDelayed(r0, r7)
            goto L76
        L6f:
            com.bytedance.common.jato.JatoXL.bindBigCore()
            goto L76
        L73:
            com.bytedance.common.jato.JatoXL.tryCpuBoost(r7)
        L76:
            int r4 = r4 + 1
            goto L11
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool.LIZ(int[], long, com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger):void");
    }
}
