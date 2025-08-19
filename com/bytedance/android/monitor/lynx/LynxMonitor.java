package com.bytedance.android.monitor.lynx;

import X.C0WAM;
import X.C11HK;
import X.C1547080qFj;
import X.C1547090qFk;
import X.C1548960qIl;
import X.C1549030qIs;
import X.C1549040qIt;
import X.C1549050qIu;
import X.C1GWB;
import X.C1GWC;
import X.C1GXR;
import X.C1GXT;
import X.C1GXU;
import X.C1GXX;
import X.C1GY9;
import X.C1GYD;
import X.C1GYK;
import X.C1GYL;
import X.C1GYR;
import X.C2214831Bfa;
import X.C2337581GVl;
import X.C2338061GXh;
import X.C2338201GXv;
import X.C2338211GXw;
import X.C2338231GXy;
import X.C2338341GYj;
import X.InterfaceC1547160qFr;
import X.RunnableC1901300zT3;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS69S0500000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxMonitor implements InterfaceC1547160qFr {
    public static final LynxMonitor LJIIIIZZ = C2338341GYj.LIZ;
    public final C1GYD LIZ;
    public final C2338061GXh LIZIZ;
    public final C1GYR LIZJ;
    public final C0WAM LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public TransmitThreadPoolExecutor LJII;

    @Override // X.InterfaceC1547160qFr
    public final void LIZIZ() {
    }

    static {
        System.currentTimeMillis();
        System.nanoTime();
    }

    public LynxMonitor() {
        C1547080qFj.LIZIZ.put("lynx", this);
        this.LIZ = new C1GYD();
        this.LIZIZ = new C2338061GXh();
        this.LIZJ = new C1GYR();
        this.LIZLLL = new C0WAM();
        this.LJ = 4;
        this.LJFF = 8;
        this.LJI = 15L;
        new C1GXX();
    }

    public static C11HK LJ() {
        HybridMonitor hybridMonitor = HybridMonitor.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(hybridMonitor, "HybridMonitor.getInstance()");
        C1GWC settingManager = hybridMonitor.getSettingManager();
        Intrinsics.checkExpressionValueIsNotNull(settingManager, "HybridMonitor.getInstance().settingManager");
        C1GWB c1gwb = (C1GWB) settingManager;
        if (c1gwb.LIZIZ == null) {
            c1gwb.LIZIZ = new C11HK();
        }
        C11HK c11hk = c1gwb.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(c11hk, "HybridMonitor.getInstanc…settingManager.lynxConfig");
        return c11hk;
    }

    public final boolean LIZ(String str, String str2) {
        Map map;
        Boolean bool;
        C0WAM c0wam = this.LIZLLL;
        c0wam.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (map = (Map) ((WeakHashMap) c0wam.LIZ).get(str)) != null && (bool = (Boolean) map.get(str2)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LJII(LynxView lynxView, C1GXT c1gxt) {
        C2338211GXw c2338211GXwLIZJ;
        LynxMonitorConfig lynxMonitorConfigLIZ = this.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ != null && (c2338211GXwLIZJ = this.LIZIZ.LIZJ(lynxView)) != null) {
            LJIIL(lynxMonitorConfigLIZ.getExecutor(), new ALambdaS69S0500000_51(this, c2338211GXwLIZJ, C1547090qFk.LIZLLL(lynxView), c1gxt, lynxMonitorConfigLIZ, 0));
        }
    }

    public final void LJIIIZ(C2338231GXy c2338231GXy, LynxView lynxView) {
        C2338211GXw c2338211GXwLIZJ;
        LynxMonitorConfig lynxMonitorConfigLIZ = this.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ != null && (c2338211GXwLIZJ = this.LIZIZ.LIZJ(lynxView)) != null) {
            LJIIL(lynxMonitorConfigLIZ.getExecutor(), new ALambdaS69S0500000_51(this, c2338211GXwLIZJ, C1547090qFk.LIZLLL(lynxView), c2338231GXy, lynxMonitorConfigLIZ, 1));
        }
    }

    public final void LJIIJ(LynxView lynxView, C1548960qIl c1548960qIl) {
        LynxMonitorConfig lynxMonitorConfigLIZ = this.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ == null || !lynxMonitorConfigLIZ.getEnableFetchReport()) {
            return;
        }
        LJ().getClass();
        C2338211GXw c2338211GXwLIZJ = this.LIZIZ.LIZJ(lynxView);
        if (c2338211GXwLIZJ != null) {
            LJIIL(lynxMonitorConfigLIZ.getExecutor(), new ALambdaS69S0500000_51(this, c2338211GXwLIZJ, C1547090qFk.LIZLLL(lynxView), c1548960qIl, lynxMonitorConfigLIZ, 2));
        }
    }

    public final void LJIIL(ExecutorService executorService, final Function0<Unit> function0) {
        if (executorService == null) {
            if (this.LJII == null) {
                this.LJII = new TransmitThreadPoolExecutor(this.LJ, this.LJFF, this.LJI, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardPolicy());
            }
            executorService = this.LJII;
            if (executorService == null) {
                Intrinsics.throwNpe();
            }
        }
        try {
            executorService.execute(new Runnable() { // from class: X.0lDE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.LynxMonitor", "runReport", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIILIIL(String str, String str2) {
        C0WAM c0wam = this.LIZLLL;
        c0wam.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Map concurrentHashMap = (Map) ((WeakHashMap) c0wam.LIZ).get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                ((WeakHashMap) c0wam.LIZ).put(str, concurrentHashMap);
            }
            concurrentHashMap.put(str2, Boolean.TRUE);
        }
    }

    public final void LJIIJJI(final C1GXU c1gxu, LynxView lynxView) {
        final C2338211GXw c2338211GXwLIZJ;
        final LynxMonitorConfig lynxMonitorConfigLIZ = this.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ != null && lynxMonitorConfigLIZ.getEnablePerfReport() && (c2338211GXwLIZJ = this.LIZIZ.LIZJ(lynxView)) != null) {
            String str = c2338211GXwLIZJ.LIZIZ;
            if (LIZ(str, PerformerBox.TYPE)) {
                return;
            }
            LJIILIIL(str, PerformerBox.TYPE);
            final C1549030qIs c1549030qIsLIZLLL = C1547090qFk.LIZLLL(lynxView);
            final C1549040qIt c1549040qItLJ = C1547090qFk.LJ(lynxView);
            final C2338201GXv c2338201GXvLIZ = this.LIZJ.LIZ(lynxView);
            LJIIL(lynxMonitorConfigLIZ.getExecutor(), new Function0<Unit>() { // from class: com.bytedance.android.monitor.lynx.LynxMonitor$reportPerf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    LynxMonitor lynxMonitor = this.this$0;
                    C2338211GXw c2338211GXw = c2338211GXwLIZJ;
                    C1549030qIs c1549030qIs = c1549030qIsLIZLLL;
                    C1549040qIt c1549040qIt = c1549040qItLJ;
                    C1GXU c1gxu2 = c1gxu;
                    if (c1gxu2 == null) {
                        c1gxu2 = new C1GXU();
                    }
                    C2338201GXv c2338201GXv = c2338201GXvLIZ;
                    LynxMonitorConfig lynxMonitorConfig = lynxMonitorConfigLIZ;
                    lynxMonitor.getClass();
                    c1gxu2.LJIIJJI = c2338201GXv;
                    LynxMonitor.LJFF(c2338211GXw, c1549030qIs, c1gxu2, lynxMonitorConfig, c1549040qIt);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC1547160qFr
    public final void LIZLLL(View view, C1549030qIs c1549030qIs, C1549050qIu c1549050qIu) {
        C2338211GXw c2338211GXwLIZJ;
        try {
            if (view == null) {
                LynxMonitorConfig lynxMonitorConfig = new LynxMonitorConfig(c1549050qIu.LIZLLL, new TTLiveWebViewMonitorDefault());
                C2338211GXw c2338211GXw = new C2338211GXw();
                c2338211GXw.LJFF = c1549050qIu.LIZJ;
                c2338211GXw.LJIIIZ = 999;
                LJFF(c2338211GXw, c1549030qIs, new C1GYL(), lynxMonitorConfig, c1549050qIu.LIZIZ());
                return;
            }
            LynxView lynxView = (LynxView) view;
            LynxMonitorConfig lynxMonitorConfigLIZ = this.LIZ.LIZ(lynxView);
            if (lynxMonitorConfigLIZ != null && (c2338211GXwLIZJ = this.LIZIZ.LIZJ(lynxView)) != null) {
                LJFF(c2338211GXwLIZJ, C1547090qFk.LIZLLL(view), new C1GYL(), lynxMonitorConfigLIZ, c1549050qIu.LIZIZ());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.ly.LynxMonitor", "reportContainerError", "java/lang/Throwable", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LJFF(C2338211GXw c2338211GXw, C1549030qIs c1549030qIs, C1GYK c1gyk, LynxMonitorConfig lynxMonitorConfig, C1549040qIt c1549040qIt) {
        C1GY9 c1gy9 = new C1GY9(c2338211GXw, c1gyk, c1549030qIs, c1549040qIt);
        if (lynxMonitorConfig.getEnableMonitor()) {
            c1gy9.LIZ = lynxMonitorConfig.getBizTag();
            ITTLiveWebViewMonitor monitor = lynxMonitorConfig.getMonitor();
            if (monitor != null) {
                C1GXR.LIZ(c1gy9, monitor);
            }
        }
    }

    public final void LJIIIIZZ(final LynxView lynxView, final String str, final String str2, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final JSONObject jSONObject4, final JSONObject jSONObject5, final boolean z) {
        C2214831Bfa.LIZ().execute(new RunnableC1901300zT3(new Function0<Unit>() { // from class: com.bytedance.android.monitor.lynx.LynxMonitor$reportCustom$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x009a A[PHI: r5
              0x009a: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:6:0x0014, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    r7 = this;
                    org.json.JSONObject r4 = r3
                    if (r4 != 0) goto L9
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                L9:
                    java.lang.String r1 = "platform"
                    r0 = 3
                    X.C1GVX.LJFF(r4, r1, r0)
                    com.lynx.tasm.LynxView r1 = r4
                    java.lang.String r5 = ""
                    r6 = 0
                    if (r1 == 0) goto L9a
                    com.bytedance.android.monitor.lynx.LynxMonitor r0 = r7.this$0
                    X.1GXh r0 = r0.LIZIZ
                    X.1GXw r0 = r0.LIZJ(r1)
                    if (r0 != 0) goto L2c
                    com.bytedance.android.monitor.lynx.LynxMonitor r0 = r7.this$0
                    X.1GXh r1 = r0.LIZIZ
                    com.lynx.tasm.LynxView r0 = r4
                    X.1GXw r0 = r1.LIZIZ(r0)
                    if (r0 == 0) goto L33
                L2c:
                    java.lang.String r1 = "virtual_aid"
                    java.lang.String r0 = r0.LJFF
                    X.C1GVX.LJIIIIZZ(r4, r1, r0)
                L33:
                    com.bytedance.android.monitor.lynx.LynxMonitor r0 = r7.this$0
                    X.1GYD r1 = r0.LIZ
                    com.lynx.tasm.LynxView r0 = r4
                    com.bytedance.android.monitor.lynx.config.LynxMonitorConfig r0 = r1.LIZ(r0)
                    if (r0 == 0) goto L46
                    java.lang.String r0 = r0.getBizTag()
                    if (r0 == 0) goto L46
                    r5 = r0
                L46:
                    com.bytedance.android.monitor.lynx.LynxMonitor r0 = r7.this$0
                    X.1GYD r1 = r0.LIZ
                    com.lynx.tasm.LynxView r0 = r4
                    com.bytedance.android.monitor.lynx.config.LynxMonitorConfig r0 = r1.LIZ(r0)
                    if (r0 == 0) goto L9a
                    com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor r3 = r0.getMonitor()
                L56:
                    java.lang.String r2 = r5
                    if (r2 == 0) goto L60
                    int r0 = r2.length()
                    if (r0 != 0) goto L69
                L60:
                    com.lynx.tasm.LynxView r0 = r4
                    if (r0 == 0) goto L68
                    java.lang.String r6 = r0.getTemplateUrl()
                L68:
                    r2 = r6
                L69:
                    X.1GXQ r1 = new X.1GXQ
                    java.lang.String r0 = r6
                    r1.<init>(r0)
                    r1.LIZIZ = r5
                    r1.LIZ = r2
                    org.json.JSONObject r0 = r7
                    r1.LIZLLL = r0
                    org.json.JSONObject r0 = r8
                    r1.LJ = r0
                    org.json.JSONObject r0 = r9
                    r1.LJFF = r0
                    org.json.JSONObject r0 = r10
                    r1.LJI = r0
                    r1.LJII = r4
                    boolean r0 = r11
                    r1.LJIIIZ = r0
                    r1.LJIIJ = r3
                    X.1GXz r1 = r1.LIZ()
                    com.bytedance.android.monitor.HybridMonitor r0 = com.bytedance.android.monitor.HybridMonitor.getInstance()
                    r0.customReport(r1)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L9a:
                    r3 = r6
                    goto L56
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitor.lynx.LynxMonitor$reportCustom$2.invoke():java.lang.Object");
            }
        }));
    }
}
