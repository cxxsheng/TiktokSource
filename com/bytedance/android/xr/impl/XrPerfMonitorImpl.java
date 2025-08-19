package com.bytedance.android.xr.impl;

import X.C1825140xUD;
import X.C1825150xUE;
import android.app.Activity;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.impl.XrPerfMonitorImpl;
import com.bytedance.android.xr.xrsdk_api.base.monitor.IXrPerformanceMonitor;
import com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrPerfMonitorImpl implements IXrPerformanceMonitor {
    public static XrPerformanceCallback LIZIZ;
    public static final XrPerfMonitorImpl LIZ = new XrPerfMonitorImpl();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(157));
    public static final C1825140xUD LIZLLL = new FpsTracer.IFPSCallBack() { // from class: X.0xUD
        @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
        public final void fpsCallBack(double d) {
            XrPerformanceCallback xrPerformanceCallback = XrPerfMonitorImpl.LIZIZ;
            if (xrPerformanceCallback != null) {
                xrPerformanceCallback.onMonitorFps(d / 1);
            }
        }
    };
    public static final C1825150xUE LJ = new FpsTracer.IDropFrameCallback() { // from class: X.0xUE
        @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
        public final void LIZ(JSONObject jSONObject) {
        }
    };

    @Override // com.bytedance.android.xr.xrsdk_api.base.monitor.IXrPerformanceMonitor
    public final Activity getTopValidActivity() {
        return ActivityStack.getValidTopActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // com.bytedance.android.xr.xrsdk_api.base.monitor.IXrPerformanceMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startMonitorCpuRate(com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback r18) throws java.lang.InterruptedException {
        /*
            r17 = this;
            java.lang.String r0 = "callback"
            r8 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r15 = java.lang.System.currentTimeMillis()
            long r6 = com.bytedance.apm.util.CommonMonitorUtil.getAppCPUTime()
            boolean r5 = com.bytedance.apm.util.CommonMonitorUtil.isProcStatCanRead()
            boolean r0 = com.bytedance.apm.util.CommonMonitorUtil.isProcStatCanRead()
            r13 = 0
            if (r0 == 0) goto L22
            long r11 = com.bytedance.apm.util.CommonMonitorUtil.getTotalCPUTime()
        L1f:
            r0 = 360(0x168, double:1.78E-321)
            goto L25
        L22:
            r11 = 0
            goto L1f
        L25:
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L29
            goto L35
        L29:
            r4 = move-exception
            java.lang.String r3 = "java/lang/InterruptedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.x.im.xrp1"
            java.lang.String r0 = "stmocprat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L35:
            long r9 = com.bytedance.apm.util.CommonMonitorUtil.getAppCPUTime()
            if (r5 == 0) goto L70
            long r1 = com.bytedance.apm.util.CommonMonitorUtil.getTotalCPUTime()
            long r1 = r1 - r11
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 <= 0) goto L70
            float r3 = (float) r9
            float r0 = (float) r6
            float r3 = r3 - r0
            float r0 = (float) r1
            float r3 = r3 / r0
            double r4 = (double) r3
        L4a:
            double r2 = (double) r9
            double r0 = (double) r6
            double r2 = r2 - r0
            r0 = 1000(0x3e8, float:1.401E-42)
            double r0 = (double) r0
            double r2 = r2 * r0
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r15
            double r0 = (double) r6
            double r2 = r2 / r0
            r0 = 100
            long r6 = com.bytedance.apm.util.CommonMonitorUtil.getScClkTck(r0)
            double r0 = (double) r6
            double r2 = r2 / r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            if (r0 <= 0) goto L6c
            double r0 = (double) r0
            double r2 = r2 / r0
        L6c:
            r8.onMonitorCpuRate(r4, r2)
            return
        L70:
            r4 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.XrPerfMonitorImpl.startMonitorCpuRate(com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback):void");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.monitor.IXrPerformanceMonitor
    public final synchronized void startMonitorFps(final long j, XrPerformanceCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!Intrinsics.areEqual(callback, LIZIZ)) {
            LIZIZ = callback;
        }
        XQContext.INSTANCE.getMainHandler().post(new Runnable(j, jCurrentTimeMillis) { // from class: X.0xUB
            public CallbackRunnable _d_p;
            public final /* synthetic */ long a;

            @Override // java.lang.Runnable
            public final void run() {
                XrPerfMonitorImpl xrPerfMonitorImpl = XrPerfMonitorImpl.LIZ;
                ((FpsTracer) XrPerfMonitorImpl.LIZJ.getValue()).start();
                XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0xUC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XrPerfMonitorImpl xrPerfMonitorImpl2 = XrPerfMonitorImpl.LIZ;
                        ((FpsTracer) XrPerfMonitorImpl.LIZJ.getValue()).stop();
                    }
                }, this.a);
            }
        });
    }
}
