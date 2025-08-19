package com.bytedance.android.monitorV2.lynx.impl;

import X.C1546900qFR;
import X.C1552330qOC;
import X.C1901340zT7;
import X.C1GXB;
import X.C1GXC;
import X.C1GXF;
import X.C1GXK;
import X.C1GYC;
import X.C1GYN;
import X.C20321614Wt;
import X.C2337721GVz;
import X.C2337951GWw;
import X.C2338151GXq;
import X.InterfaceC1563840qgl;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.entity.PvData;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.TraceEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxViewNavigationDataManager extends C1GYN implements InterfaceC1563840qgl {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final LynxViewDataManager b;
    public final long c;
    public final Lazy d;
    public String e;
    public String f;
    public JSONObject g;
    public final C2338151GXq h;
    public C1GXK i;
    public String j;
    public final C1GXB k;
    public volatile String l;

    /* renamed from: m, reason: collision with root package name */
    public BidInfo.BidConfig f6994m;
    public volatile boolean n;
    public final Function3<String, BidInfo.BidConfig, String, Unit> o;
    public C1GXC p;
    public final C1546900qFR q;
    public final C1GYC r;
    public final C1552330qOC s;

    /* renamed from: t, reason: collision with root package name */
    public long f6995t;
    public long u;
    public int v;
    public Function1<? super JSONObject, Unit> w;
    public final Lazy x;
    public boolean y;
    public boolean z;

    public final CommonEvent LIZLLL() {
        return (CommonEvent) this.x.getValue();
    }

    public final LynxView LIZJ() {
        LynxView lynxViewLIZJ = this.b.LIZJ();
        if (lynxViewLIZJ == null) {
            MonitorLog.e("HybridMonitorSDK_V2", "Host view seem to be destroyed, investigation terminated.", new Throwable());
            return null;
        }
        return lynxViewLIZJ;
    }

    public final void LJIIJJI() throws NumberFormatException {
        boolean z;
        if (this.B && this.C) {
            z = true;
        } else {
            z = false;
        }
        if (((C1901340zT7) LynxProxy.LIZJ.getValue()).LIZ() != null) {
            if (z && this.E) {
                this.k.LIZIZ();
                return;
            }
            return;
        }
        if (!z || !this.D) {
            return;
        }
        LJIIJ();
        this.k.LIZIZ();
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jsonObject;
        JSONObject jsonObject2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("nativeBase", LIZLLL().getNativeBase().toJsonObject());
        BaseNativeInfo nativeInfo = LIZLLL().getNativeInfo();
        JSONObject jsonObject3 = null;
        if (nativeInfo != null) {
            jsonObject = nativeInfo.toJsonObject();
        } else {
            jsonObject = null;
        }
        jSONObject.put("nativeInfo", jsonObject);
        jSONObject.put("jsInfo", LIZLLL().LJIIZILJ);
        jSONObject.put("jsBase", LIZLLL().LJI);
        ContainerInfo containerInfo = LIZLLL().LJIILLIIL;
        if (containerInfo != null) {
            jsonObject2 = containerInfo.toJsonObject();
        } else {
            jsonObject2 = null;
        }
        jSONObject.put("containerInfo", jsonObject2);
        ContainerBase containerBase = LIZLLL().LJII;
        if (containerBase != null) {
            jsonObject3 = containerBase.toJsonObject();
        }
        jSONObject.put("containerBase", jsonObject3);
        return jSONObject;
    }

    public final void LJIIL() {
        C1GXK c1gxk = this.i;
        c1gxk.LJIIJ = this.h;
        this.r.LIZ = c1gxk;
        LIZLLL().LJIILL = this.r;
        LIZLLL().LJII(this.b.LIZIZ());
        LIZLLL().LJIILLIIL = new ContainerInfo((Map<String, ? extends Object>) this.p.LIZIZ);
        LIZLLL().LJII = new ContainerBase((Map<String, ? extends Object>) this.p.LIZ);
        LIZLLL().LIZLLL();
    }

    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: ");
        sb.append(this.j);
        sb.append(", view: ");
        sb.append(LIZJ());
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        this.h.LIZLLL = System.currentTimeMillis();
        if (!this.y) {
            if (!this.z) {
                LynxViewDataManager lynxViewDataManager = this.b;
                if (lynxViewDataManager.f && lynxViewDataManager.g) {
                    this.i.LIZ(2);
                } else {
                    this.i.LIZ(3);
                }
            }
            this.i.LJIIJ = this.h;
            LJIIL();
            LJIIJ();
            this.k.LIZIZ();
        }
        this.w = null;
        String str = this.b.LIZIZ().navigationId;
        Intrinsics.checkNotNullExpressionValue(str, "lynxViewDataManager.commonProps.navigationId");
        InternalWatcher.LIZ(str, "blank_check", null, null);
        LJFF(null, "monitor");
    }

    public final void LJIIJ() throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportPerf: ");
        sb.append(this.j);
        sb.append(", view: ");
        sb.append(LIZJ());
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        if (Switches.lynxPerf.not()) {
            LIZLLL().onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
            return;
        }
        if (this.y) {
            LIZLLL().onEventTerminated(HybridEvent.TerminateType.EVENT_REPEATED);
        } else {
            this.y = true;
            LJ(false);
            this.k.LIZJ(LIZLLL());
        }
        LynxView lynxViewLIZJ = LIZJ();
        if (lynxViewLIZJ != null) {
            for (Map.Entry<String, Object> entry : ContainerDataCache.INSTANCE.getContainerInfoByView(lynxViewLIZJ).toSingleMap().entrySet()) {
                if (entry.getValue() instanceof Long) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                    long j = 1000;
                    long jLongValue = ((Long) value).longValue() * j * j;
                    LynxViewMonitor.Companion.getClass();
                    TraceEvent.instant(0L, key, jLongValue - LynxViewMonitor.LIZIZ);
                }
            }
        }
    }

    @Override // X.InterfaceC1563840qgl
    public final void LIZ(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        this.f = monitorId;
        this.p = new C1GXC(monitorId);
    }

    @Override // X.C1GYN
    public void onEventPost(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.k.LIZJ(event);
        this.q.LIZIZ(event);
        if (event instanceof CommonEvent) {
            this.s.LIZ((CommonEvent) event);
        }
    }

    public final void LJII(C2337721GVz data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.i.LIZ(1);
        C1GXK c1gxk = this.i;
        C2338151GXq c2338151GXq = this.h;
        c1gxk.LJIIJ = c2338151GXq;
        if (c2338151GXq != null) {
            c2338151GXq.LJI = 2;
            c2338151GXq.LIZLLL = System.currentTimeMillis();
        }
        this.k.LIZIZ();
        LJIIL();
        LJIIJ();
    }

    public final void LJI(String str) {
        LynxView lynxViewLIZJ = LIZJ();
        if (lynxViewLIZJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStart: ");
        sb.append(str);
        sb.append(", view: ");
        sb.append(LIZJ());
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        this.i.LJIIJ = this.h;
        this.j = lynxViewLIZJ.getTemplateUrl();
        this.h.LIZ = System.currentTimeMillis();
        C2338151GXq c2338151GXq = this.h;
        c2338151GXq.LIZJ = c2338151GXq.LIZ;
        c2338151GXq.LJI = 1;
        this.q.LIZ(1);
        this.k.LIZJ(C2337951GWw.LIZIZ("navigationStart", new PvData(), new ALambdaS100S1000000_51(str, 2)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewNavigationDataManager(LynxViewDataManager lynxViewDataManager) {
        String templateUrl;
        super(lynxViewDataManager.a.get());
        Intrinsics.checkNotNullParameter(lynxViewDataManager, "lynxViewDataManager");
        this.b = lynxViewDataManager;
        this.c = System.currentTimeMillis();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(56));
        this.e = "";
        this.f = "";
        this.g = new JSONObject();
        this.h = new C2338151GXq();
        this.i = new C1GXK();
        LynxView lynxViewLIZJ = LIZJ();
        if (lynxViewLIZJ != null) {
            templateUrl = lynxViewLIZJ.getTemplateUrl();
        } else {
            templateUrl = null;
        }
        this.j = templateUrl;
        this.k = new C1GXB(this);
        String DEFAULT = BidInfo.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.l = DEFAULT;
        this.f6994m = new BidInfo.BidConfig(BidInfo.DEFAULT);
        this.o = new ALambdaS1033S0100000_51(this, 5);
        this.p = new C1GXC(this.f);
        this.q = new C1546900qFR(lynxViewDataManager.LIZIZ());
        this.r = new C1GYC();
        this.s = new C1552330qOC(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"res_loader_perf_template", "res_loader_perf", "jsbPerfV2"}));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 153));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r9) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            com.bytedance.android.monitorV2.event.CommonEvent r0 = r8.LIZLLL()
            com.bytedance.android.monitorV2.base.BaseNativeInfo r2 = r0.getNativeInfo()
            boolean r0 = r2 instanceof X.C1GYC
            r1 = 0
            if (r0 == 0) goto Lb8
            X.1GYC r2 = (X.C1GYC) r2
            if (r2 == 0) goto Lb8
            com.bytedance.android.monitorV2.base.BaseNativeInfo r2 = r2.LIZ
        L13:
            boolean r0 = r2 instanceof X.C1GXK
            if (r0 == 0) goto Lb4
            X.1GXK r2 = (X.C1GXK) r2
            if (r2 == 0) goto Lb4
            java.util.Map<java.lang.String, java.lang.Object> r4 = r2.LJIILJJIL
            if (r4 == 0) goto Lb5
            java.lang.String r0 = "setup_timing"
            java.lang.Object r2 = r4.get(r0)
        L25:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto Lb1
            java.util.Map r2 = (java.util.Map) r2
        L2b:
            java.lang.String r7 = "draw_end"
            r5 = 0
            if (r2 == 0) goto Lae
            java.lang.Object r0 = r2.get(r7)
            if (r0 == 0) goto Lae
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto Lae
            long r2 = java.lang.Long.parseLong(r0)
        L41:
            if (r4 == 0) goto Lac
            java.lang.String r0 = "update_timings"
            java.lang.Object r4 = r4.get(r0)
        L49:
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto L57
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L57
            java.lang.String r0 = "__lynx_timing_actual_fmp"
            java.lang.Object r1 = r4.get(r0)
        L57:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto La9
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto La9
            java.lang.Object r0 = r1.get(r7)
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto La9
            long r0 = java.lang.Long.parseLong(r0)
        L6f:
            r8.f6995t = r0
            long r2 = java.lang.Math.max(r2, r0)
            r8.u = r2
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L93
            X.0qOC r4 = r8.s
            X.1GYC r0 = r8.r
            org.json.JSONObject r1 = r0.LIZIZ
            java.lang.String r0 = "lynx"
            r4.LIZJ(r2, r0, r1)
            if (r9 == 0) goto L93
            int r1 = r8.v
            r0 = 1
            if (r1 != r0) goto L94
            long r1 = r8.u
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L9d
        L93:
            return
        L94:
            r0 = 2
            if (r1 != r0) goto L93
            long r1 = r8.f6995t
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L93
        L9d:
            kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r1 = r8.w
            if (r1 == 0) goto L93
            org.json.JSONObject r0 = r8.LIZIZ()
            r1.invoke(r0)
            return
        La9:
            r0 = 0
            goto L6f
        Lac:
            r4 = r1
            goto L49
        Lae:
            r2 = 0
            goto L41
        Lb1:
            r2 = r1
            goto L2b
        Lb4:
            r4 = r1
        Lb5:
            r2 = r1
            goto L25
        Lb8:
            r2 = r1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager.LJ(boolean):void");
    }

    public final void LJFF(C20321614Wt c20321614Wt, String detectFrom) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(detectFrom, "detectFrom");
        if (this.A) {
            LynxView lynxViewLIZJ = LIZJ();
            if (lynxViewLIZJ != null && c20321614Wt != null) {
                c20321614Wt.onDetectCost(lynxViewLIZJ, "0", 0L, 0L);
                c20321614Wt.onDetectResult(lynxViewLIZJ, "0", 0.0f);
                return;
            }
            return;
        }
        this.A = true;
        try {
            new C1GXF(this).LIZ(c20321614Wt, detectFrom);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.lyn73", "inv1bla1det1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        ExceptionUtil.handleException(thM1869exceptionOrNullimpl);
    }
}
