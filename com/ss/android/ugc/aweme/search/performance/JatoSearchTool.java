package com.ss.android.ugc.aweme.search.performance;

import X.C1170710gSg;
import X.RunnableC1163520gH5;
import X.RunnableC1170770gSm;
import X.RunnableC1170780gSn;
import Y.ASListenerS16S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.abtest.experiment.JatoSearchExperiment;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class JatoSearchTool {
    public static final TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final RunnableC1170780gSn LJ;
    public static final RunnableC1170770gSm LJFF;
    public static final ASListenerS16S0100000_26 LJI;
    public static final C1170710gSg LJII;

    public static final class OptimizeBoostOnScrollListener {
        public boolean LIZ;
        public boolean LIZIZ;
        public final Function0<Unit> LIZJ = new ALambdaS857S0100000_26(this, 945);

        public final void LIZ() {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 32}, 500L, JatoTrigger.ON_SCROLL);
            TransmitHandler transmitHandler2 = JatoSearchTool.LIZ;
            QmiHandler.removeCallbacks2(transmitHandler2, new RunnableC1163520gH5(this.LIZJ));
            transmitHandler2.postDelayed(new RunnableC1163520gH5(this.LIZJ), 500L);
        }

        public final void LIZIZ(int i) {
            if (i != 0) {
                this.LIZ = true;
                LIZ();
                if (!this.LIZIZ) {
                    TransmitHandler transmitHandler = JatoSearchTool.LIZ;
                    JatoSearchTool.LIZ(new int[]{8, 1}, Long.MAX_VALUE, JatoTrigger.ON_SCROLL);
                    this.LIZIZ = true;
                    return;
                }
                return;
            }
            if (this.LIZIZ) {
                JatoSearchTool.LIZIZ(8, 1);
                this.LIZIZ = false;
            }
            QmiHandler.removeCallbacks2(JatoSearchTool.LIZ, new RunnableC1163520gH5(this.LIZJ));
            this.LIZ = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gSg] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JatoSearchTool_<clinit>_handler");
        LIZ = transmitHandler;
        if (((Number) JatoSearchExperiment.LIZ.getValue()).intValue() != 0) {
            Jato.init(ApplicationHolder.getApplication(), false, new JatoListener() { // from class: X.0gSo
                @Override // com.bytedance.common.jato.JatoListener
                public final void onDebugInfo(String str) {
                }

                @Override // com.bytedance.common.jato.JatoListener
                public final void onErrorInfo(String str, Throwable th) {
                }
            }, ThreadPoolHelper.getIOExecutor());
        }
        LIZIZ = true;
        LIZJ = true;
        LJ = RunnableC1170780gSn.a;
        LJFF = RunnableC1170770gSm.a;
        LJI = new ASListenerS16S0100000_26(15);
        LJII = new w() { // from class: X.0gSg
            public final JatoSearchTool.OptimizeBoostOnScrollListener LIZ;

            {
                JatoSearchTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener;
                List<String> list = C1170810gSq.LIZ;
                if (C1170810gSq.LIZIZ) {
                    optimizeBoostOnScrollListener = new JatoSearchTool.OptimizeBoostOnScrollListener();
                } else {
                    optimizeBoostOnScrollListener = null;
                }
                this.LIZ = optimizeBoostOnScrollListener;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
            public final void LIZ(int i) {
                JatoSearchTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener = this.LIZ;
                if (optimizeBoostOnScrollListener != null) {
                    optimizeBoostOnScrollListener.LIZIZ(i);
                } else {
                    if (i != 1) {
                        return;
                    }
                    TransmitHandler transmitHandler2 = JatoSearchTool.LIZ;
                    JatoSearchTool.LIZ(new int[]{2, 8}, 500L, JatoTrigger.ON_SCROLL);
                }
            }
        };
    }

    public static void LIZIZ(int... masks) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        for (int i : masks) {
            if (i != 1) {
                if (i != 8) {
                    if (i == 16) {
                        JatoXL.resetRenderThread();
                    }
                } else {
                    LIZLLL = false;
                    TransmitHandler transmitHandler = LIZ;
                    QmiHandler.removeCallbacks2(transmitHandler, LJ);
                    QmiHandler.removeCallbacks2(transmitHandler, LJFF);
                    Jato.stopBlockGc("search");
                }
            } else {
                Jato.resetCoreBind();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int[] r9, long r10, com.ss.android.ugc.aweme.search.performance.JatoTrigger r12) {
        /*
            java.lang.String r0 = "masks"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "trigger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.JatoSearchExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r8 = 0
            r5 = 1
            if (r0 != 0) goto L1b
            return
        L1b:
            android.os.SystemClock.uptimeMillis()
            int r4 = r9.length
            r3 = 0
        L20:
            if (r3 >= r4) goto Lb8
            r2 = r9[r3]
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.JatoSearchExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r2
            if (r0 != r2) goto L5e
            r6 = 2
            if (r2 == r6) goto L9e
            java.util.List<java.lang.String> r1 = X.C1170810gSq.LIZ
            java.lang.String r0 = "ALL"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4b
            java.lang.String r0 = r12.name()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4b
            return
        L4b:
            if (r2 == r5) goto Lab
            if (r2 == r6) goto L9e
            r0 = 8
            if (r2 == r0) goto L6b
            r0 = 16
            if (r2 == r0) goto L61
            r0 = 32
            if (r2 != r0) goto L5e
            com.bytedance.common.jato.Jato.tryGpuBoost(r10)
        L5e:
            int r3 = r3 + 1
            goto L20
        L61:
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            r0 = -20
            com.bytedance.common.jato.JatoXL.boostRenderThread(r1, r0)
            goto L5e
        L6b:
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            java.lang.String r0 = "search"
            com.bytedance.common.jato.Jato.startBlockGc(r0)
            com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZLLL = r5
            long r1 = X.C1170810gSq.LIZJ
            r6 = 0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L5e
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r6 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZ
            X.0gSm r0 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LJFF
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r6, r0)
            r6.postDelayed(r0, r1)
            goto L5e
        L8e:
            com.bytedance.common.jato.Jato.requestBlockGc(r10)
            com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZLLL = r5
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZ
            X.0gSn r0 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LJ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            r1.postDelayed(r0, r10)
            goto L5e
        L9e:
            boolean r0 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZIZ
            if (r0 == 0) goto La7
            com.bytedance.common.jato.Jato.preloadBoostInfo()
            com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZIZ = r8
        La7:
            com.bytedance.common.jato.Jato.tryCpuBoost(r10)
            goto L5e
        Lab:
            boolean r0 = com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZJ
            if (r0 == 0) goto Lb4
            com.bytedance.common.jato.Jato.preloadCpusetInfo()
            com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZJ = r8
        Lb4:
            com.bytedance.common.jato.Jato.bindBigCore()
            goto L5e
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.performance.JatoSearchTool.LIZ(int[], long, com.ss.android.ugc.aweme.search.performance.JatoTrigger):void");
    }
}
