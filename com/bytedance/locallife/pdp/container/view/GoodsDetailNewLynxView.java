package com.bytedance.locallife.pdp.container.view;

import X.C028M;
import X.C028N;
import X.C0XNL;
import X.C1534040puh;
import X.C1539820q41;
import X.C16GP;
import X.C16OJ;
import X.C16PC;
import X.C16PI;
import X.C16PK;
import X.C16QM;
import X.C16RD;
import X.C16RG;
import X.C16RK;
import X.C16T0;
import X.C16T1;
import X.C16T5;
import X.C16TA;
import X.C16TB;
import X.C16TH;
import X.C16UC;
import X.C16UE;
import X.C16UG;
import X.C16UM;
import X.C16UV;
import X.C16UX;
import X.C16UZ;
import X.C16VR;
import X.C1906080zal;
import X.C1910160zhL;
import X.C1910330zhc;
import X.C1910780ziL;
import X.C20820616Sr;
import X.C20820916Su;
import X.C20821716Tc;
import X.C20825816Ur;
import X.C20826216Uv;
import X.C605102Hm;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918250zuO;
import X.InterfaceC20811816Ph;
import X.InterfaceC20812516Po;
import X.InterfaceC20821016Sv;
import X.InterfaceC20822916To;
import X.InterfaceC20823116Tq;
import X.InterfaceC20823316Ts;
import X.InterfaceC2177708Yi;
import Y.AObjectS93S0200000_42;
import Y.AObserverS125S1100000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.lynx.DitoCubeListener;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.pdp.biz.common.frame.FrameInfo;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import com.bytedance.locallife.pdp.opt.GoodsLynxTimingApiManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class GoodsDetailNewLynxView extends GoodsDetailNewBaseLynxView implements InterfaceC20823116Tq, InterfaceC20822916To, InterfaceC20821016Sv, C16UM, C16QM, ByteXGenericLifecycleObserver {
    public boolean C1;
    public final C16PC C2;
    public final C20820616Sr C3;
    public LynxLoadDispatcher G2;
    public final C16TB G3;
    public boolean H1;
    public final InterfaceC20812516Po H2;
    public final C16TA H3;
    public boolean L0;
    public long L1;
    public C16OJ P0;
    public int P1;
    public final C16RG P2;
    public final C16T1 P3;
    public final AObjectS93S0200000_42 T1;
    public final C16T5 T2;
    public final C16T0 V0;
    public boolean V1;
    public final C16TH V2;
    public final C16RD V3;
    public final Rect b1;
    public Boolean b2;
    public final C16RD b4;
    public String g1;
    public boolean g2;
    public final InterfaceC1916910zsE k4;
    public final C20820916Su o3;
    public Object p1;
    public boolean p2;
    public final Lazy u1;
    public final InterfaceC20823316Ts u2;
    public String v1;
    public final InterfaceC20811816Ph v2;
    public long x1;
    public final Boolean x2;
    public boolean y1;
    public final InterfaceC1918250zuO y2;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC20821016Sv
    public final boolean LJII() {
        return this.g2;
    }

    @Override // X.InterfaceC20821016Sv
    public final boolean LJJ() {
        return this.p2;
    }

    public final Object getLastData() {
        return this.p1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    private final String getNodeTag() {
        C1910330zhc c1910330zhc;
        ?? model = getModel();
        if (model != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LIZIZ;
        }
        return null;
    }

    public final boolean getDitoLynxDataDeserializationOptimizeOpen() {
        return ((Boolean) this.u1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC20821016Sv
    public boolean getPreloadStatus() {
        Boolean bool = this.b2;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // X.C16UM
    public String getViewTag() {
        C1910330zhc c1910330zhc;
        ?? model = getModel();
        if (model != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LIZIZ;
        }
        return null;
    }

    @Override // X.C16UM
    public final void LJIIIIZZ() {
        setVisibility(0);
        new ALambdaS873S0100000_42(this, 110);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    @Override // X.C16UM
    public final void LJIILLIIL() {
        setVisibility(4);
        new ALambdaS873S0100000_42(this, 109);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    @Override // X.InterfaceC20823116Tq
    public final boolean LJIJJLI() {
        DelegateStatus delegateStatusLIZ;
        CubeContext cubeContext;
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate != null && (cubeContext = delegate.getCubeContext()) != null) {
            delegateStatusLIZ = cubeContext.LIZ();
        } else {
            delegateStatusLIZ = null;
        }
        if (delegateStatusLIZ == DelegateStatus.SUCCESS) {
            return true;
        }
        return false;
    }

    @Override // X.C16UM
    public final boolean LJIIL() {
        View viewRealView;
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate != null && (viewRealView = delegate.realView()) != null) {
            new ALambdaS567S0200000_42(this, viewRealView, 13);
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
            if (viewRealView.getWidth() > 0 && viewRealView.getHeight() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // X.C16UM
    public int getIndexInBody() {
        String strLJIIIIZZ;
        ?? model;
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        ?? model2 = getModel();
        if (model2 != 0 && (c1910330zhc2 = model2.LIZIZ) != null) {
            strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc2);
        } else {
            strLJIIIIZZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, "body") && (model = getModel()) != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LJIILLIIL();
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        String str;
        super.LJJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData: ");
        ?? model = getModel();
        Boolean boolValueOf = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLL().removeObserver(this.T1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJI() {
        /*
            r4 = this;
            X.16RG r0 = r4.P2
            com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher r0 = r0.w7()
            r4.G2 = r0
            X.0jCl<com.bytedance.locallife.cube.api.i.ICubeGlobalListener> r0 = com.bytedance.locallife.cube.Cube.LIZ
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r0 = r4.getDelegate()
            com.bytedance.locallife.cube.Cube.LJIIJJI(r0)
            X.16RG r1 = r4.P2
            java.lang.String r0 = r4.getNodeTag()
            java.lang.String r2 = ""
            if (r0 != 0) goto L1c
            r0 = r2
        L1c:
            boolean r0 = r1.l9(r0)
            if (r0 == 0) goto L5f
            X.16RG r1 = r4.P2
            java.lang.String r0 = r4.getNodeTag()
            if (r0 != 0) goto L2b
            r0 = r2
        L2b:
            boolean r0 = r1.ud(r0)
            if (r0 != 0) goto L5f
            X.16RG r1 = r4.P2
            java.lang.String r0 = r4.getNodeTag()
            if (r0 == 0) goto L3a
            r2 = r0
        L3a:
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r0 = r1.g9(r2)
            r4.setDelegate(r0)
        L41:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r4)
            X.16T5 r2 = r4.T2
            r2.getClass()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.LJ = r0
            r1 = 0
            r2.LJI = r1
            r2.LJII = r1
            r0 = 0
            r2.LJFF = r0
            r4.b2 = r0
            r4.g2 = r1
            r4.p2 = r1
            return
        L5f:
            X.16RG r3 = r4.P2
            com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel r2 = com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView.LJJJJLL(r4)
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 134(0x86, float:1.88E-43)
            r1.<init>(r4, r0)
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r0 = r3.PO(r2, r1)
            r4.setDelegate(r0)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView.LJLJI():void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public final void LJLJJI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLynxViewShow: ");
        ?? model = getModel();
        Boolean boolValueOf = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" : hasPreload = ");
        sb.append(this.b2);
        sb.append(", createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_show", new JSONObject());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public final String getNewUrl() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        List<String> list = C028M.LIZ;
        ?? model = getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("force_full_screen", getDitoViewModel().z.get("force_full_screen"));
        String str2 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("trace_session_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534040puh.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        return C028M.LIZ(str, mapMutableMapOf);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailNewBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        String str;
        Boolean boolValueOf;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: ");
        ?? model = getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        this.k4.X3().Xf(this);
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.destroy();
        }
        C16T5 c16t5 = this.T2;
        c16t5.getClass();
        c16t5.LJ = new Rect();
        c16t5.LJI = 0;
        c16t5.LJII = 0;
        c16t5.LJFF = null;
        c16t5.LIZLLL.clear();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailNewBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: ");
        ?? model = getModel();
        String str2 = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": normal");
        StringBuilderCache.release(sb);
        if (this.y1) {
            this.L1 = System.currentTimeMillis();
            LJLJJI();
        } else {
            InterfaceC20811816Ph interfaceC20811816Ph = this.v2;
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (interfaceC20811816Ph.LJJIJIIJI(str2) && getGlobalVisibleRect(this.b1)) {
                this.L1 = System.currentTimeMillis();
                LJLJJI();
            }
        }
        this.H1 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        LJLJI();
        this.k4.X3().Ty(this);
        ?? model = getModel();
        if (model == 0 || !C1910160zhL.LJ(model)) {
            this.T2.LIZ(this);
        }
        FrameInfo frameInfoLIZ = this.y2.LIZ(getModel(), this.H2);
        if (frameInfoLIZ != null) {
            LJIIIZ(frameInfoLIZ.LIZ());
        }
        C16PC c16pc = this.C2;
        ?? model2 = getModel();
        String str2 = null;
        if (model2 != 0 && (ditoNode2 = model2.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        if (c16pc.LIZ(str)) {
            ?? model3 = getModel();
            if (model3 != 0 && (ditoNode = model3.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (!C20821716Tc.LIZ(this.P2.getFragment())) {
                this.C2.LIZIZ().observe(this, new AObserverS125S1100000_42(this, str2, 1));
            }
        }
        getDataCenter().LJJJJZI(1, "refreshGoodsDetail").observe(this, new AObserverS271S0100000_42(this, 16));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() throws JSONException {
        String str;
        C1910330zhc c1910330zhc;
        String strLJII;
        C1910330zhc c1910330zhc2;
        super.onPause();
        this.H1 = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: ");
        ?? model = getModel();
        String strLJII2 = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": normal");
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.L1;
        if (jCurrentTimeMillis > 150 && this.P1 > 20) {
            ?? model2 = getModel();
            if (model2 != 0 && (c1910330zhc2 = model2.LIZIZ) != null) {
                strLJII = C1910330zhc.LJII(c1910330zhc2);
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual("body", strLJII)) {
                this.L1 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stayDurationTime", jCurrentTimeMillis);
                jSONObject.put("currentHeight", this.P1);
                jSONObject.put("component", getMeasuredHeight());
                jSONObject.put("actionType", "click");
                jSONObject.put("nodeTag", getNodeTag());
                IPoiLynxKitDelegate delegate = getDelegate();
                if (delegate != null) {
                    delegate.sendEvent("poi_d_event_component_hide", jSONObject);
                }
            }
        }
        ?? model3 = getModel();
        if (model3 != 0 && (c1910330zhc = model3.LIZIZ) != null) {
            strLJII2 = C1910330zhc.LJII(c1910330zhc);
        }
        if (!Intrinsics.areEqual("body", strLJII2)) {
            this.L1 = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("stayDurationTime", jCurrentTimeMillis);
            jSONObject2.put("component", getMeasuredHeight());
            jSONObject2.put("nodeTag", getNodeTag());
            IPoiLynxKitDelegate delegate2 = getDelegate();
            if (delegate2 != null) {
                delegate2.sendEvent("poi_d_event_component_hide", jSONObject2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v112, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v115, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v118, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v121, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v124, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v135, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v140, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v37, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v53, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v57, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v78, types: [X.16TU] */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        String str;
        Boolean boolValueOf;
        boolean z;
        String strLJIIJ;
        boolean zAreEqual;
        Object objLIZJ;
        String strLJIIJ2;
        LynxLoadDispatcher.LoadType loadType;
        C16RD c16rd;
        C16UG c16ug;
        String str2;
        DitoNode ditoNode;
        Map<String, String> template;
        String str3;
        String str4;
        DitoNode ditoNode2;
        Map<String, String> template2;
        DitoNode ditoNode3;
        Map<String, String> template3;
        int i;
        int i2;
        int i3;
        boolean z2;
        C1910780ziL c1910780ziL;
        C1910780ziL c1910780ziL2;
        C1910780ziL c1910780ziL3;
        C1910780ziL c1910780ziL4;
        InterfaceC20823316Ts interfaceC20823316Ts;
        View viewRealView;
        Object objLIZJ2;
        String str5;
        List<String> listLJJIJIL;
        C1910330zhc c1910330zhc;
        DitoNode ditoNode4;
        Map<String, String> template4;
        super.LJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData: ");
        ?? model = getModel();
        LynxView lynxView = null;
        if (model != 0 && (ditoNode4 = model.LIZIZ.LIZ) != null && (template4 = ditoNode4.getTemplate()) != null) {
            str = template4.get("url");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", isCreateFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLL().observe(this, this.T1);
        boolean z3 = true;
        getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, new AObserverS271S0100000_42(this, 14));
        String traceSessionId = this.P2.getTraceSessionId();
        if (C028N.LIZ(this.v1) && C028N.LIZ(traceSessionId) && !Intrinsics.areEqual(this.v1, traceSessionId)) {
            z = true;
        } else {
            z = false;
            if (getDitoLynxDataDeserializationOptimizeOpen()) {
                Object obj = this.p1;
                ?? model3 = getModel();
                if (model3 != 0) {
                    objLIZJ = model3.LIZJ();
                } else {
                    objLIZJ = null;
                }
                zAreEqual = Objects.equals(obj, objLIZJ);
            } else {
                LynxDitoModel lynxDitoModel = (LynxDitoModel) getModel();
                if (lynxDitoModel != null) {
                    strLJIIJ = lynxDitoModel.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                zAreEqual = Intrinsics.areEqual(this.g1, strLJIIJ);
            }
            if (zAreEqual) {
                return;
            }
        }
        if (getHasSubStick()) {
            return;
        }
        String str6 = "";
        if (z) {
            C16PI c16pi = C16PK.LIZ;
            ?? model4 = getModel();
            if (model4 == 0 || (c1910330zhc = model4.LIZIZ) == null || (str5 = c1910330zhc.LIZIZ) == null) {
                str5 = "";
            }
            C16PI c16pi2 = C16PK.LIZ;
            if (c16pi2 == null || (listLJJIJIL = c16pi2.LJJIJIL()) == null) {
                listLJJIJIL = C16PK.LIZLLL;
            }
            if (!listLJJIJIL.contains(str5)) {
                LJLJI();
            }
        }
        this.v1 = this.P2.getTraceSessionId();
        if (getDitoLynxDataDeserializationOptimizeOpen()) {
            ?? model5 = getModel();
            if (model5 != 0) {
                objLIZJ2 = model5.LIZJ();
            } else {
                objLIZJ2 = null;
            }
            this.p1 = objLIZJ2;
        } else {
            LynxDitoModel lynxDitoModel2 = (LynxDitoModel) getModel();
            if (lynxDitoModel2 != null) {
                strLJIIJ2 = lynxDitoModel2.LJIIJ();
            } else {
                strLJIIJ2 = null;
            }
            this.g1 = strLJIIJ2;
        }
        String nodeTag = getNodeTag();
        if (nodeTag == null) {
            nodeTag = "";
        }
        if (this.P2.l9(nodeTag) && !this.P2.ud(nodeTag)) {
            this.P2.ag(nodeTag);
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null && (viewRealView = delegate.realView()) != null && viewRealView.getParent() == null) {
                addView(viewRealView);
            }
            if (Intrinsics.areEqual(this.v2.LIZIZ().LIZ(), Boolean.TRUE) && (interfaceC20823316Ts = this.u2) != null) {
                interfaceC20823316Ts.LIZ(this);
            }
            C16RG c16rg = this.P2;
            String nodeTag2 = getNodeTag();
            if (nodeTag2 != null) {
                str6 = nodeTag2;
            }
            C1910780ziL c1910780ziLNi = c16rg.ni(str6);
            if (c1910780ziLNi != null) {
                ?? model6 = getModel();
                if (model6 != 0 && (c1910780ziL4 = model6.LJI) != null) {
                    i = c1910780ziL4.LJ;
                } else {
                    i = 0;
                }
                c1910780ziLNi.LJ = i;
                ?? model7 = getModel();
                if (model7 != 0 && (c1910780ziL3 = model7.LJI) != null) {
                    i2 = c1910780ziL3.LJFF;
                } else {
                    i2 = 0;
                }
                c1910780ziLNi.LJFF = i2;
                ?? model8 = getModel();
                if (model8 != 0 && (c1910780ziL2 = model8.LJI) != null) {
                    i3 = c1910780ziL2.LJI;
                } else {
                    i3 = 0;
                }
                c1910780ziLNi.LJI = i3;
                ?? model9 = getModel();
                if (model9 != 0 && (c1910780ziL = model9.LJI) != null) {
                    z2 = c1910780ziL.LJII;
                } else {
                    z2 = false;
                }
                c1910780ziLNi.LJII = z2;
                ?? model10 = getModel();
                if (model10 != 0) {
                    model10.LJI = c1910780ziLNi;
                }
            }
            this.L1 = System.currentTimeMillis();
            LJLJJI();
        } else {
            IPoiLynxKitDelegate delegate2 = getDelegate();
            if (delegate2 != null) {
                delegate2.setOnSizeChangedListener(new ALambdaS873S0100000_42(this, 108));
            }
            IPoiLynxKitDelegate delegate3 = getDelegate();
            if (delegate3 != null) {
                delegate3.addCubeListener(this.V0);
            }
            IPoiLynxKitDelegate delegate4 = getDelegate();
            if (delegate4 != null) {
                delegate4.addCubeListener(this.V2);
            }
            IPoiLynxKitDelegate delegate5 = getDelegate();
            if (delegate5 != null) {
                delegate5.addCubeListener(this.o3);
            }
            IPoiLynxKitDelegate delegate6 = getDelegate();
            if (delegate6 != null) {
                delegate6.addCubeListener(this.C3);
            }
            String nodeTag3 = getNodeTag();
            if (nodeTag3 == null) {
                nodeTag3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(nodeTag3, "randomUUID().toString()");
            }
            String newUrl = getNewUrl();
            if (newUrl != null) {
                ?? model11 = getModel();
                if (model11 != 0 && C1910160zhL.LJ(model11)) {
                    loadType = LynxLoadDispatcher.LoadType.CACHE;
                } else {
                    loadType = LynxLoadDispatcher.LoadType.NORMAL;
                }
                LynxLoadDispatcher lynxLoadDispatcher = this.G2;
                if (lynxLoadDispatcher != null) {
                    IPoiLynxKitDelegate delegate7 = getDelegate();
                    LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.NORMAL;
                    if (loadType == loadType2) {
                        c16rd = this.b4;
                    } else {
                        c16rd = this.V3;
                    }
                    C16UV c16uv = new C16UV(newUrl, delegate7, c16rd, this.P3);
                    C20826216Uv c20826216Uv = new C20826216Uv(Intrinsics.areEqual(this.x2, Boolean.TRUE));
                    if (loadType == loadType2) {
                        c16ug = this.G3;
                    } else {
                        c16ug = this.H3;
                    }
                    lynxLoadDispatcher.LIZ(new C20825816Ur(c16uv, loadType, nodeTag3, c20826216Uv, c16ug));
                }
            }
        }
        if (!this.V1) {
            this.V1 = true;
            this.P2.X2().g.observe(this.P2, new AObserverS271S0100000_42(this, 15));
        }
        ?? model12 = getModel();
        if (model12 != 0 && C1910160zhL.LJ(model12)) {
            return;
        }
        final C16T5 c16t5 = this.T2;
        c16t5.getClass();
        if (c16t5.LJIIIZ == null) {
            ?? model13 = getModel();
            if (model13 != 0 && (ditoNode3 = model13.LIZIZ.LIZ) != null && (template3 = ditoNode3.getTemplate()) != null) {
                str3 = template3.get("url");
            } else {
                str3 = null;
            }
            String strLIZJ = C605102Hm.LIZJ(str3);
            if (model13 != 0 && (ditoNode2 = model13.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                str4 = template2.get("url");
            } else {
                str4 = null;
            }
            String strLIZIZ = C605102Hm.LIZIZ(str4);
            String strLIZ = c16t5.LIZ.LIZ();
            String strLIZJ2 = C605102Hm.LIZJ(strLIZ);
            String strLIZIZ2 = C605102Hm.LIZIZ(strLIZ);
            if (!Intrinsics.areEqual(strLIZJ, strLIZJ2) || !Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                z3 = false;
            }
            c16t5.LJIIIZ = Boolean.valueOf(z3);
        }
        if (Intrinsics.areEqual(c16t5.LJIIIZ, Boolean.TRUE)) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16Sm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this, c16t5.LJ);
                    boolean z4 = C1910470zhq.LIZ;
                    BaseDitoView<?> baseDitoView = this;
                    if (!(baseDitoView instanceof ViewParent)) {
                        baseDitoView = null;
                    }
                    ViewGroup viewGroupLIZLLL = C1910470zhq.LIZLLL(baseDitoView);
                    if (viewGroupLIZLLL != null) {
                        C16T5 c16t52 = c16t5;
                        BaseDitoView<?> baseDitoView2 = this;
                        if (viewGroupLIZLLL.getHeight() == 0 && c16t52.LJ.top == 0) {
                            int statusBarHeight = StatusBarUtils.getStatusBarHeight(baseDitoView2.getContext());
                            Rect rect = c16t52.LJ;
                            rect.set(rect.left, rect.top + statusBarHeight, rect.right, rect.bottom + statusBarHeight);
                        }
                    }
                }
            });
            c16t5.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16TU
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    C16T5 c16t52 = c16t5;
                    c16t52.LJI = i4;
                    c16t52.LJII = i5;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), c16t5.LJFF);
        }
        ?? model14 = getModel();
        if (model14 != 0 && (ditoNode = model14.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        String strLIZIZ3 = C605102Hm.LIZIZ(str2);
        String str7 = getDitoViewModel().z.get("dito_trace_session_id");
        String str8 = getDitoViewModel().z.get("product_id");
        DitoPage ditoPage = getDitoViewModel().y;
        IPoiLynxKitDelegate delegate8 = getDelegate();
        View view = this.P2.getFragment().getView();
        View realView = getRealView();
        if (realView instanceof LynxView) {
            lynxView = (LynxView) realView;
        }
        C16UE c16ue = new C16UE(str7, str8, strLIZIZ3, ditoPage, delegate8, view, lynxView, getDitoViewModel().B);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C16VR c16vrLIZ = C16UC.LIZ(c16ue, context);
        if (c16vrLIZ != null) {
            getGoodsLynxViewListener().addIfAbsent(c16vrLIZ);
        }
        this.T2.LIZ(this);
    }

    public final void setLastData(Object obj) {
        this.p1 = obj;
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailNewBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.v.GoodsDetailNewLynxView", "com_bytedance_locallife_pdp_container_view_GoodsDetailNewLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16QM
    public final void LIZIZ(int i) {
        if (i > 0) {
            double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(delegate, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, 2, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) throws JSONException {
        String str;
        super.LJJJIL(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewShow: ");
        ?? model = getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": normal");
        StringBuilderCache.release(sb);
        if (!this.C1 && i * 3 > C1539820q41.LIZ() && getMeasuredHeight() > 50) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.sendEvent("poi_d_event_component_precise_show", new JSONObject());
            }
            this.C1 = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.L1;
        if (this.P1 > i && i <= 10 && jCurrentTimeMillis > 150) {
            this.L1 = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stayDurationTime", jCurrentTimeMillis);
            jSONObject.put("nodeTag", getNodeTag());
            jSONObject.put("actionType", "scroll");
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.H0;
            if (iPoiLynxKitDelegate2 != null) {
                iPoiLynxKitDelegate2.sendEvent("poi_d_event_component_hide", jSONObject);
            }
        }
        this.P1 = i;
    }

    @Override // X.InterfaceC20822916To
    public final void LJIJI(int i, Rect rect) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.P2.z4().g.postValue(Boolean.TRUE);
                    this.H2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "2"), TuplesKt.to("view_bounds", String.valueOf(rect))));
                    return;
                }
                return;
            }
            this.H2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", ProfileManager.VERSION), TuplesKt.to("view_bounds", String.valueOf(rect))));
            return;
        }
        this.P2.z4().g.postValue(Boolean.TRUE);
        this.H2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "0")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.16T0] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.16Su] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.16TB] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.16TA] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.16T1] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.16RD] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.16RD] */
    public GoodsDetailNewLynxView(Context context, final InterfaceC1916910zsE goodsDetailBizContext) {
        int iIntValue;
        boolean z;
        Integer numLJJJJZI;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        this.V0 = new DitoCubeListener() { // from class: X.16T0
            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                this.e.LJJIIZ(true);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.e;
                if (!goodsDetailNewLynxView.y1) {
                    goodsDetailNewLynxView.y1 = true;
                    if (goodsDetailNewLynxView.H1) {
                        goodsDetailNewLynxView.L1 = System.currentTimeMillis();
                        this.e.LJLJJI();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.e;
                goodsDetailNewLynxView.L0 = true;
                if (goodsDetailNewLynxView.P0 != null) {
                    C16TP c16tpE5 = goodsDetailNewLynxView.P2.E5();
                    if (c16tpE5 != null) {
                        c16tpE5.LIZIZ(this.e.getDitoViewModel(), this.e.getDelegate(), (LynxDitoModel) this.e.getModel(), this.e.P0);
                    }
                    this.e.P0 = null;
                }
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void beforeUpdateProps(Map<String, Object> globalProps) {
                Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                int iTW = goodsDetailBizContext.X3().TW();
                if (iTW > 0) {
                    globalProps.put("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iTW))));
                    globalProps.put("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iTW))));
                    globalProps.put("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iTW))));
                    double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iTW));
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    globalProps.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
                }
                C16R5.LIZ(globalProps);
                super.beforeUpdateProps(globalProps);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.e, true, 2);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                this.e.LJJIIZ(true);
            }
        };
        this.b1 = new Rect();
        this.u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(253));
        this.P1 = Integer.MIN_VALUE;
        C16PI c16pi = C16PK.LIZ;
        final boolean z2 = true;
        if (c16pi != null && (numLJJJJZI = c16pi.LJJJJZI()) != null) {
            iIntValue = numLJJJJZI.intValue();
        } else {
            iIntValue = 1;
        }
        final boolean z3 = false;
        if (iIntValue == 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = new AObjectS93S0200000_42(this, context, 1);
        this.u2 = goodsDetailBizContext.r0().B4;
        InterfaceC20811816Ph interfaceC20811816PhE3 = goodsDetailBizContext.g1().E3();
        this.v2 = interfaceC20811816PhE3;
        this.x2 = interfaceC20811816PhE3.LIZIZ().LIZLLL();
        this.y2 = goodsDetailBizContext.g1().U();
        this.C2 = goodsDetailBizContext.g1().Y();
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = goodsDetailBizContext.g1().LLLZZIL();
        this.H2 = interfaceC20812516PoLLLZZIL;
        InterfaceC2177708Yi interfaceC2177708YiJ3 = goodsDetailBizContext.g1().J3();
        final C16RK c16rk = goodsDetailBizContext.r0().D4;
        this.P2 = goodsDetailBizContext.r0();
        this.T2 = new C16T5(interfaceC2177708YiJ3, this, this);
        this.V2 = new C16TH(interfaceC20812516PoLLLZZIL, true);
        this.o3 = new ICubeListener.Base(c16rk, this, this) { // from class: X.16Su
            public final C16RN a;
            public final AbsDitoBaseLynxView<C20807116Nm> b;
            public final InterfaceC20821016Sv c;
            public final AtomicBoolean d;
            public final AtomicBoolean e;

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                this.a.LJ(this.c.LJJ(), this.b, th);
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                this.a.LIZIZ(false, this.c.LJJ(), this.b);
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                String statisticFrom;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                if (this.c.LJII()) {
                    this.e.set(true);
                    C16RN c16rn = this.a;
                    ResourceInfo resourceInfo = context2.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16rn.LIZ(statisticFrom);
                }
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onPageUpdate(CubeContext context2) {
                String statisticFrom;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onPageUpdate(context2);
                if (this.c.getPreloadStatus()) {
                    if (this.d.compareAndSet(false, true)) {
                        this.a.LIZIZ(true, this.c.LJJ(), this.b);
                    }
                } else if (!this.c.LJJ()) {
                    return;
                }
                if (this.c.LJII() && this.e.compareAndSet(false, true)) {
                    C16RN c16rn = this.a;
                    ResourceInfo resourceInfo = context2.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16rn.LIZ(statisticFrom);
                }
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                this.a.LJ(this.c.LJJ(), this.b, cause);
            }

            {
                Intrinsics.checkNotNullParameter(c16rk, "renderStateManager");
                Intrinsics.checkNotNullParameter(this, "ditoLynxView");
                Intrinsics.checkNotNullParameter(this, "loadStatusCallback");
                this.a = c16rk;
                this.b = this;
                this.c = this;
                this.d = new AtomicBoolean(false);
                this.e = new AtomicBoolean(false);
            }
        };
        this.C3 = new C20820616Sr(this);
        this.G3 = new C16UG() { // from class: X.16TB
            @Override // X.C16UG
            public final void LIZIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C16UG
            public final void LIZ() {
                IPoiLynxKitDelegate delegate;
                CubeContext cubeContext;
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                goodsDetailNewLynxView.g2 = true;
                if (!goodsDetailNewLynxView.p2) {
                    C16TH c16th = goodsDetailNewLynxView.V2;
                    IPoiLynxKitDelegate delegate2 = goodsDetailNewLynxView.getDelegate();
                    if (delegate2 != null) {
                        cubeContext = delegate2.getCubeContext();
                    } else {
                        cubeContext = null;
                    }
                    c16th.getClass();
                    c16th.LIZJ("onLoad", c16th.LIZ(cubeContext, MapsKt__MapsKt.emptyMap()));
                    C20820616Sr c20820616Sr = this.LIZ.C3;
                    c20820616Sr.b = false;
                    c20820616Sr.c = SystemClock.elapsedRealtime();
                }
                String newUrl = this.LIZ.getNewUrl();
                if (newUrl != null && (delegate = this.LIZ.getDelegate()) != null) {
                    C1915270zpa.LIZ(newUrl, delegate);
                }
            }
        };
        this.H3 = new C16UG() { // from class: X.16TA
            @Override // X.C16UG
            public final void LIZIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C16UG
            public final void LIZ() {
                CubeContext cubeContext;
                IPoiLynxKitDelegate delegate;
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                goodsDetailNewLynxView.p2 = true;
                C16TH c16th = goodsDetailNewLynxView.V2;
                c16th.c = true;
                IPoiLynxKitDelegate delegate2 = goodsDetailNewLynxView.getDelegate();
                if (delegate2 != null) {
                    cubeContext = delegate2.getCubeContext();
                } else {
                    cubeContext = null;
                }
                c16th.LIZJ("onLoad", c16th.LIZ(cubeContext, MapsKt__MapsKt.emptyMap()));
                C20820616Sr c20820616Sr = this.LIZ.C3;
                c20820616Sr.b = true;
                c20820616Sr.c = SystemClock.elapsedRealtime();
                String newUrl = this.LIZ.getNewUrl();
                if (newUrl != null && (delegate = this.LIZ.getDelegate()) != null) {
                    C1915270zpa.LIZ(newUrl, delegate);
                }
            }
        };
        this.P3 = new C16UX() { // from class: X.16T1
            @Override // X.C16UX
            public final void LIZ(C962370b2e state) {
                Intrinsics.checkNotNullParameter(state, "state");
            }

            @Override // X.C16UX
            public final void onLoadError(Throwable th) {
                CubeContext cubeContext;
                Map<String, String> mapLIZ;
                String str;
                if (th instanceof LynxLoader.LoadTimeoutException) {
                    GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                    C16TH c16th = goodsDetailNewLynxView.V2;
                    IPoiLynxKitDelegate delegate = goodsDetailNewLynxView.getDelegate();
                    if (delegate != null) {
                        cubeContext = delegate.getCubeContext();
                    } else {
                        cubeContext = null;
                    }
                    c16th.getClass();
                    if (cubeContext == null) {
                        mapLIZ = new HashMap<>();
                        if (c16th.c) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        TuplesKt.to("has_load_from_cache", str);
                    } else {
                        mapLIZ = c16th.LIZ(cubeContext, MapsKt__MapsKt.emptyMap());
                    }
                    c16th.LIZJ("onLoadTimeout", mapLIZ);
                }
            }

            @Override // X.C16UX
            public final void LIZJ(C962370b2e state) {
                final View viewRealView;
                InterfaceC20823316Ts interfaceC20823316Ts;
                Intrinsics.checkNotNullParameter(state, "state");
                IPoiLynxKitDelegate delegate = this.LIZ.getDelegate();
                if (delegate != null && (viewRealView = delegate.realView()) != null) {
                    final GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                    if (viewRealView.getParent() == null) {
                        if (C16PK.LIZ()) {
                            goodsDetailNewLynxView.addView(viewRealView);
                        } else {
                            TimonTransmit.android_view_View_post(goodsDetailNewLynxView, new Runnable() { // from class: X.16Ti
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    goodsDetailNewLynxView.addView(viewRealView);
                                }
                            });
                        }
                        if (Intrinsics.areEqual(goodsDetailNewLynxView.v2.LIZIZ().LIZ(), Boolean.TRUE) && (interfaceC20823316Ts = goodsDetailNewLynxView.u2) != null) {
                            interfaceC20823316Ts.LIZ(goodsDetailNewLynxView);
                        }
                    }
                }
            }

            @Override // X.C16UX
            public final void LIZIZ(C962370b2e stats, String str, Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(stats, "stats");
                Intrinsics.checkNotNullParameter(data, "data");
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                if (goodsDetailNewLynxView.b2 == null) {
                    goodsDetailNewLynxView.b2 = Boolean.valueOf(stats.LIZ);
                }
                if (this.LIZ.v2.LJJIJIIJI(str)) {
                    this.LIZ.v2.LJJIZ(str, data);
                }
            }
        };
        this.V3 = new C16UZ(z2) { // from class: X.16RD
            public final boolean LIZ;

            @Override // X.C16UZ
            public final Map<String, String> LIZ() {
                String strLIZLLL = C1912220zkf.LIZLLL(this.LIZIZ.getDitoViewModel());
                if (strLIZLLL != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
                }
                return null;
            }

            @Override // X.C16UZ
            public final Map<String, Object> LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str = goodsDetailNewLynxView.getDitoViewModel().z.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("trace_session_id", str);
                linkedHashMap.put("pageQueryItems", goodsDetailNewLynxView.getDitoViewModel().B);
                C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(goodsDetailNewLynxView.getDitoViewModel().d);
                if ((c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ()) || C1915720zqJ.LIZ(str)) {
                    linkedHashMap.put("preloadImgToMem", 1);
                }
                linkedHashMap.put("imageSimpleCache", 1);
                linkedHashMap.putAll(C1909630zgU.LIZJ(goodsDetailNewLynxView));
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
            @Override // X.C16UZ
            public final Map<String, Object> LIZJ(String schema) {
                String str;
                Object objLIZJ;
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str2 = goodsDetailNewLynxView.getDitoViewModel().z.get("dito_trace_session_id");
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("trace_session_id", str2);
                ?? model = goodsDetailNewLynxView.getModel();
                if (model != 0 && (objLIZJ = model.LIZJ()) != 0) {
                    str3 = objLIZJ;
                }
                linkedHashMap.put("rawData", str3);
                if (this.LIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("render_from_cache_data", str);
                linkedHashMap.put("goods_detail_container_inject_native_item", goodsDetailNewLynxView.P2.Qc());
                linkedHashMap.put("did_send_pre_request", Integer.valueOf(goodsDetailNewLynxView.C2.LIZ(schema) ? 1 : 0));
                linkedHashMap.put("init_open_time", String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + goodsDetailNewLynxView.P2.Ca()));
                GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
                String traceSessionId = goodsDetailNewLynxView.P2.getTraceSessionId();
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                LinkedTreeMap<String, Object> linkedTreeMap = C16VJ.LIZIZ.get(traceSessionId);
                if (linkedTreeMap == null) {
                    linkedTreeMap = new LinkedTreeMap<>();
                }
                if (!linkedTreeMap.isEmpty()) {
                    linkedHashMap.put("goodsdetail_cj_info", linkedTreeMap);
                }
                return linkedHashMap;
            }

            {
                this.LIZ = z2;
            }
        };
        this.b4 = new C16UZ(z3) { // from class: X.16RD
            public final boolean LIZ;

            @Override // X.C16UZ
            public final Map<String, String> LIZ() {
                String strLIZLLL = C1912220zkf.LIZLLL(this.LIZIZ.getDitoViewModel());
                if (strLIZLLL != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
                }
                return null;
            }

            @Override // X.C16UZ
            public final Map<String, Object> LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str = goodsDetailNewLynxView.getDitoViewModel().z.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("trace_session_id", str);
                linkedHashMap.put("pageQueryItems", goodsDetailNewLynxView.getDitoViewModel().B);
                C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(goodsDetailNewLynxView.getDitoViewModel().d);
                if ((c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ()) || C1915720zqJ.LIZ(str)) {
                    linkedHashMap.put("preloadImgToMem", 1);
                }
                linkedHashMap.put("imageSimpleCache", 1);
                linkedHashMap.putAll(C1909630zgU.LIZJ(goodsDetailNewLynxView));
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
            @Override // X.C16UZ
            public final Map<String, Object> LIZJ(String schema) {
                String str;
                Object objLIZJ;
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str2 = goodsDetailNewLynxView.getDitoViewModel().z.get("dito_trace_session_id");
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("trace_session_id", str2);
                ?? model = goodsDetailNewLynxView.getModel();
                if (model != 0 && (objLIZJ = model.LIZJ()) != 0) {
                    str3 = objLIZJ;
                }
                linkedHashMap.put("rawData", str3);
                if (this.LIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("render_from_cache_data", str);
                linkedHashMap.put("goods_detail_container_inject_native_item", goodsDetailNewLynxView.P2.Qc());
                linkedHashMap.put("did_send_pre_request", Integer.valueOf(goodsDetailNewLynxView.C2.LIZ(schema) ? 1 : 0));
                linkedHashMap.put("init_open_time", String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + goodsDetailNewLynxView.P2.Ca()));
                GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
                String traceSessionId = goodsDetailNewLynxView.P2.getTraceSessionId();
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                LinkedTreeMap<String, Object> linkedTreeMap = C16VJ.LIZIZ.get(traceSessionId);
                if (linkedTreeMap == null) {
                    linkedTreeMap = new LinkedTreeMap<>();
                }
                if (!linkedTreeMap.isEmpty()) {
                    linkedHashMap.put("goodsdetail_cj_info", linkedTreeMap);
                }
                return linkedHashMap;
            }

            {
                this.LIZ = z3;
            }
        };
        this.k4 = goodsDetailBizContext;
        if (z || C16GP.LJ(this)) {
            setMinimumHeight(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 1 && getHeight() > 1) {
            this.y2.LIZIZ(getModel(), this.H2, C1906080zal.LIZLLL(Integer.valueOf(getWidth())), C1906080zal.LIZLLL(Integer.valueOf(getHeight())));
        }
    }
}
