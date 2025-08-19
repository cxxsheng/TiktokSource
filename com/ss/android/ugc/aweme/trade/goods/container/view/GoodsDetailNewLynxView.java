package com.ss.android.ugc.aweme.trade.goods.container.view;

import X.C028L;
import X.C0XNL;
import X.C1534250pv2;
import X.C16GN;
import X.C16OK;
import X.C16PJ;
import X.C16QN;
import X.C16RE;
import X.C16RF;
import X.C16RH;
import X.C16T4;
import X.C16TC;
import X.C16TD;
import X.C16TI;
import X.C16UD;
import X.C16UH;
import X.C16UW;
import X.C16UY;
import X.C16V9;
import X.C1909840zgp;
import X.C1910320zhb;
import X.C1910770ziK;
import X.C20820716Ss;
import X.C20820816St;
import X.C20821316Sy;
import X.C20821816Td;
import X.C20825916Us;
import X.C20826316Uw;
import X.C20954082r;
import X.C513230Jxm;
import X.C605002Hl;
import X.InterfaceC1918100zu9;
import X.InterfaceC20806616Nh;
import X.InterfaceC20811916Pi;
import X.InterfaceC20812616Pp;
import X.InterfaceC20813116Pu;
import X.InterfaceC20821116Sw;
import X.InterfaceC20823016Tp;
import X.InterfaceC20823216Tr;
import X.InterfaceC20823416Tt;
import X.InterfaceC20824116Ua;
import X.InterfaceC2178208Yn;
import Y.AObjectS93S0200000_42;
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
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameInfo;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView;
import com.ss.android.ugc.aweme.trade.goods.container.view.PayFooterVisibleChecker;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloader;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager;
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
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class GoodsDetailNewLynxView extends GoodsDetailNewBaseLynxView implements InterfaceC20823216Tr, InterfaceC20823016Tp, InterfaceC20821116Sw, C16V9, C16QN, ByteXGenericLifecycleObserver {
    public boolean C1;
    public final InterfaceC20806616Nh C2;
    public final C20820816St C3;
    public final InterfaceC20813116Pu G2;
    public final C20820716Ss G3;
    public boolean H1;
    public LynxLoadDispatcher H2;
    public final C16TD H3;
    public boolean L0;
    public boolean L1;
    public C16OK P0;
    public long P1;
    public final InterfaceC20812616Pp P2;
    public final C16TC P3;
    public int T1;
    public final C16RH T2;
    public final InterfaceC1918100zu9 V0;
    public final AObjectS93S0200000_42 V1;
    public final PayFooterVisibleChecker V2;
    public final C16T4 V3;
    public final C20821316Sy b1;
    public boolean b2;
    public final C16RE b4;
    public final Rect g1;
    public Boolean g2;
    public final C16RE k4;
    public final C16TI o3;
    public String p1;
    public boolean p2;
    public Object u1;
    public boolean u2;
    public final Lazy v1;
    public final InterfaceC20823416Tt v2;
    public String x1;
    public final InterfaceC20811916Pi x2;
    public long y1;
    public final Boolean y2;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC20821116Sw
    public final boolean LJII() {
        return this.p2;
    }

    @Override // X.InterfaceC20821116Sw
    public final boolean LJJ() {
        return this.u2;
    }

    public final Object getLastData() {
        return this.u1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    private final String getNodeTag() {
        C1910320zhb c1910320zhb;
        ?? model = getModel();
        if (model != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LIZIZ;
        }
        return null;
    }

    @Override // X.C16V9
    public final void LJIIIIZZ() {
        setVisibility(0);
        new ALambdaS873S0100000_42(this, 605);
    }

    @Override // X.C16V9
    public final void LJIILLIIL() {
        setVisibility(4);
        new ALambdaS873S0100000_42(this, 604);
    }

    public final boolean getDitoLynxDataDeserializationOptimizeOpen() {
        return ((Boolean) this.v1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC20821116Sw
    public boolean getPreloadStatus() {
        Boolean bool = this.g2;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // X.C16V9
    public String getViewTag() {
        C1910320zhb c1910320zhb;
        ?? model = getModel();
        if (model != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC20823216Tr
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

    @Override // X.C16V9
    public final boolean LJIIL() {
        View viewRealView;
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate == null || (viewRealView = delegate.realView()) == null) {
            return false;
        }
        new ALambdaS567S0200000_42(this, viewRealView, 56);
        if (viewRealView.getWidth() <= 0 || viewRealView.getHeight() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // X.C16V9
    public int getIndexInBody() {
        String strLJIIJ;
        ?? model;
        C1910320zhb c1910320zhb;
        C1910320zhb c1910320zhb2;
        ?? model2 = getModel();
        if (model2 != 0 && (c1910320zhb2 = model2.LIZIZ) != null) {
            strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb2);
        } else {
            strLJIIJ = null;
        }
        if (Intrinsics.areEqual(strLJIIJ, "body") && (model = getModel()) != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LJIJ();
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        String str;
        super.LJJJJJL();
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
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLI().removeObserver(this.V1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL() {
        /*
            r4 = this;
            X.16RH r0 = r4.T2
            com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher r0 = r0.w7()
            r4.H2 = r0
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener> r0 = com.bytedance.ies.ugc.aweme.cube.Cube.LIZ
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r4.getDelegate()
            com.bytedance.ies.ugc.aweme.cube.Cube.LJIIL(r0)
            X.16RH r1 = r4.T2
            java.lang.String r0 = r4.getNodeTag()
            java.lang.String r2 = ""
            if (r0 != 0) goto L1c
            r0 = r2
        L1c:
            boolean r0 = r1.l9(r0)
            if (r0 == 0) goto L5f
            X.16RH r1 = r4.T2
            java.lang.String r0 = r4.getNodeTag()
            if (r0 != 0) goto L2b
            r0 = r2
        L2b:
            boolean r0 = r1.ud(r0)
            if (r0 != 0) goto L5f
            X.16RH r1 = r4.T2
            java.lang.String r0 = r4.getNodeTag()
            if (r0 == 0) goto L3a
            r2 = r0
        L3a:
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r1.g9(r2)
            r4.setDelegate(r0)
        L41:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r4)
            com.ss.android.ugc.aweme.trade.goods.container.view.PayFooterVisibleChecker r2 = r4.V2
            r2.getClass()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.LJ = r0
            r1 = 0
            r2.LJI = r1
            r2.LJII = r1
            r0 = 0
            r2.LJFF = r0
            r4.g2 = r0
            r4.p2 = r1
            r4.u2 = r1
            return
        L5f:
            X.16RH r3 = r4.T2
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r2 = com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView.LJJL(r4)
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 522(0x20a, float:7.31E-43)
            r1.<init>(r4, r0)
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r3.R40(r2, r1)
            r4.setDelegate(r0)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView.LJLJJLL():void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public final void LJLJL() {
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
        sb.append(this.g2);
        sb.append(", createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_show", new JSONObject());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public final String getNewUrl() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        List<String> list = C028L.LIZ;
        ?? model = getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("force_full_screen", getDitoViewModel().y.get("force_full_screen"));
        String str2 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("trace_session_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534250pv2.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        return C028L.LIZ(str, mapMutableMapOf, null, 12);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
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
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        this.V0.X3().GT(this);
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.destroy();
        }
        PayFooterVisibleChecker payFooterVisibleChecker = this.V2;
        payFooterVisibleChecker.getClass();
        payFooterVisibleChecker.LJ = new Rect();
        payFooterVisibleChecker.LJI = 0;
        payFooterVisibleChecker.LJII = 0;
        payFooterVisibleChecker.LJFF = null;
        payFooterVisibleChecker.LIZLLL.clear();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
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
        if (this.C1) {
            this.P1 = System.currentTimeMillis();
            LJLJL();
        } else {
            InterfaceC20811916Pi interfaceC20811916Pi = this.x2;
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (interfaceC20811916Pi.LJJIJIIJI(str2) && getGlobalVisibleRect(this.g1)) {
                this.P1 = System.currentTimeMillis();
                LJLJL();
            }
        }
        this.L1 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        LJLJJLL();
        this.V0.X3().dz(this);
        ?? model = getModel();
        if (model == 0 || !C1909840zgp.LJ(model)) {
            this.V2.LIZ(this);
        }
        FrameInfo frameInfoLIZ = this.C2.LIZ(getModel(), this.P2);
        if (frameInfoLIZ != null) {
            LJIIIZ(frameInfoLIZ.LIZ());
        }
        InterfaceC20813116Pu interfaceC20813116Pu = this.G2;
        ?? model2 = getModel();
        String str2 = null;
        if (model2 != 0 && (ditoNode2 = model2.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        if (interfaceC20813116Pu.LIZ(str)) {
            ?? model3 = getModel();
            if (model3 != 0 && (ditoNode = model3.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (!C20821816Td.LIZ(this.T2.getFragment())) {
                this.G2.LIZIZ().observe(this, new C513230Jxm(new ALambdaS167S1100000_42(this, str2, 26)));
            }
        }
        getDataCenter().LJJJJZ(1, "refreshGoodsDetail").observe(this, new C513230Jxm(new ALambdaS926S0100000_42(this, 521)));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() throws JSONException {
        String str;
        C1910320zhb c1910320zhb;
        String strLJIIIZ;
        C1910320zhb c1910320zhb2;
        super.onPause();
        this.L1 = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: ");
        ?? model = getModel();
        String strLJIIIZ2 = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": normal");
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.P1;
        if (jCurrentTimeMillis > 150 && this.T1 > 20) {
            ?? model2 = getModel();
            if (model2 != 0 && (c1910320zhb2 = model2.LIZIZ) != null) {
                strLJIIIZ = C1910320zhb.LJIIIZ(c1910320zhb2);
            } else {
                strLJIIIZ = null;
            }
            if (Intrinsics.areEqual("body", strLJIIIZ)) {
                this.P1 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stayDurationTime", jCurrentTimeMillis);
                jSONObject.put("currentHeight", this.T1);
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
        if (model3 != 0 && (c1910320zhb = model3.LIZIZ) != null) {
            strLJIIIZ2 = C1910320zhb.LJIIIZ(c1910320zhb);
        }
        if (!Intrinsics.areEqual("body", strLJIIIZ2)) {
            this.P1 = System.currentTimeMillis();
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
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v113, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v116, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v119, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v122, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v125, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v136, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v141, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v38, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v54, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v58, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v78, types: [X.16TV] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String str;
        Boolean boolValueOf;
        boolean z;
        String strLJIIJ;
        boolean zAreEqual;
        Object objLIZJ;
        String strLJIIJ2;
        LynxLoadDispatcher.LoadType loadType;
        C16RE c16re;
        C16UH c16uh;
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
        C1910770ziK c1910770ziK;
        C1910770ziK c1910770ziK2;
        C1910770ziK c1910770ziK3;
        C1910770ziK c1910770ziK4;
        InterfaceC20823416Tt interfaceC20823416Tt;
        View viewRealView;
        Object objLIZJ2;
        String str5;
        C1910320zhb c1910320zhb;
        DitoNode ditoNode4;
        Map<String, String> template4;
        super.LJJJJI();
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
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLI().observe(this, this.V1);
        boolean z3 = true;
        getDataCenter().LJJJJZ(1, "dialog_top_event").observe(this, new C513230Jxm(new ALambdaS926S0100000_42(this, 519)));
        String traceSessionId = this.T2.getTraceSessionId();
        if (StringUtilKt.isNotNullOrEmpty(this.x1) && StringUtilKt.isNotNullOrEmpty(traceSessionId) && !Intrinsics.areEqual(this.x1, traceSessionId)) {
            z = true;
        } else {
            z = false;
            System.currentTimeMillis();
            if (getDitoLynxDataDeserializationOptimizeOpen()) {
                Object obj = this.u1;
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
                zAreEqual = Intrinsics.areEqual(this.p1, strLJIIJ);
            }
            System.currentTimeMillis();
            if (zAreEqual) {
                return;
            }
        }
        if (getHasSubStick()) {
            return;
        }
        String str6 = "";
        if (z) {
            String[] strArr = C16PJ.LIZ;
            ?? model4 = getModel();
            if (model4 == 0 || (c1910320zhb = model4.LIZIZ) == null || (str5 = c1910320zhb.LIZIZ) == null) {
                str5 = "";
            }
            if (!C16PJ.LJIIIZ(str5)) {
                LJLJJLL();
            }
        }
        this.x1 = this.T2.getTraceSessionId();
        if (getDitoLynxDataDeserializationOptimizeOpen()) {
            ?? model5 = getModel();
            if (model5 != 0) {
                objLIZJ2 = model5.LIZJ();
            } else {
                objLIZJ2 = null;
            }
            this.u1 = objLIZJ2;
        } else {
            LynxDitoModel lynxDitoModel2 = (LynxDitoModel) getModel();
            if (lynxDitoModel2 != null) {
                strLJIIJ2 = lynxDitoModel2.LJIIJ();
            } else {
                strLJIIJ2 = null;
            }
            this.p1 = strLJIIJ2;
        }
        String nodeTag = getNodeTag();
        if (nodeTag == null) {
            nodeTag = "";
        }
        if (this.T2.l9(nodeTag) && !this.T2.ud(nodeTag)) {
            this.T2.ag(nodeTag);
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null && (viewRealView = delegate.realView()) != null && viewRealView.getParent() == null) {
                addView(viewRealView);
            }
            if (Intrinsics.areEqual(this.x2.LIZIZ().LIZ(), Boolean.TRUE) && (interfaceC20823416Tt = this.v2) != null) {
                interfaceC20823416Tt.LIZ(this);
            }
            C16RH c16rh = this.T2;
            String nodeTag2 = getNodeTag();
            if (nodeTag2 != null) {
                str6 = nodeTag2;
            }
            C1910770ziK c1910770ziKNi = c16rh.ni(str6);
            if (c1910770ziKNi != null) {
                ?? model6 = getModel();
                if (model6 != 0 && (c1910770ziK4 = model6.LJFF) != null) {
                    i = c1910770ziK4.LJ;
                } else {
                    i = 0;
                }
                c1910770ziKNi.LJ = i;
                ?? model7 = getModel();
                if (model7 != 0 && (c1910770ziK3 = model7.LJFF) != null) {
                    i2 = c1910770ziK3.LJFF;
                } else {
                    i2 = 0;
                }
                c1910770ziKNi.LJFF = i2;
                ?? model8 = getModel();
                if (model8 != 0 && (c1910770ziK2 = model8.LJFF) != null) {
                    i3 = c1910770ziK2.LJI;
                } else {
                    i3 = 0;
                }
                c1910770ziKNi.LJI = i3;
                ?? model9 = getModel();
                if (model9 != 0 && (c1910770ziK = model9.LJFF) != null) {
                    z2 = c1910770ziK.LJII;
                } else {
                    z2 = false;
                }
                c1910770ziKNi.LJII = z2;
                ?? model10 = getModel();
                if (model10 != 0) {
                    model10.LJFF = c1910770ziKNi;
                }
            }
            this.P1 = System.currentTimeMillis();
            LJLJL();
        } else {
            IPoiLynxKitDelegate delegate2 = getDelegate();
            if (delegate2 != null) {
                delegate2.setOnSizeChangedListener(new ALambdaS873S0100000_42(this, 603));
            }
            IPoiLynxKitDelegate delegate3 = getDelegate();
            if (delegate3 != null) {
                delegate3.addCubeListener(this.b1);
            }
            IPoiLynxKitDelegate delegate4 = getDelegate();
            if (delegate4 != null) {
                delegate4.addCubeListener(this.o3);
            }
            IPoiLynxKitDelegate delegate5 = getDelegate();
            if (delegate5 != null) {
                delegate5.addCubeListener(this.C3);
            }
            IPoiLynxKitDelegate delegate6 = getDelegate();
            if (delegate6 != null) {
                delegate6.addCubeListener(this.G3);
            }
            String nodeTag3 = getNodeTag();
            if (nodeTag3 == null) {
                nodeTag3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(nodeTag3, "toString(...)");
            }
            String newUrl = getNewUrl();
            if (newUrl != null) {
                ?? model11 = getModel();
                if (model11 != 0 && C1909840zgp.LJ(model11)) {
                    loadType = LynxLoadDispatcher.LoadType.CACHE;
                } else {
                    loadType = LynxLoadDispatcher.LoadType.NORMAL;
                }
                LynxLoadDispatcher lynxLoadDispatcher = this.H2;
                if (lynxLoadDispatcher != null) {
                    IPoiLynxKitDelegate delegate7 = getDelegate();
                    LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.NORMAL;
                    if (loadType == loadType2) {
                        c16re = this.k4;
                    } else {
                        c16re = this.b4;
                    }
                    C16UW c16uw = new C16UW(newUrl, delegate7, c16re, this.V3);
                    C20826316Uw c20826316Uw = new C20826316Uw(Intrinsics.areEqual(this.y2, Boolean.TRUE));
                    if (loadType == loadType2) {
                        c16uh = this.H3;
                    } else {
                        c16uh = this.P3;
                    }
                    lynxLoadDispatcher.LIZ(new C20825916Us(c16uw, loadType, nodeTag3, c20826316Uw, c16uh));
                }
            }
        }
        if (!this.b2) {
            this.b2 = true;
            this.T2.X2().g.observe(this.T2, new C513230Jxm(new ALambdaS926S0100000_42(this, 520)));
        }
        ?? model12 = getModel();
        if (model12 != 0 && C1909840zgp.LJ(model12)) {
            return;
        }
        final PayFooterVisibleChecker payFooterVisibleChecker = this.V2;
        payFooterVisibleChecker.getClass();
        if (payFooterVisibleChecker.LJIIIZ == null) {
            ?? model13 = getModel();
            if (model13 != 0 && (ditoNode3 = model13.LIZIZ.LIZ) != null && (template3 = ditoNode3.getTemplate()) != null) {
                str3 = template3.get("url");
            } else {
                str3 = null;
            }
            String strLIZJ = C605002Hl.LIZJ(str3);
            if (model13 != 0 && (ditoNode2 = model13.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                str4 = template2.get("url");
            } else {
                str4 = null;
            }
            String strLIZIZ = C605002Hl.LIZIZ(str4);
            String strLIZ = payFooterVisibleChecker.LIZ.LIZ();
            String strLIZJ2 = C605002Hl.LIZJ(strLIZ);
            String strLIZIZ2 = C605002Hl.LIZIZ(strLIZ);
            if (!Intrinsics.areEqual(strLIZJ, strLIZJ2) || !Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                z3 = false;
            }
            payFooterVisibleChecker.LJIIIZ = Boolean.valueOf(z3);
        }
        if (Intrinsics.areEqual(payFooterVisibleChecker.LJIIIZ, Boolean.TRUE)) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16TK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this, payFooterVisibleChecker.LJ);
                    DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
                    BaseDitoView<?> baseDitoView = this;
                    if (!(baseDitoView instanceof ViewParent)) {
                        baseDitoView = null;
                    }
                    ditoUIUtils.getClass();
                    ViewGroup viewGroupLIZLLL = DitoUIUtils.LIZLLL(baseDitoView);
                    if (viewGroupLIZLLL != null) {
                        PayFooterVisibleChecker payFooterVisibleChecker2 = payFooterVisibleChecker;
                        BaseDitoView<?> baseDitoView2 = this;
                        if (viewGroupLIZLLL.getHeight() == 0 && payFooterVisibleChecker2.LJ.top == 0) {
                            int statusBarHeight = StatusBarUtils.getStatusBarHeight(baseDitoView2.getContext());
                            Rect rect = payFooterVisibleChecker2.LJ;
                            rect.set(rect.left, rect.top + statusBarHeight, rect.right, rect.bottom + statusBarHeight);
                        }
                    }
                }
            });
            payFooterVisibleChecker.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16TV
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    PayFooterVisibleChecker payFooterVisibleChecker2 = payFooterVisibleChecker;
                    payFooterVisibleChecker2.LJI = i4;
                    payFooterVisibleChecker2.LJII = i5;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), payFooterVisibleChecker.LJFF);
        }
        ?? model14 = getModel();
        if (model14 != 0 && (ditoNode = model14.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        String strLIZIZ3 = C605002Hl.LIZIZ(str2);
        String str7 = getDitoViewModel().y.get("dito_trace_session_id");
        String str8 = getDitoViewModel().y.get("product_id");
        DitoPage ditoPage = getDitoViewModel().x;
        IPoiLynxKitDelegate delegate8 = getDelegate();
        View view = this.T2.getFragment().getView();
        View realView = getRealView();
        if (realView instanceof LynxView) {
            lynxView = (LynxView) realView;
        }
        C16UD c16ud = new C16UD(str7, str8, strLIZIZ3, ditoPage, delegate8, view, lynxView, getDitoViewModel().A);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20954082r.LIZ(c16ud, context);
        this.V2.LIZ(this);
    }

    public final void setLastData(Object obj) {
        this.u1 = obj;
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.v.GoodsDetailNewLynxView", "com_ss_android_ugc_aweme_trade_goods_container_view_GoodsDetailNewLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16QN
    public final void LIZIZ(int i) {
        if (i > 0) {
            double px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(i));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((px2Dp / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(delegate, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("contentWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, 2, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) throws JSONException {
        String str;
        super.LJJJJL(i);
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
        if (!this.H1 && i * 3 > ScreenUtil.INSTANCE.getScreenHeight() && getMeasuredHeight() > 50) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.sendEvent("poi_d_event_component_precise_show", new JSONObject());
            }
            this.H1 = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.P1;
        if (this.T1 > i && i <= 10 && jCurrentTimeMillis > 150) {
            this.P1 = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stayDurationTime", jCurrentTimeMillis);
            jSONObject.put("nodeTag", getNodeTag());
            jSONObject.put("actionType", "scroll");
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.H0;
            if (iPoiLynxKitDelegate2 != null) {
                iPoiLynxKitDelegate2.sendEvent("poi_d_event_component_hide", jSONObject);
            }
        }
        this.T1 = i;
    }

    @Override // X.InterfaceC20823016Tp
    public final void LJIJI(int i, Rect rect) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.T2.z4().g.postValue(Boolean.TRUE);
                    this.P2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "2"), TuplesKt.to("view_bounds", String.valueOf(rect))));
                    return;
                }
                return;
            }
            this.P2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", ProfileManager.VERSION), TuplesKt.to("view_bounds", String.valueOf(rect))));
            return;
        }
        this.T2.z4().g.postValue(Boolean.TRUE);
        this.P2.LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "0")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.16Sy] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.16St] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.16TD] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.16TC] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.16T4] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.16RE] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.16RE] */
    public GoodsDetailNewLynxView(Context context, final InterfaceC1918100zu9 goodsDetailBizContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        this.V0 = goodsDetailBizContext;
        this.b1 = new DitoCubeListener() { // from class: X.16Sy
            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                this.e.LJJIJL(true);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.e;
                if (!goodsDetailNewLynxView.C1) {
                    goodsDetailNewLynxView.C1 = true;
                    if (goodsDetailNewLynxView.L1) {
                        goodsDetailNewLynxView.P1 = System.currentTimeMillis();
                        this.e.LJLJL();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.e;
                goodsDetailNewLynxView.L0 = true;
                if (goodsDetailNewLynxView.P0 != null) {
                    C16TR c16trE5 = goodsDetailNewLynxView.T2.E5();
                    if (c16trE5 != null) {
                        c16trE5.LIZ(this.e.getDitoViewModel(), this.e.getDelegate(), (LynxDitoModel) this.e.getModel(), this.e.P0);
                    }
                    this.e.P0 = null;
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void beforeUpdateProps(Map<String, Object> globalProps) {
                Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                int iPW = goodsDetailBizContext.X3().PW();
                if (iPW > 0) {
                    globalProps.put("screenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iPW))));
                    globalProps.put("contentWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iPW))));
                    globalProps.put("cubeScreenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iPW))));
                    double px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(iPW));
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    globalProps.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((px2Dp / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
                }
                if (ABManager.getInstance().getIntValue(true, "trade_mobile_adapter_enable", 31744, 0) == 1 && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    globalProps.put("mobileAdapterScaleEnable", Boolean.TRUE);
                    globalProps.put("mobileAdapterScale", Float.valueOf(DimensUtilKt.getPx2Dp(Double.valueOf(ScreenUtil.INSTANCE.getScreenWidth())) / 375.0f));
                }
                super.beforeUpdateProps(globalProps);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.e, true, 2);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                this.e.LJJIJL(true);
            }
        };
        this.g1 = new Rect();
        this.v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(725));
        this.T1 = Integer.MIN_VALUE;
        boolean zLJIIJ = C16PJ.LJIIJ();
        this.V1 = new AObjectS93S0200000_42(this, context, 20);
        this.v2 = goodsDetailBizContext.r0().B4;
        InterfaceC20811916Pi interfaceC20811916PiE3 = goodsDetailBizContext.g1().E3();
        this.x2 = interfaceC20811916PiE3;
        this.y2 = interfaceC20811916PiE3.LIZIZ().LIZLLL();
        this.C2 = goodsDetailBizContext.g1().U();
        this.G2 = goodsDetailBizContext.g1().Y();
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = goodsDetailBizContext.g1().LLLZZIL();
        this.P2 = interfaceC20812616PpLLLZZIL;
        InterfaceC2178208Yn interfaceC2178208YnJ3 = goodsDetailBizContext.g1().J3();
        final C16RF c16rf = goodsDetailBizContext.r0().D4;
        this.T2 = goodsDetailBizContext.r0();
        this.V2 = new PayFooterVisibleChecker(interfaceC2178208YnJ3, this, this);
        final boolean z = true;
        this.o3 = new C16TI(interfaceC20812616PpLLLZZIL, true);
        this.C3 = new ICubeListener.Base(c16rf, this, this) { // from class: X.16St
            public final C16RO a;
            public final AbsDitoBaseLynxView<C20806916Nk> b;
            public final InterfaceC20821116Sw c;
            public final AtomicBoolean d;
            public final AtomicBoolean e;

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                this.a.LIZJ(this.c.LJJ(), this.b, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                this.a.LJ(false, this.c.LJJ(), this.b);
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                String statisticFrom;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                if (this.c.LJII()) {
                    this.e.set(true);
                    C16RO c16ro = this.a;
                    ResourceInfo resourceInfo = context2.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16ro.LIZ(statisticFrom);
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onPageUpdate(CubeContext context2) {
                String statisticFrom;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onPageUpdate(context2);
                if (this.c.getPreloadStatus()) {
                    if (this.d.compareAndSet(false, true)) {
                        this.a.LJ(true, this.c.LJJ(), this.b);
                    }
                } else if (!this.c.LJJ()) {
                    return;
                }
                if (this.c.LJII() && this.e.compareAndSet(false, true)) {
                    C16RO c16ro = this.a;
                    ResourceInfo resourceInfo = context2.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16ro.LIZ(statisticFrom);
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                this.a.LIZJ(this.c.LJJ(), this.b, cause);
            }

            {
                Intrinsics.checkNotNullParameter(c16rf, "renderStateManager");
                Intrinsics.checkNotNullParameter(this, "ditoLynxView");
                Intrinsics.checkNotNullParameter(this, "loadStatusCallback");
                this.a = c16rf;
                this.b = this;
                this.c = this;
                this.d = new AtomicBoolean(false);
                this.e = new AtomicBoolean(false);
            }
        };
        this.G3 = new C20820716Ss(this);
        this.H3 = new C16UH() { // from class: X.16TD
            @Override // X.C16UH
            public final void LIZIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C16UH
            public final void LIZ() {
                IPoiLynxKitDelegate delegate;
                CubeContext cubeContext;
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                goodsDetailNewLynxView.p2 = true;
                if (!goodsDetailNewLynxView.u2) {
                    C16TI c16ti = goodsDetailNewLynxView.o3;
                    IPoiLynxKitDelegate delegate2 = goodsDetailNewLynxView.getDelegate();
                    if (delegate2 != null) {
                        cubeContext = delegate2.getCubeContext();
                    } else {
                        cubeContext = null;
                    }
                    c16ti.getClass();
                    c16ti.LIZJ("onLoad", c16ti.LIZ(cubeContext, MapsKt__MapsKt.emptyMap()));
                    C20820716Ss c20820716Ss = this.LIZ.G3;
                    c20820716Ss.b = false;
                    c20820716Ss.c = SystemClock.elapsedRealtime();
                }
                String newUrl = this.LIZ.getNewUrl();
                if (newUrl != null && (delegate = this.LIZ.getDelegate()) != null) {
                    C1915560zq3.LIZ(newUrl, delegate);
                }
            }
        };
        this.P3 = new C16UH() { // from class: X.16TC
            @Override // X.C16UH
            public final void LIZIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C16UH
            public final void LIZ() {
                CubeContext cubeContext;
                IPoiLynxKitDelegate delegate;
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                goodsDetailNewLynxView.u2 = true;
                C16TI c16ti = goodsDetailNewLynxView.o3;
                c16ti.c = true;
                IPoiLynxKitDelegate delegate2 = goodsDetailNewLynxView.getDelegate();
                if (delegate2 != null) {
                    cubeContext = delegate2.getCubeContext();
                } else {
                    cubeContext = null;
                }
                c16ti.LIZJ("onLoad", c16ti.LIZ(cubeContext, MapsKt__MapsKt.emptyMap()));
                C20820716Ss c20820716Ss = this.LIZ.G3;
                c20820716Ss.b = true;
                c20820716Ss.c = SystemClock.elapsedRealtime();
                String newUrl = this.LIZ.getNewUrl();
                if (newUrl != null && (delegate = this.LIZ.getDelegate()) != null) {
                    C1915560zq3.LIZ(newUrl, delegate);
                }
            }
        };
        this.V3 = new C16UY() { // from class: X.16T4
            @Override // X.C16UY
            public final void LIZIZ(C962380b2f state) {
                Intrinsics.checkNotNullParameter(state, "state");
            }

            @Override // X.C16UY
            public final void onLoadError(Throwable th) {
                CubeContext cubeContext;
                Map<String, String> mapLIZ;
                String str;
                if (th instanceof LynxLoader.LoadTimeoutException) {
                    GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                    C16TI c16ti = goodsDetailNewLynxView.o3;
                    IPoiLynxKitDelegate delegate = goodsDetailNewLynxView.getDelegate();
                    if (delegate != null) {
                        cubeContext = delegate.getCubeContext();
                    } else {
                        cubeContext = null;
                    }
                    c16ti.getClass();
                    if (cubeContext == null) {
                        mapLIZ = new HashMap<>();
                        if (c16ti.c) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        TuplesKt.to("has_load_from_cache", str);
                    } else {
                        mapLIZ = c16ti.LIZ(cubeContext, MapsKt__MapsKt.emptyMap());
                    }
                    c16ti.LIZJ("onLoadTimeout", mapLIZ);
                }
            }

            @Override // X.C16UY
            public final void LIZJ(C962380b2f state) {
                final View viewRealView;
                InterfaceC20823416Tt interfaceC20823416Tt;
                Intrinsics.checkNotNullParameter(state, "state");
                IPoiLynxKitDelegate delegate = this.LIZ.getDelegate();
                if (delegate != null && (viewRealView = delegate.realView()) != null) {
                    final GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                    if (viewRealView.getParent() == null) {
                        if (C16PJ.LIZ()) {
                            goodsDetailNewLynxView.addView(viewRealView);
                        } else {
                            TimonTransmit.android_view_View_post(goodsDetailNewLynxView, new Runnable() { // from class: X.16Tj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    goodsDetailNewLynxView.addView(viewRealView);
                                }
                            });
                        }
                        if (Intrinsics.areEqual(goodsDetailNewLynxView.x2.LIZIZ().LIZ(), Boolean.TRUE) && (interfaceC20823416Tt = goodsDetailNewLynxView.v2) != null) {
                            interfaceC20823416Tt.LIZ(goodsDetailNewLynxView);
                        }
                    }
                }
            }

            @Override // X.C16UY
            public final void LIZ(C962380b2f stats, String str, Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(stats, "stats");
                Intrinsics.checkNotNullParameter(data, "data");
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZ;
                if (goodsDetailNewLynxView.g2 == null) {
                    goodsDetailNewLynxView.g2 = Boolean.valueOf(stats.LIZ);
                }
                if (this.LIZ.x2.LJJIJIIJI(str)) {
                    this.LIZ.x2.LJJIZ(str, data);
                }
            }
        };
        this.b4 = new InterfaceC20824116Ua(z) { // from class: X.16RE
            public final boolean LIZ;

            @Override // X.InterfaceC20824116Ua
            public final Map<String, String> LIZ() {
                String strLJ = DitoExtUtilsKt.LJ(this.LIZIZ.getDitoViewModel());
                if (strLJ != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
                }
                return null;
            }

            @Override // X.InterfaceC20824116Ua
            public final Map<String, Object> LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str = goodsDetailNewLynxView.getDitoViewModel().y.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("trace_session_id", str);
                linkedHashMap.put("pageQueryItems", goodsDetailNewLynxView.getDitoViewModel().A);
                C1915610zq8 c1915610zq8LIZLLL = C1915260zpZ.LIZLLL(goodsDetailNewLynxView.getDitoViewModel().d);
                if ((c1915610zq8LIZLLL != null && c1915610zq8LIZLLL.LIZJ()) || GoodsDetailImagePreloader.Companion.LIZIZ(str)) {
                    linkedHashMap.put("preloadImgToMem", 1);
                }
                if (C20306114Qu.LIZ()) {
                    linkedHashMap.put("imageSimpleCache", 1);
                }
                linkedHashMap.putAll(C1914810zoq.LIZJ(goodsDetailNewLynxView));
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
            @Override // X.InterfaceC20824116Ua
            public final Map<String, Object> LIZJ(String schema) {
                String str;
                Object objLIZJ;
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str2 = goodsDetailNewLynxView.getDitoViewModel().y.get("dito_trace_session_id");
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
                linkedHashMap.put("goods_detail_container_inject_native_item", goodsDetailNewLynxView.T2.Qc());
                linkedHashMap.put("did_send_pre_request", Integer.valueOf(goodsDetailNewLynxView.G2.LIZ(schema) ? 1 : 0));
                linkedHashMap.put("init_open_time", String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + goodsDetailNewLynxView.T2.Ca()));
                GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
                String traceSessionId = goodsDetailNewLynxView.T2.getTraceSessionId();
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                LinkedTreeMap<String, Object> linkedTreeMap = C16VK.LIZIZ.get(traceSessionId);
                if (linkedTreeMap == null) {
                    linkedTreeMap = new LinkedTreeMap<>();
                }
                if (!linkedTreeMap.isEmpty()) {
                    linkedHashMap.put("goodsdetail_cj_info", linkedTreeMap);
                }
                return linkedHashMap;
            }

            {
                this.LIZ = z;
            }
        };
        final boolean z2 = false;
        this.k4 = new InterfaceC20824116Ua(z2) { // from class: X.16RE
            public final boolean LIZ;

            @Override // X.InterfaceC20824116Ua
            public final Map<String, String> LIZ() {
                String strLJ = DitoExtUtilsKt.LJ(this.LIZIZ.getDitoViewModel());
                if (strLJ != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
                }
                return null;
            }

            @Override // X.InterfaceC20824116Ua
            public final Map<String, Object> LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str = goodsDetailNewLynxView.getDitoViewModel().y.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("trace_session_id", str);
                linkedHashMap.put("pageQueryItems", goodsDetailNewLynxView.getDitoViewModel().A);
                C1915610zq8 c1915610zq8LIZLLL = C1915260zpZ.LIZLLL(goodsDetailNewLynxView.getDitoViewModel().d);
                if ((c1915610zq8LIZLLL != null && c1915610zq8LIZLLL.LIZJ()) || GoodsDetailImagePreloader.Companion.LIZIZ(str)) {
                    linkedHashMap.put("preloadImgToMem", 1);
                }
                if (C20306114Qu.LIZ()) {
                    linkedHashMap.put("imageSimpleCache", 1);
                }
                linkedHashMap.putAll(C1914810zoq.LIZJ(goodsDetailNewLynxView));
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
            @Override // X.InterfaceC20824116Ua
            public final Map<String, Object> LIZJ(String schema) {
                String str;
                Object objLIZJ;
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GoodsDetailNewLynxView goodsDetailNewLynxView = this.LIZIZ;
                String str2 = goodsDetailNewLynxView.getDitoViewModel().y.get("dito_trace_session_id");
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
                linkedHashMap.put("goods_detail_container_inject_native_item", goodsDetailNewLynxView.T2.Qc());
                linkedHashMap.put("did_send_pre_request", Integer.valueOf(goodsDetailNewLynxView.G2.LIZ(schema) ? 1 : 0));
                linkedHashMap.put("init_open_time", String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + goodsDetailNewLynxView.T2.Ca()));
                GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
                String traceSessionId = goodsDetailNewLynxView.T2.getTraceSessionId();
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                LinkedTreeMap<String, Object> linkedTreeMap = C16VK.LIZIZ.get(traceSessionId);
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
        if (zLJIIJ || C16GN.LJ(this)) {
            setMinimumHeight(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 1 && getHeight() > 1) {
            this.C2.LIZIZ(getModel(), this.P2, DimensUtilKt.getPx2Dp(Integer.valueOf(getWidth())), DimensUtilKt.getPx2Dp(Integer.valueOf(getHeight())));
        }
    }
}
